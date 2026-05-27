package lk.orm.project01.dao;

import lk.orm.project01.entity.Therapist;
import java.util.List;

public interface TherapistDAO extends CrudDAO<Therapist, String> {

    /**
     * Searches therapists by name (partial match).
     *
     * @param name the name fragment to search
     * @return list of matching therapists
     * @throws Exception on failure
     */
    List<Therapist> searchByName(String name) throws Exception;

    /**
     * HQL: Retrieves therapists with their sessions using JOIN FETCH.
     *
     * @return list of therapists with eagerly loaded sessions
     * @throws Exception on failure
     */
    List<Therapist> findTherapistsWithSessions() throws Exception;
}
