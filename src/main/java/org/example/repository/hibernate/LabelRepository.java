package org.example.repository.hibernate;

import org.example.model.Label;
import org.example.repository.GenericRepository;
import org.example.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Optional;

public class LabelRepository implements GenericRepository<Label, Long> {
    private static LabelRepository instance;

    private LabelRepository() {
    }

    public static LabelRepository getInstance() {
        if (instance == null) {
            instance = new LabelRepository();
        }
        return instance;
    }


    @Override
    public Optional<Label> save(Label label) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession();) {
            session.beginTransaction();
            session.persist(label);
            session.getTransaction().commit();
            return Optional.of(label);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List getAll() {
        String hql = "SELECT l FROM Label l";
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession()) {
            List<Label> labels = session.createQuery(hql, Label.class).list();
            return labels;
        } catch (Exception e) {
            return List.of();
        }
    }

    @Override
    public Label update(Label label) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Label existing = session.find(Label.class, label.getId());
            if (existing == null) return null;

            existing.setName(label.getName());
            session.getTransaction().commit();
            return existing;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Optional<Label> getById(Long id) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession();) {
            session.beginTransaction();
            Label label = session.find(Label.class, id);
            session.getTransaction().commit();
            return Optional.of(label);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public boolean delete(Long id) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession();) {
            session.beginTransaction();
            Label label = session.find(Label.class, id);
            if (label == null) return false;
            session.remove(label);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            return false;
        }
    }


}
