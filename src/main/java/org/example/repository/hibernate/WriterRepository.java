package org.example.repository.hibernate;


import org.example.model.Post;
import org.example.model.Writer;
import org.example.repository.GenericRepository;
import org.example.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Optional;

public class WriterRepository implements GenericRepository<Writer, Long> {
    private static WriterRepository instance;

    private WriterRepository() {
    }

    public static WriterRepository getInstance() {
        if (instance == null) {
            instance = new WriterRepository();
        }
        return instance;
    }

    @Override
    public Optional<Writer> save(Writer writer) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession();) {
            session.beginTransaction();
            session.persist(writer);
            session.getTransaction().commit();
            return Optional.of(writer);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Writer> getAll() {
        String hqlWriters = "SELECT DISTINCT w FROM Writer w LEFT JOIN FETCH w.posts p";
        String hqlLabels = "SELECT DISTINCT p FROM Post p LEFT JOIN FETCH p.labels";
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession()) {
            var writers = session.createQuery(hqlWriters, Writer.class).list();
            if (!writers.isEmpty()) session.createQuery(hqlLabels, Post.class).list();
            return writers;
        } catch (Exception e) {
            IO.println(e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    @Override
    public Writer update(Writer writer) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession();) {
            session.beginTransaction();
            Writer merged = session.merge(writer);
            session.getTransaction().commit();
            return merged;
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public Optional<Writer> getById(Long id) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        String hql = "SELECT w FROM Writer w LEFT JOIN FETCH w.posts WHERE w.id = :id";
        String hqlLabels = "SELECT DISTINCT p FROM Post p LEFT JOIN FETCH p.labels WHERE p.id IN (:ids)";
        try (Session session = sessionFactory.openSession()) {
            Writer writer = session.createQuery(hql, Writer.class)
                    .setParameter("id", id)
                    .uniqueResult();

            if (writer != null && writer.getPosts() != null && !writer.getPosts().isEmpty()) {
                List<Long> postIds = writer.getPosts().stream()
                        .map(Post::getId)
                        .toList();

                session.createQuery(hqlLabels, Post.class)
                        .setParameter("ids", postIds)
                        .list();

            }
            return Optional.ofNullable(writer);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public boolean delete(Long id) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession();) {
            session.beginTransaction();
            Writer writer = session.find(Writer.class, id);
            if (writer == null) return false;
            session.remove(writer);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
