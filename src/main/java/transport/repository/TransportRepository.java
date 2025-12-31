package transport.repository;

import org.hibernate.Session;
import transport.config.HibernateUtil;
import transport.model.entity.Transport;

import java.util.List;

public class TransportRepository {

    public void save(Transport transport) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.persist(transport);
        session.getTransaction().commit();
        session.close();
    }

    public List<Transport> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Transport> list =
                session.createQuery("from Transport", Transport.class).list();
        session.close();
        return list;
    }

    public List<Transport> findByDestination(String destination) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Transport> list = session.createQuery(
                        "from Transport t where t.endPoint = :dest",
                        Transport.class
                ).setParameter("dest", destination)
                .list();
        session.close();
        return list;
    }

    public List<Transport> findByDestinationSorted() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Transport> list = session.createQuery(
                "from Transport t order by t.endPoint",
                Transport.class
        ).list();
        session.close();
        return list;
    }


    public Transport findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transport t = session.get(Transport.class, id);
        session.close();
        return t;
    }

    public void update(Transport transport) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.merge(transport);
        session.getTransaction().commit();
        session.close();
    }

    public void delete(Transport transport) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.remove(transport);
        session.getTransaction().commit();
        session.close();
    }
}

