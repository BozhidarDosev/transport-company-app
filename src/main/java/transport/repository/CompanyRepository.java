package transport.repository;

import transport.config.HibernateUtil;
import transport.model.entity.Company;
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

    public Company findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Company company = session.get(Company.class, id);
        session.close();
        return company;
    }

    public void update(Company company) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.merge(company);
        session.getTransaction().commit();
        session.close();
    }

    public void delete(Company company) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.remove(company);
        session.getTransaction().commit();
        session.close();
    }

    public List<Company> findAllSortedByName() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Company> list = session
                .createQuery("from Company order by name", Company.class)
                .list();
        session.close();
        return list;
    }

    public List<Company> findAllSortedByRevenue() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Company> list = session
                .createQuery("from Company order by revenue desc", Company.class)
                .list();
        session.close();
        return list;
    }

}
