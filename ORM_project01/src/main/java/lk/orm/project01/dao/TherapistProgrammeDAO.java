package lk.orm.project01.dao;

import lk.orm.project01.entity.TherapistProgramme;
import java.util.List;

public interface TherapistProgrammeDAO extends CrudDAO<TherapistProgramme, Long> {

    /**
     * Finds all programme assignments for a specific therapist.
     *
     * @param therapistId the therapist's ID
     * @return list of assignments
     * @throws Exception on failure
     */
    List<TherapistProgramme> findByTherapistId(String therapistId) throws Exception;

    /**
     * Finds all therapist assignments for a specific programme.
     *
     * @param programmeId the programme's ID
     * @return list of assignments
     * @throws Exception on failure
     */
    List<TherapistProgramme> findByProgrammeId(String programmeId) throws Exception;
}
