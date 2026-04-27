package org.example.service.post;

import org.example.model.Post;
import org.example.model.PostStatus;
import org.example.model.Writer;

import java.util.List;

public interface PostService {

    Post save(Post post);

    List<Post> getAll();

    List<Post> getAll(PostStatus status);

    Post update(Post post);

    Post getById(Long id);

    boolean delete(Long id);
}
