package transport.repository;

import transport.config.HibernateUtil;
import transport.entity.Company;
import org.hibernate.Session;

import java.util.List;

public class CompanyRepository {

    public void save(Company company) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.persist(company);
        session.getTransaction().commit();
        session.close();
    }

    public List<Company> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Company> companies =
                session.createQuery("from Company", Company.class).list();
        session.close();
        return companies;
    }
}
