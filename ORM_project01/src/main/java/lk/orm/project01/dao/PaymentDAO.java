package lk.orm.project01.dao;

import lk.orm.project01.entity.Payment;
import java.util.List;

public interface PaymentDAO extends CrudDAO<Payment, String> {

    /**
     * Finds all payments for a specific patient.
     *
     * @param patientId the patient's ID
     * @return list of payments
     * @throws Exception on failure
     */
    List<Payment> findByPatientId(String patientId) throws Exception;

    /**
     * HQL: Finds all pending payments (status = 'PENDING').
     *
     * @return list of pending payments
     * @throws Exception on failure
     */
    List<Payment> findPendingPayments() throws Exception;

    /**
     * Finds all completed payments.
     *
     * @return list of completed payments
     * @throws Exception on failure
     */
    List<Payment> findCompletedPayments() throws Exception;

    /**
     * Calculates total revenue from completed payments.
     *
     * @return total amount
     * @throws Exception on failure
     */
    double getTotalRevenue() throws Exception;
}
