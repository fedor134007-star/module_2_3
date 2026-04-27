package org.example.service.label;

import org.example.model.Label;
import org.example.repository.GenericRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LabelServiceImplTest {

    @Mock
    private GenericRepository<Label, Long> labelRepository;

    @InjectMocks
    private LabelServiceImpl labelService;

    private Label testLabel;
    private final Long TEST_ID = 1L;
    private final Long POST_ID = 100L;
    private final String LABEL_NAME = "Important";

    @BeforeEach
    void setUp() {
        testLabel = new Label(TEST_ID, LABEL_NAME, POST_ID);
    }

    @Test
    void save_Success_ShouldReturnLabel() {
        // Arrange
        Label labelToSave = new Label(LABEL_NAME, POST_ID);
        when(labelRepository.save(any(Label.class))).thenReturn(Optional.of(testLabel));

        // Act
        Label result = labelService.save(labelToSave);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(LABEL_NAME, result.getName());
        assertEquals(POST_ID, result.getPostId());
        verify(labelRepository, times(1)).save(any(Label.class));
    }

    @Test
    void save_WithAllFieldsConstructor_ShouldReturnLabel() {
        // Arrange
        Label labelWithAllFields = new Label(null, LABEL_NAME, POST_ID);
        when(labelRepository.save(any(Label.class))).thenReturn(Optional.of(testLabel));

        // Act
        Label result = labelService.save(labelWithAllFields);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(LABEL_NAME, result.getName());
        verify(labelRepository, times(1)).save(any(Label.class));
    }

    @Test
    void save_Failure_ShouldThrowRuntimeException() {
        // Arrange
        Label labelToSave = new Label(LABEL_NAME, POST_ID);
        when(labelRepository.save(any(Label.class))).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> labelService.save(labelToSave));
        assertEquals("Не удалось сохранить лейбл", exception.getMessage());
        verify(labelRepository, times(1)).save(any(Label.class));
    }

    @Test
    void save_WithNullLabel_ShouldHandleGracefully() {
        // Arrange
        when(labelRepository.save(null)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class,
                () -> labelService.save(null));
        verify(labelRepository, times(1)).save(null);
    }

    @Test
    void save_WithLabelHavingId_ShouldPassToRepository() {
        // Arrange
        Label labelWithId = testLabel;
        when(labelRepository.save(labelWithId)).thenReturn(Optional.of(labelWithId));

        // Act
        Label result = labelService.save(labelWithId);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(LABEL_NAME, result.getName());
        verify(labelRepository, times(1)).save(labelWithId);
    }

    @Test
    void getAll_Success_ShouldReturnListOfLabels() {
        // Arrange
        Label secondLabel = new Label(2L, "Urgent", POST_ID);
        Label thirdLabel = new Label(3L, "Bug", 101L);
        List<Label> labels = Arrays.asList(testLabel, secondLabel, thirdLabel);
        when(labelRepository.getAll()).thenReturn(labels);

        // Act
        List<Label> result = labelService.getAll();

        // Assert
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(LABEL_NAME, result.get(0).getName());
        assertEquals("Urgent", result.get(1).getName());
        assertEquals("Bug", result.get(2).getName());
        verify(labelRepository, times(1)).getAll();
    }

    @Test
    void getAll_EmptyList_ShouldThrowRuntimeException() {
        // Arrange
        when(labelRepository.getAll()).thenReturn(List.of());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> labelService.getAll());
        assertEquals("Не удалось получить список лейблов", exception.getMessage());
        verify(labelRepository, times(1)).getAll();
    }

    @Test
    void getAll_SingleLabel_ShouldReturnListWithOneLabel() {
        // Arrange
        List<Label> labels = List.of(testLabel);
        when(labelRepository.getAll()).thenReturn(labels);

        // Act
        List<Label> result = labelService.getAll();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testLabel.getId(), result.get(0).getId());
        verify(labelRepository, times(1)).getAll();
    }

    @Test
    void update_Success_ShouldReturnUpdatedLabel() {
        // Arrange
        String updatedName = "Critical";
        Label updatedLabel = new Label(TEST_ID, updatedName, POST_ID);
        when(labelRepository.update(any(Label.class))).thenReturn(updatedLabel);

        // Act
        Label result = labelService.update(updatedLabel);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(updatedName, result.getName());
        assertEquals(POST_ID, result.getPostId());
        verify(labelRepository, times(1)).update(any(Label.class));
    }

    @Test
    void update_WithChangedPostId_ShouldReturnUpdatedLabel() {
        // Arrange
        Long newPostId = 200L;
        Label updatedLabel = new Label(TEST_ID, LABEL_NAME, newPostId);
        when(labelRepository.update(updatedLabel)).thenReturn(updatedLabel);

        // Act
        Label result = labelService.update(updatedLabel);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(newPostId, result.getPostId());
        verify(labelRepository, times(1)).update(updatedLabel);
    }

    @Test
    void update_Failure_ShouldThrowRuntimeException() {
        // Arrange
        when(labelRepository.update(any(Label.class))).thenReturn(null);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> labelService.update(testLabel));
        assertEquals("Не удалось обновить лейбл", exception.getMessage());
        verify(labelRepository, times(1)).update(any(Label.class));
    }

    @Test
    void update_WithNullLabel_ShouldHandleGracefully() {
        // Arrange
        when(labelRepository.update(null)).thenReturn(null);

        // Act & Assert
        assertThrows(RuntimeException.class,
                () -> labelService.update(null));
        verify(labelRepository, times(1)).update(null);
    }

    @Test
    void update_WithLabelWithoutId_ShouldHandleGracefully() {
        // Arrange
        Label labelWithoutId = new Label(LABEL_NAME, POST_ID);
        when(labelRepository.update(labelWithoutId)).thenReturn(null);

        // Act & Assert
        assertThrows(RuntimeException.class,
                () -> labelService.update(labelWithoutId));
        verify(labelRepository, times(1)).update(labelWithoutId);
    }

    @Test
    void getById_Success_ShouldReturnLabel() {
        // Arrange
        when(labelRepository.getById(TEST_ID)).thenReturn(Optional.of(testLabel));

        // Act
        Label result = labelService.getById(TEST_ID);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(LABEL_NAME, result.getName());
        assertEquals(POST_ID, result.getPostId());
        verify(labelRepository, times(1)).getById(TEST_ID);
    }

    @Test
    void getById_NotFound_ShouldThrowRuntimeException() {
        // Arrange
        Long nonExistentId = 999L;
        when(labelRepository.getById(nonExistentId)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> labelService.getById(nonExistentId));
        assertEquals("Лейбл с ID " + nonExistentId + " не найден", exception.getMessage());
        verify(labelRepository, times(1)).getById(nonExistentId);
    }

    @Test
    void getById_WithNullId_ShouldThrowRuntimeException() {
        // Arrange
        when(labelRepository.getById(null)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> labelService.getById(null));
        assertTrue(exception.getMessage().contains("не найден"));
        verify(labelRepository, times(1)).getById(null);
    }

    @Test
    void getById_WithZeroId_ShouldThrowRuntimeException() {
        // Arrange
        Long zeroId = 0L;
        when(labelRepository.getById(zeroId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class,
                () -> labelService.getById(zeroId));
        verify(labelRepository, times(1)).getById(zeroId);
    }

    @Test
    void delete_Success_ShouldReturnTrue() {
        // Arrange
        when(labelRepository.delete(TEST_ID)).thenReturn(true);

        // Act
        boolean result = labelService.delete(TEST_ID);

        // Assert
        assertTrue(result);
        verify(labelRepository, times(1)).delete(TEST_ID);
    }

    @Test
    void delete_Failure_ShouldThrowRuntimeException() {
        // Arrange
        when(labelRepository.delete(TEST_ID)).thenReturn(false);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> labelService.delete(TEST_ID));
        assertEquals("Не удалось удалить лейбл", exception.getMessage());
        verify(labelRepository, times(1)).delete(TEST_ID);
    }

    @Test
    void delete_WithNonExistentId_ShouldThrowRuntimeException() {
        // Arrange
        Long nonExistentId = 999L;
        when(labelRepository.delete(nonExistentId)).thenReturn(false);

        // Act & Assert
        assertThrows(RuntimeException.class,
                () -> labelService.delete(nonExistentId));
        verify(labelRepository, times(1)).delete(nonExistentId);
    }

    @Test
    void delete_WithNullId_ShouldHandleGracefully() {
        // Arrange
        when(labelRepository.delete(null)).thenReturn(false);

        // Act & Assert
        assertThrows(RuntimeException.class,
                () -> labelService.delete(null));
        verify(labelRepository, times(1)).delete(null);
    }

    @Test
    void save_WithLabelHavingOnlyNameAndPostId_ShouldWorkCorrectly() {
        // Arrange
        Label labelWithoutId = new Label("TestLabel", 500L);
        Label savedLabel = new Label(10L, "TestLabel", 500L);
        when(labelRepository.save(labelWithoutId)).thenReturn(Optional.of(savedLabel));

        // Act
        Label result = labelService.save(labelWithoutId);

        // Assert
        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals("TestLabel", result.getName());
        assertEquals(500L, result.getPostId());
        verify(labelRepository, times(1)).save(labelWithoutId);
    }

    @Test
    void save_WithLabelHavingIdAndNameOnly_ShouldWorkCorrectly() {
        // Arrange
        Label labelWithIdOnly = new Label(TEST_ID, LABEL_NAME);
        Label savedLabel = new Label(TEST_ID, LABEL_NAME, null);
        when(labelRepository.save(labelWithIdOnly)).thenReturn(Optional.of(savedLabel));

        // Act
        Label result = labelService.save(labelWithIdOnly);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(LABEL_NAME, result.getName());
        assertNull(result.getPostId());
        verify(labelRepository, times(1)).save(labelWithIdOnly);
    }

    @Test
    void update_WithLabelHavingOnlyIdAndName_ShouldWorkCorrectly() {
        // Arrange
        Label labelWithIdOnly = new Label(TEST_ID, "UpdatedName");
        when(labelRepository.update(labelWithIdOnly)).thenReturn(labelWithIdOnly);

        // Act
        Label result = labelService.update(labelWithIdOnly);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals("UpdatedName", result.getName());
        verify(labelRepository, times(1)).update(labelWithIdOnly);
    }

    @Test
    void multipleOperations_ShouldWorkSequentially() {
        // Arrange
        Label newLabel = new Label("NewLabel", POST_ID);
        Label savedLabel = new Label(5L, "NewLabel", POST_ID);
        Label updatedLabel = new Label(5L, "UpdatedLabel", POST_ID);

        when(labelRepository.save(newLabel)).thenReturn(Optional.of(savedLabel));
        when(labelRepository.update(updatedLabel)).thenReturn(updatedLabel);
        when(labelRepository.delete(5L)).thenReturn(true);

        // Act
        Label saveResult = labelService.save(newLabel);
        Label updateResult = labelService.update(updatedLabel);
        boolean deleteResult = labelService.delete(5L);

        // Assert
        assertNotNull(saveResult);
        assertEquals(5L, saveResult.getId());
        assertNotNull(updateResult);
        assertEquals("UpdatedLabel", updateResult.getName());
        assertTrue(deleteResult);

        verify(labelRepository, times(1)).save(newLabel);
        verify(labelRepository, times(1)).update(updatedLabel);
        verify(labelRepository, times(1)).delete(5L);
    }
}