package org.example.service.post;

import org.example.model.Post;
import org.example.model.PostStatus;
import org.example.repository.GenericRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PostServiceImplTest {

    @Mock
    private GenericRepository<Post, Long> postRepository;

    @InjectMocks
    private PostServiceImpl postService;

    private Post testPost;
    private final Long TEST_ID = 1L;
    private final Long USER_ID = 100L;
    private final String CONTENT = "Test content";

    @BeforeEach
    void setUp() {
        testPost = new Post(
                TEST_ID,
                USER_ID,
                CONTENT,
                new Timestamp(System.currentTimeMillis()),
                new Timestamp(System.currentTimeMillis()),
                new ArrayList<>(),
                PostStatus.ACTIVE
        );
    }

    @Test
    void save_Success_ShouldReturnPost() {
        // Arrange
        Post postToSave = new Post(
                USER_ID,
                CONTENT,
                new Timestamp(System.currentTimeMillis()),
                new Timestamp(System.currentTimeMillis()),
                new ArrayList<>(),
                PostStatus.ACTIVE
        );
        when(postRepository.save(any(Post.class))).thenReturn(Optional.of(testPost));

        // Act
        Post result = postService.save(postToSave);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(USER_ID, result.getUserId());
        assertEquals(CONTENT, result.getContent());
        assertEquals(PostStatus.ACTIVE, result.getStatus());
        verify(postRepository, times(1)).save(any(Post.class));
    }

    @Test
    void save_Failure_ShouldThrowRuntimeException() {
        // Arrange
        Post postToSave = new Post(
                USER_ID,
                CONTENT,
                new Timestamp(System.currentTimeMillis()),
                new Timestamp(System.currentTimeMillis()),
                new ArrayList<>(),
                PostStatus.ACTIVE
        );
        when(postRepository.save(any(Post.class))).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> postService.save(postToSave));
        assertEquals("Не удалось сохранить пост", exception.getMessage());
        verify(postRepository, times(1)).save(any(Post.class));
    }

    @Test
    void save_WithNullPost_ShouldHandleGracefully() {
        // Arrange
        when(postRepository.save(null)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class,
                () -> postService.save(null));
        verify(postRepository, times(1)).save(null);
    }

    @Test
    void getAll_Success_ShouldReturnListOfPosts() {
        // Arrange
        Post secondPost = new Post(
                2L,
                USER_ID,
                "Second content",
                new Timestamp(System.currentTimeMillis()),
                new Timestamp(System.currentTimeMillis()),
                new ArrayList<>(),
                PostStatus.UNDER_REVIEW
        );
        List<Post> posts = Arrays.asList(testPost, secondPost);
        when(postRepository.getAll()).thenReturn(posts);

        // Act
        List<Post> result = postService.getAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(CONTENT, result.get(0).getContent());
        assertEquals(PostStatus.ACTIVE, result.get(0).getStatus());
        assertEquals(PostStatus.UNDER_REVIEW, result.get(1).getStatus());
        verify(postRepository, times(1)).getAll();
    }

    @Test
    void getAll_EmptyList_ShouldThrowRuntimeException() {
        // Arrange
        when(postRepository.getAll()).thenReturn(new ArrayList<>());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> postService.getAll());
        assertEquals("Не удалось получить список постов", exception.getMessage());
        verify(postRepository, times(1)).getAll();
    }

    @Test
    void getAll_WithStatus_Success_ShouldReturnFilteredPosts() {
        // Arrange
        Post activePost1 = testPost;
        Post activePost2 = new Post(
                2L,
                USER_ID,
                "Active post 2",
                new Timestamp(System.currentTimeMillis()),
                new Timestamp(System.currentTimeMillis()),
                new ArrayList<>(),
                PostStatus.ACTIVE
        );
        Post underReviewPost = new Post(
                3L,
                USER_ID,
                "Under review",
                new Timestamp(System.currentTimeMillis()),
                new Timestamp(System.currentTimeMillis()),
                new ArrayList<>(),
                PostStatus.UNDER_REVIEW
        );
        Post deletedPost = new Post(
                4L,
                USER_ID,
                "Deleted",
                new Timestamp(System.currentTimeMillis()),
                new Timestamp(System.currentTimeMillis()),
                new ArrayList<>(),
                PostStatus.DELETED
        );

        List<Post> allPosts = Arrays.asList(activePost1, activePost2, underReviewPost, deletedPost);
        when(postRepository.getAll()).thenReturn(allPosts);

        // Act
        List<Post> result = postService.getAll(PostStatus.ACTIVE);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(post -> post.getStatus() == PostStatus.ACTIVE));
        verify(postRepository, times(1)).getAll();
    }

    @ParameterizedTest
    @EnumSource(PostStatus.class)
    void getAll_WithDifferentStatuses_ShouldReturnCorrectFilteredPosts(PostStatus status) {
        // Arrange
        Post postWithStatus = new Post(
                TEST_ID,
                USER_ID,
                CONTENT,
                new Timestamp(System.currentTimeMillis()),
                new Timestamp(System.currentTimeMillis()),
                new ArrayList<>(),
                status
        );
        List<Post> allPosts = Arrays.asList(
                new Post(1L, USER_ID, "Active", new Timestamp(System.currentTimeMillis()),
                        new Timestamp(System.currentTimeMillis()), new ArrayList<>(), PostStatus.ACTIVE),
                new Post(2L, USER_ID, "Under review", new Timestamp(System.currentTimeMillis()),
                        new Timestamp(System.currentTimeMillis()), new ArrayList<>(), PostStatus.UNDER_REVIEW),
                new Post(3L, USER_ID, "Deleted", new Timestamp(System.currentTimeMillis()),
                        new Timestamp(System.currentTimeMillis()), new ArrayList<>(), PostStatus.DELETED)
        );
        when(postRepository.getAll()).thenReturn(allPosts);

        // Act
        List<Post> result = postService.getAll(status);

        // Assert
        assertNotNull(result);
        assertTrue(result.stream().allMatch(post -> post.getStatus() == status));
        verify(postRepository, times(1)).getAll();
    }

    @Test
    void getAll_WithStatus_EmptyList_ShouldThrowRuntimeException() {
        // Arrange
        when(postRepository.getAll()).thenReturn(new ArrayList<>());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> postService.getAll(PostStatus.ACTIVE));
        assertEquals("Не удалось получить список постов", exception.getMessage());
        verify(postRepository, times(1)).getAll();
    }

    @Test
    void getAll_WithStatus_NoPostsWithGivenStatus_ShouldReturnEmptyList() {
        // Arrange
        List<Post> allPosts = Arrays.asList(
                new Post(1L, USER_ID, "Active", new Timestamp(System.currentTimeMillis()),
                        new Timestamp(System.currentTimeMillis()), new ArrayList<>(), PostStatus.ACTIVE),
                new Post(2L, USER_ID, "Under review", new Timestamp(System.currentTimeMillis()),
                        new Timestamp(System.currentTimeMillis()), new ArrayList<>(), PostStatus.UNDER_REVIEW)
        );
        when(postRepository.getAll()).thenReturn(allPosts);

        // Act
        List<Post> result = postService.getAll(PostStatus.DELETED);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(postRepository, times(1)).getAll();
    }

    @Test
    void update_Success_ShouldReturnUpdatedPost() {
        // Arrange
        String updatedContent = "Updated content";
        Post updatedPost = new Post(
                TEST_ID,
                USER_ID,
                updatedContent,
                new Timestamp(System.currentTimeMillis()),
                new Timestamp(System.currentTimeMillis()),
                new ArrayList<>(),
                PostStatus.UNDER_REVIEW
        );
        when(postRepository.update(any(Post.class))).thenReturn(updatedPost);

        // Act
        Post result = postService.update(updatedPost);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(updatedContent, result.getContent());
        assertEquals(PostStatus.UNDER_REVIEW, result.getStatus());
        verify(postRepository, times(1)).update(any(Post.class));
    }

    @Test
    void update_Failure_ShouldThrowRuntimeException() {
        // Arrange
        when(postRepository.update(any(Post.class))).thenReturn(null);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> postService.update(testPost));
        assertEquals("Не удалось обновить пост", exception.getMessage());
        verify(postRepository, times(1)).update(any(Post.class));
    }

    @Test
    void update_WithNullPost_ShouldHandleGracefully() {
        // Arrange
        when(postRepository.update(null)).thenReturn(null);

        // Act & Assert
        assertThrows(RuntimeException.class,
                () -> postService.update(null));
        verify(postRepository, times(1)).update(null);
    }

    @Test
    void getById_Success_ShouldReturnPost() {
        // Arrange
        when(postRepository.getById(TEST_ID)).thenReturn(Optional.of(testPost));

        // Act
        Post result = postService.getById(TEST_ID);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(CONTENT, result.getContent());
        assertEquals(USER_ID, result.getUserId());
        verify(postRepository, times(1)).getById(TEST_ID);
    }

    @Test
    void getById_NotFound_ShouldThrowRuntimeException() {
        // Arrange
        Long nonExistentId = 999L;
        when(postRepository.getById(nonExistentId)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> postService.getById(nonExistentId));
        assertEquals("Пост с ID " + nonExistentId + " не найден", exception.getMessage());
        verify(postRepository, times(1)).getById(nonExistentId);
    }

    @Test
    void getById_WithNullId_ShouldHandleGracefully() {
        // Arrange
        when(postRepository.getById(null)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> postService.getById(null));
        assertTrue(exception.getMessage().contains("не найден"));
        verify(postRepository, times(1)).getById(null);
    }

    @Test
    void delete_Success_ShouldReturnTrue() {
        // Arrange
        when(postRepository.delete(TEST_ID)).thenReturn(true);

        // Act
        boolean result = postService.delete(TEST_ID);

        // Assert
        assertTrue(result);
        verify(postRepository, times(1)).delete(TEST_ID);
    }

    @Test
    void delete_Failure_ShouldThrowRuntimeException() {
        // Arrange
        when(postRepository.delete(TEST_ID)).thenReturn(false);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> postService.delete(TEST_ID));
        assertEquals("Не удалось удалить пост", exception.getMessage());
        verify(postRepository, times(1)).delete(TEST_ID);
    }

    @Test
    void delete_WithNonExistentId_ShouldThrowRuntimeException() {
        // Arrange
        Long nonExistentId = 999L;
        when(postRepository.delete(nonExistentId)).thenReturn(false);

        // Act & Assert
        assertThrows(RuntimeException.class,
                () -> postService.delete(nonExistentId));
        verify(postRepository, times(1)).delete(nonExistentId);
    }

    @Test
    void save_WithPostHavingId_ShouldPassToRepository() {
        // Arrange
        Post postWithId = testPost;
        when(postRepository.save(postWithId)).thenReturn(Optional.of(postWithId));

        // Act
        Post result = postService.save(postWithId);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        verify(postRepository, times(1)).save(postWithId);
    }

    @Test
    void getAll_WithStatus_ShouldNotModifyOriginalList() {
        // Arrange
        List<Post> originalPosts = Arrays.asList(
                new Post(1L, USER_ID, "Post 1", new Timestamp(System.currentTimeMillis()),
                        new Timestamp(System.currentTimeMillis()), new ArrayList<>(), PostStatus.ACTIVE),
                new Post(2L, USER_ID, "Post 2", new Timestamp(System.currentTimeMillis()),
                        new Timestamp(System.currentTimeMillis()), new ArrayList<>(), PostStatus.DELETED)
        );
        when(postRepository.getAll()).thenReturn(originalPosts);

        // Act
        List<Post> result = postService.getAll(PostStatus.ACTIVE);

        // Assert
        assertEquals(1, result.size());
        assertEquals(2, originalPosts.size()); // Original list unchanged
        verify(postRepository, times(1)).getAll();
    }
}