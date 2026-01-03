package transport.repository;

import org.hibernate.Session;
import transport.config.HibernateUtil;
import transport.model.entity.Vehicle;

import java.util.List;

public class VehicleRepository {

    public void save(Vehicle vehicle) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.persist(vehicle);
        session.getTransaction().commit();
        session.close();
    }

    public Vehicle findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Vehicle v = session.get(Vehicle.class, id);
        session.close();
        return v;
    }

    public List<Vehicle> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Vehicle> list =
                session.createQuery("from Vehicle", Vehicle.class).list();
        session.close();
        return list;
    }

    public void update(Vehicle vehicle) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.merge(vehicle);
        session.getTransaction().commit();
        session.close();
    }

    public void delete(Vehicle vehicle) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.remove(vehicle);
        session.getTransaction().commit();
        session.close();
    }
}
