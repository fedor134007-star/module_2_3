package org.example.service.writer;

import org.example.model.Writer;
import org.example.repository.GenericRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WriterServiceImplTest {

    @Mock
    private GenericRepository<Writer, Long> writerRepository;

    @InjectMocks
    private WriterServiceImpl writerService;

    private Writer testWriter;
    private final Long TEST_ID = 1L;
    private final String FIRST_NAME = "John";
    private final String LAST_NAME = "Doe";

    @BeforeEach
    void setUp() {
        testWriter = new Writer(TEST_ID, FIRST_NAME, LAST_NAME, new ArrayList<>());
    }

    @Test
    void save_Success_ShouldReturnWriter() {
        // Arrange
        Writer writerToSave = new Writer(FIRST_NAME, LAST_NAME);
        when(writerRepository.save(any(Writer.class))).thenReturn(Optional.of(testWriter));

        // Act
        Writer result = writerService.save(FIRST_NAME, LAST_NAME);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(FIRST_NAME, result.getFirstName());
        assertEquals(LAST_NAME, result.getLastName());
        verify(writerRepository, times(1)).save(any(Writer.class));
    }

    @Test
    void save_Failure_ShouldThrowRuntimeException() {
        // Arrange
        when(writerRepository.save(any(Writer.class))).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> writerService.save(FIRST_NAME, LAST_NAME));
        assertEquals("Не удалось сохранить пользователя", exception.getMessage());
        verify(writerRepository, times(1)).save(any(Writer.class));
    }

    @Test
    void getAll_Success_ShouldReturnListOfWriters() {
        // Arrange
        List<Writer> writers = Arrays.asList(
                testWriter,
                new Writer(2L, "Jane", "Smith", new ArrayList<>())
        );
        when(writerRepository.getAll()).thenReturn(writers);

        // Act
        List<Writer> result = writerService.getAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(FIRST_NAME, result.get(0).getFirstName());
        verify(writerRepository, times(1)).getAll();
    }

    @Test
    void getAll_EmptyList_ShouldThrowRuntimeException() {
        // Arrange
        when(writerRepository.getAll()).thenReturn(new ArrayList<>());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> writerService.getAll());
        assertEquals("Не удалось получить список пользователей", exception.getMessage());
        verify(writerRepository, times(1)).getAll();
    }

    @Test
    void update_Success_ShouldReturnUpdatedWriter() {
        // Arrange
        String updatedFirstName = "Jonathan";
        String updatedLastName = "Smith";
        Writer updatedWriter = new Writer(TEST_ID, updatedFirstName, updatedLastName, new ArrayList<>());

        when(writerRepository.update(any(Writer.class))).thenReturn(updatedWriter);

        // Act
        Writer result = writerService.update(TEST_ID, updatedFirstName, updatedLastName);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(updatedFirstName, result.getFirstName());
        assertEquals(updatedLastName, result.getLastName());
        verify(writerRepository, times(1)).update(any(Writer.class));
    }

    @Test
    void update_Failure_ShouldThrowRuntimeException() {
        // Arrange
        when(writerRepository.update(any(Writer.class))).thenReturn(null);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> writerService.update(TEST_ID, "NewName", "NewLastName"));
        assertEquals("Не удалось обновить пользователя", exception.getMessage());
        verify(writerRepository, times(1)).update(any(Writer.class));
    }

    @Test
    void getById_Success_ShouldReturnWriter() {
        // Arrange
        when(writerRepository.getById(TEST_ID)).thenReturn(Optional.of(testWriter));

        // Act
        Writer result = writerService.getById(TEST_ID);

        // Assert
        assertNotNull(result);
        assertEquals(TEST_ID, result.getId());
        assertEquals(FIRST_NAME, result.getFirstName());
        assertEquals(LAST_NAME, result.getLastName());
        verify(writerRepository, times(1)).getById(TEST_ID);
    }

    @Test
    void getById_NotFound_ShouldThrowRuntimeException() {
        // Arrange
        Long nonExistentId = 999L;
        when(writerRepository.getById(nonExistentId)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> writerService.getById(nonExistentId));
        assertEquals("Пользователь с ID " + nonExistentId + " не найден", exception.getMessage());
        verify(writerRepository, times(1)).getById(nonExistentId);
    }

    @Test
    void delete_Success_ShouldReturnTrue() {
        // Arrange
        when(writerRepository.delete(TEST_ID)).thenReturn(true);

        // Act
        boolean result = writerService.delete(TEST_ID);

        // Assert
        assertTrue(result);
        verify(writerRepository, times(1)).delete(TEST_ID);
    }

    @Test
    void delete_Failure_ShouldThrowRuntimeException() {
        // Arrange
        when(writerRepository.delete(TEST_ID)).thenReturn(false);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> writerService.delete(TEST_ID));
        assertEquals("Не удалось удалить пользователя", exception.getMessage());
        verify(writerRepository, times(1)).delete(TEST_ID);
    }

    @Test
    void save_WithNullParameters_ShouldHandleGracefully() {
        // Arrange
        when(writerRepository.save(any(Writer.class))).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class,
                () -> writerService.save(null, null));
        verify(writerRepository, times(1)).save(any(Writer.class));
    }

    @Test
    void update_WithZeroId_ShouldCallRepository() {
        // Arrange
        Long zeroId = 0L;
        when(writerRepository.update(any(Writer.class))).thenReturn(null);

        // Act & Assert
        assertThrows(RuntimeException.class,
                () -> writerService.update(zeroId, "Name", "LastName"));
        verify(writerRepository, times(1)).update(any(Writer.class));
    }
}