package lk.orm.project01.dao;

import lk.orm.project01.entity.PatientProgramme;
import java.util.List;

public interface PatientProgrammeDAO extends CrudDAO<PatientProgramme, Long> {

    /**
     * Finds all programme enrollments for a specific patient.
     *
     * @param patientId the patient's ID
     * @return list of enrollments
     * @throws Exception on failure
     */
    List<PatientProgramme> findByPatientId(String patientId) throws Exception;

    /**
     * Finds all enrollments for a specific programme.
     *
     * @param programmeId the programme's ID
     * @return list of enrollments
     * @throws Exception on failure
     */
    List<PatientProgramme> findByProgrammeId(String programmeId) throws Exception;

    /**
     * Checks if a patient is already enrolled in a programme.
     *
     * @param patientId   the patient's ID
     * @param programmeId the programme's ID
     * @return true if already enrolled
     * @throws Exception on failure
     */
    boolean isEnrolled(String patientId, String programmeId) throws Exception;
}
