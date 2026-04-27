package org.example.service.post;

import org.example.model.Post;
import org.example.model.PostStatus;
import org.example.repository.GenericRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PostServiceImpl implements PostService {

    private final GenericRepository<Post, Long> postRepository;


    public PostServiceImpl(GenericRepository<Post, Long> postRepository) {
        this.postRepository = postRepository;
    }

    @Override
    public Post save(Post post) {
        Optional<Post> optionalPost = postRepository.save(post);
        if (optionalPost.isPresent()) return optionalPost.get();
        throw new RuntimeException("Не удалось сохранить пост");
    }


    @Override
    public List<Post> getAll() {
        List<Post> list = postRepository.getAll();
        if (!list.isEmpty()) return list;
        throw new RuntimeException("Не удалось получить список постов");
    }

    @Override
    public List<Post> getAll(PostStatus status) {
        List<Post> list = postRepository.getAll();
        if (!list.isEmpty()) return list.stream().filter(el -> el.getStatus() == status).collect(Collectors.toList());
        throw new RuntimeException("Не удалось получить список постов");
    }


    @Override
    public Post update(Post post) {
        Post postUpd = postRepository.update(post);
        if (postUpd != null) return postUpd;
        throw new RuntimeException("Не удалось обновить пост");
    }


    @Override
    public Post getById(Long id) {
        try {
            Optional<Post> optionalPost = postRepository.getById(id);
            if (optionalPost.isPresent()) return optionalPost.get();
            throw new RuntimeException("Пост с ID " + id + " не найден");
        }catch (Exception e){
            e.printStackTrace();
            IO.println(e.getMessage());
            return null;
        }
    }


    @Override
    public boolean delete(Long id) {
        boolean result = postRepository.delete(id);
        if (result) return true;
        throw new RuntimeException("Не удалось удалить пост");
    }
}
