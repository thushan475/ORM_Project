package lk.orm.project01.bo;

import lk.orm.project01.dao.DAOFactory;
import lk.orm.project01.dao.PatientDAO;
import lk.orm.project01.dao.PatientProgrammeDAO;
import lk.orm.project01.dao.PaymentDAO;
import lk.orm.project01.dao.TherapyProgrammeDAO;
import lk.orm.project01.dto.PatientDTO;
import lk.orm.project01.entity.Patient;
import lk.orm.project01.entity.PatientProgramme;
import lk.orm.project01.entity.Payment;
import lk.orm.project01.entity.TherapyProgramme;
import lk.orm.project01.exception.DuplicateEntryException;
import lk.orm.project01.exception.ValidationException;
import lk.orm.project01.util.ValidationUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PatientBOImpl implements PatientBO {

    private final PatientDAO patientDAO =
        (PatientDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PATIENT);
    private final PatientProgrammeDAO ppDAO =
        (PatientProgrammeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PATIENT_PROGRAMME);
    private final TherapyProgrammeDAO programmeDAO =
        (TherapyProgrammeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.THERAPY_PROGRAMME);
    private final PaymentDAO paymentDAO =
        (PaymentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PAYMENT);

    @Override
    public boolean savePatient(PatientDTO dto)
            throws DuplicateEntryException, ValidationException, Exception {

        if (!ValidationUtil.isNotEmpty(dto.getPatientId())) {
            throw new ValidationException("Patient ID is required.");
        }
        if (!ValidationUtil.isNotEmpty(dto.getName())) {
            throw new ValidationException("Patient name is required.");
        }
        if (!ValidationUtil.isNotEmpty(dto.getNic())) {
            throw new ValidationException("NIC is required.");
        }
        if (!ValidationUtil.isValidNIC(dto.getNic())) {
            throw new ValidationException("Invalid NIC format. Use 9 digits + V/X or 12 digits.");
        }
        if (dto.getPhone() != null && !dto.getPhone().isEmpty()
                && !ValidationUtil.isValidPhone(dto.getPhone())) {
            throw new ValidationException("Invalid Sri Lankan phone number.");
        }
        if (dto.getEmail() != null && !dto.getEmail().isEmpty()
                && !ValidationUtil.isValidEmail(dto.getEmail())) {
            throw new ValidationException("Invalid email address.");
        }

        if (patientDAO.findById(dto.getPatientId()) != null) {
            throw new DuplicateEntryException("Patient ID '" + dto.getPatientId() + "' already exists.");
        }

        if (patientDAO.findByNic(dto.getNic()) != null) {
            throw new DuplicateEntryException("A patient with NIC '" + dto.getNic() + "' already exists.");
        }

        Patient patient = convertToEntity(dto);
        return patientDAO.save(patient);
    }

    @Override
    public boolean savePatientWithProgramme(PatientDTO dto, String programmeId, double downPayment)
            throws DuplicateEntryException, ValidationException, Exception {

        savePatient(dto);

        if (programmeId != null && !programmeId.isEmpty()) {
            Patient savedPatient = patientDAO.findById(dto.getPatientId());
            TherapyProgramme programme = programmeDAO.findById(programmeId);
            if (programme == null) throw new Exception("Programme not found: " + programmeId);

            PatientProgramme pp = new PatientProgramme(
                LocalDate.now().toString(),
                "ACTIVE",
                savedPatient,
                programme
            );
            ppDAO.save(pp);

            if (downPayment > 0) {
                List<Payment> allPayments = paymentDAO.findAll();
                int max = 0;
                for (Payment p : allPayments) {
                    String pid = p.getPaymentId();
                    if (pid != null && pid.startsWith("PAY")) {
                        try {
                            int num = Integer.parseInt(pid.substring(3));
                            if (num > max) max = num;
                        } catch (NumberFormatException ignored) {}
                    }
                }
                String nextPayId = String.format("PAY%03d", max + 1);

                Payment payment = new Payment(
                    nextPayId,
                    downPayment,
                    LocalDate.now().toString(),
                    "CASH",
                    "PENDING",
                    programmeId,
                    "Down payment for programme " + programme.getName(),
                    savedPatient
                );
                paymentDAO.save(payment);
            }
        }
        return true;
    }

    @Override
    public boolean updatePatient(PatientDTO dto)
            throws ValidationException, Exception {

        if (!ValidationUtil.isNotEmpty(dto.getName())) {
            throw new ValidationException("Patient name is required.");
        }
        if (dto.getPhone() != null && !dto.getPhone().isEmpty()
                && !ValidationUtil.isValidPhone(dto.getPhone())) {
            throw new ValidationException("Invalid Sri Lankan phone number.");
        }
        if (dto.getEmail() != null && !dto.getEmail().isEmpty()
                && !ValidationUtil.isValidEmail(dto.getEmail())) {
            throw new ValidationException("Invalid email address.");
        }

        Patient patient = convertToEntity(dto);
        return patientDAO.update(patient);
    }

    @Override
    public boolean deletePatient(String patientId) throws Exception {
        return patientDAO.delete(patientId);
    }

    @Override
    public PatientDTO getPatientById(String patientId) throws Exception {
        Patient patient = patientDAO.findById(patientId);
        return patient != null ? convertToDTO(patient) : null;
    }

    @Override
    public List<PatientDTO> getAllPatients() throws Exception {
        List<Patient> patients = patientDAO.findAll();
        return convertToDTOList(patients);
    }

    @Override
    public List<PatientDTO> searchPatientsByName(String name) throws Exception {
        List<Patient> patients = patientDAO.searchByName(name);
        return convertToDTOList(patients);
    }

    @Override
    public List<PatientDTO> getPatientsEnrolledInAllProgrammes() throws Exception {
        List<Patient> patients = patientDAO.findPatientsEnrolledInAllProgrammes();
        return convertToDTOList(patients);
    }

    @Override
    public String generateNextPatientId() throws Exception {
        List<Patient> all = patientDAO.findAll();
        if (all.isEmpty()) return "P001";


        int max = 0;
        for (Patient p : all) {
            String id = p.getPatientId();
            if (id != null && id.startsWith("P")) {
                try {
                    int num = Integer.parseInt(id.substring(1));
                    if (num > max) max = num;
                } catch (NumberFormatException ignored) {}
            }
        }
        return String.format("P%03d", max + 1);
    }


    private Patient convertToEntity(PatientDTO dto) {
        return new Patient(
            dto.getPatientId(),
            dto.getName(),
            dto.getNic(),
            dto.getDob(),
            dto.getGender(),
            dto.getAddress(),
            dto.getPhone(),
            dto.getEmail(),
            dto.getMedicalHistory()
        );
    }

    private PatientDTO convertToDTO(Patient patient) {
        return new PatientDTO(
            patient.getPatientId(),
            patient.getName(),
            patient.getNic(),
            patient.getDob(),
            patient.getGender(),
            patient.getAddress(),
            patient.getPhone(),
            patient.getEmail(),
            patient.getMedicalHistory()
        );
    }

    private List<PatientDTO> convertToDTOList(List<Patient> patients) {
        List<PatientDTO> dtos = new ArrayList<>();
        for (Patient p : patients) {
            dtos.add(convertToDTO(p));
        }
        return dtos;
    }
}
