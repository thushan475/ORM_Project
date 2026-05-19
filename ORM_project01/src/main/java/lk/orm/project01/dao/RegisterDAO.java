package lk.orm.project01.dao;

import lk.orm.project01.entity.Register;

public interface RegisterDAO extends CrudDAO<Register, String> {

    /**
     * Finds a user by username.
     *
     * @param username the username to search
     * @return Register entity or null
     * @throws Exception on failure
     */
    Register findByUsername(String username) throws Exception;
}
