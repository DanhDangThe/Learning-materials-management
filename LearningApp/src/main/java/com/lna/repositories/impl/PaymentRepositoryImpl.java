package com.lna.repositories.impl;

import com.lna.pojo.Enrollment;
import com.lna.pojo.Payment;
import com.lna.repositories.PaymentRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Repository
@Transactional // repo-level transactions (thường để ở service nhưng repo có cũng OK)
public class PaymentRepositoryImpl implements PaymentRepository {

    private static final Logger LOGGER = Logger.getLogger(PaymentRepositoryImpl.class.getName());

    @Autowired
    private SessionFactory sessionFactory;

    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Payment save(Payment payment) {
        Session s = getCurrentSession();
        if (payment.getId() == null) {
            s.persist(payment);          // insert
            return payment;
        } else {
            Payment merged = (Payment) s.merge(payment); // update detached -> merge
            return merged;
        }
    }

    @Override
    public List<Payment> findByEnrollmentId(Enrollment enrollment) {
        String hql = "FROM Payment p WHERE p.enrollmentId = :enrollment";
        org.hibernate.query.Query<Payment> q = getCurrentSession().createQuery(hql, Payment.class);
        q.setParameter("enrollment", enrollment);
        return q.getResultList();
    }

    @Override
    public Payment findByTransactionCode(String transactionCode) {
        try {
            String hql = "FROM Payment p WHERE p.transactionCode = :transactionCode";
            org.hibernate.query.Query<Payment> q = getCurrentSession().createQuery(hql, Payment.class);
            q.setParameter("transactionCode", transactionCode);
            return q.uniqueResult();
        } catch (Exception ex) {
            LOGGER.log(Level.WARNING, "Không tìm thấy payment theo transactionCode: {0}", transactionCode);
            return null;
        }
    }

    @Override
    public void updateStatus(String transactionCode, String status, Date paymentDate) {
        String hql = "UPDATE Payment p SET p.status = :status, p.paymentDate = :paymentDate WHERE p.transactionCode = :tx";
        int updated = getCurrentSession().createQuery(hql)
                .setParameter("status", status)
                .setParameter("paymentDate", paymentDate)
                .setParameter("tx", transactionCode)
                .executeUpdate();
        if (updated == 0) {
            LOGGER.log(Level.WARNING, "updateStatus: no rows updated for tx {0}", transactionCode);
        }
    }
}
