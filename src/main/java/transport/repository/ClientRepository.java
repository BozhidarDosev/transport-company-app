package transport.repository;

import org.hibernate.Session;
import transport.config.HibernateUtil;
import transport.model.entity.Client;

import java.util.List;

public class ClientRepository {

    public void save(Client client) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.persist(client);
        session.getTransaction().commit();
        session.close();
    }

    public Client findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Client client = session.get(Client.class, id);
        session.close();
        return client;
    }

    public List<Client> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Client> list =
                session.createQuery("from Client", Client.class).list();
        session.close();
        return list;
    }

    public void update(Client client) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.merge(client);
        session.getTransaction().commit();
        session.close();
    }

    public void delete(Client client) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.remove(client);
        session.getTransaction().commit();
        session.close();
    }
}
