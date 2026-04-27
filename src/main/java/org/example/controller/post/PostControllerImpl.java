package org.example.controller.post;


import org.example.model.Post;
import org.example.model.PostStatus;
import org.example.service.post.PostService;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class PostControllerImpl implements PostController {

    PostService postService;

    public PostControllerImpl(PostService postService) {
        this.postService = postService;
    }

    @Override
    public List<Post> getAll() {
        return postService.getAll();
    }

    @Override
    public Post getById(Long id) {
        return postService.getById(id);
    }


    @Override
    public Post save(String content, int status, Long writerId) {
        return postService.save(new Post(
                writerId,
                content,
                new Timestamp(System.currentTimeMillis()),
                new Timestamp(System.currentTimeMillis()),
                new ArrayList<>(),
                PostStatus.getStatus(status)
        ));
    }

    @Override
    public Post update(Long id, String content, int status) {
        return postService.update(new Post(id, content, PostStatus.getStatus(status)));
    }

    @Override
    public boolean delete(Long id) {
        return postService.delete(id);
    }
}
