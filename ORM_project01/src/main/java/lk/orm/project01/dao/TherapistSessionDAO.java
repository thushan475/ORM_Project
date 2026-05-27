package lk.orm.project01.dao;

import lk.orm.project01.entity.TherapySession;
import java.util.List;

public interface TherapistSessionDAO extends CrudDAO<TherapySession, String> {

    /**
     * Finds all sessions for a specific therapist.
     *
     * @param therapistId the therapist's ID
     * @return list of sessions
     * @throws Exception on failure
     */
    List<TherapySession> findByTherapistId(String therapistId) throws Exception;

    /**
     * Finds all sessions for a specific patient.
     *
     * @param patientId the patient's ID
     * @return list of sessions
     * @throws Exception on failure
     */
    List<TherapySession> findByPatientId(String patientId) throws Exception;

    /**
     * Checks for scheduling conflicts: same therapist, same date, same time slot.
     *
     * @param therapistId the therapist's ID
     * @param sessionDate the date of the session
     * @param sessionTime the time slot
     * @param excludeSessionId session ID to exclude (for updates), or null
     * @return true if a conflict exists
     * @throws Exception on failure
     */
    boolean hasConflict(String therapistId, String sessionDate,
                        String sessionTime, String excludeSessionId) throws Exception;

    /**
     * Finds sessions by status (e.g., SCHEDULED, COMPLETED, CANCELLED).
     *
     * @param status the status to filter by
     * @return list of sessions with that status
     * @throws Exception on failure
     */
    List<TherapySession> findByStatus(String status) throws Exception;
}
