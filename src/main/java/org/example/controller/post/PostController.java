package org.example.controller.post;

import org.example.model.Post;
import org.example.model.PostStatus;
import org.example.model.Writer;

import java.util.List;

public interface PostController {
    List<Post> getAll();

    Post getById(Long id);

    public Post save(String content, int status, Long writerId);

    public Post update(Long id, String content, int status);

    public boolean delete(Long id);
}
