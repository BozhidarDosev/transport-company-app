package transport.repository;

import org.hibernate.Session;
import transport.config.HibernateUtil;
import transport.model.entity.Employee;
import java.util.List;

public class EmployeeRepository {

    public void save(Employee employee) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.persist(employee);
        session.getTransaction().commit();
        session.close();
    }

    public Employee findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employee employee = session.get(Employee.class, id);
        session.close();
        return employee;
    }

    public List<Employee> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employee> list =
                session.createQuery("from Employee", Employee.class).list();
        session.close();
        return list;
    }

    public List<Employee> findByCompanySortedByRole(Long companyId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employee> list = session.createQuery(
                        """
                        from Employee e
                        where e.company.id = :companyId
                        order by e.role desc
                        """,
                        Employee.class
                ).setParameter("companyId", companyId)
                .list();
        session.close();
        return list;
    }

    public List<Employee> findByCompanySortedBySalary(Long companyId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employee> list = session.createQuery(
                        """
                        from Employee e
                        where e.company.id = :companyId
                        order by e.salary desc
                        """,
                        Employee.class
                ).setParameter("companyId", companyId)
                .list();
        session.close();
        return list;
    }


    public void delete(Employee employee) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.remove(employee);
        session.getTransaction().commit();
        session.close();
    }

    public List<Employee> findByCompanyId(Long companyId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employee> list = session.createQuery(
                        "from Employee e where e.company.id = :companyId",
                        Employee.class
                ).setParameter("companyId", companyId)
                .list();
        session.close();
        return list;
    }

    public void update(Employee employee) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.merge(employee);
        session.getTransaction().commit();
        session.close();
    }

}
