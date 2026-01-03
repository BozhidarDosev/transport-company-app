package transport.repository;

import org.hibernate.Session;
import transport.config.HibernateUtil;

import java.time.LocalDate;
import java.util.List;

public class ReportRepository {

    // 1. Общ брой превози
    public Long countAllTransports() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Long result = session.createQuery(
                "select count(t) from Transport t",
                Long.class
        ).getSingleResult();
        session.close();
        return result;
    }

    // 2. Обща сума (само платени)
    public Double sumPaidTransports() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Double result = session.createQuery(
                "select sum(t.price) from Transport t where t.paid = true",
                Double.class
        ).getSingleResult();
        session.close();
        return result == null ? 0.0 : result;
    }

    // 3. Превози по шофьор (брой)
    public List<Object[]> transportsCountByDriver() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Object[]> list = session.createQuery(
                """
                select t.driver.name, count(t)
                from Transport t
                group by t.driver.name
                """,
                Object[].class
        ).list();
        session.close();
        return list;
    }

    // 4. Приходи по шофьор (само платени)
    public List<Object[]> revenueByDriver() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Object[]> list = session.createQuery(
                """
                select t.driver.name, sum(t.price)
                from Transport t
                where t.paid = true
                group by t.driver.name
                """,
                Object[].class
        ).list();
        session.close();
        return list;
    }

    // 5. Приход за компания за период
    public Double revenueForCompanyPeriod(
            Long companyId,
            LocalDate from,
            LocalDate to
    ) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Double result = session.createQuery(
                        """
                        select sum(t.price)
                        from Transport t
                        where t.company.id = :companyId
                          and t.paid = true
                          and t.departureDate between :from and :to
                        """,
                        Double.class
                )
                .setParameter("companyId", companyId)
                .setParameter("from", from)
                .setParameter("to", to)
                .getSingleResult();

        session.close();
        return result == null ? 0.0 : result;
    }
}
