package org.example.repository.hibernate;

import org.example.model.Post;
import org.example.repository.GenericRepository;
import org.example.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Optional;

public class PostRepository implements GenericRepository<Post, Long> {
    private static PostRepository instance;

    private PostRepository() {
    }

    public static PostRepository getInstance() {
        if (instance == null) {
            instance = new PostRepository();
        }
        return instance;
    }


    @Override
    public Optional<Post> save(Post post) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession();) {
            session.beginTransaction();
            session.persist(post);
            session.getTransaction().commit();
            return Optional.of(post);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Post> getAll() {
        String hql = "SELECT DISTINCT p FROM Post p LEFT JOIN FETCH p.labels";
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession()) {
            List<Post> posts = session.createQuery(hql, Post.class).list();
            return posts;
        } catch (Exception e) {
            return List.of();
        }
    }

    @Override
    public Post update(Post post) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession();) {
            session.beginTransaction();
            Post existing = session.find(Post.class, post.getId());
            if (existing == null) return null;

            existing.setContent(post.getContent());
            existing.setStatus(post.getStatus());

            session.getTransaction().commit();
            return existing;
        } catch (Exception e) {
            return null;
        }
    }

    /*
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
     */

    @Override
    public Optional<Post> getById(Long id) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession()) {
            String hql = "SELECT p FROM Post p LEFT JOIN FETCH p.labels WHERE p.id = :id";
            Post post = session.createQuery(hql, Post.class)
                    .setParameter("id", id)
                    .uniqueResult();
            return Optional.ofNullable(post);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public boolean delete(Long id) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession();) {
            session.beginTransaction();
            Post post = session.find(Post.class, id);
            if (post == null) return false;
            session.remove(post);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}