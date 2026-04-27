package org.example.service.writer;

import org.example.model.Writer;
import org.example.repository.GenericRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class WriterServiceImpl implements WriterService {

    private final GenericRepository<Writer, Long> writerRepository;

    public WriterServiceImpl(GenericRepository<Writer, Long> writerRepository) {
        this.writerRepository = writerRepository;
    }


    @Override
    public Writer save(String name, String last_name) {
        Writer writer = new Writer(name,  last_name);
        Optional<Writer> optionalWriter = writerRepository.save(writer);
        if (optionalWriter.isPresent()) return optionalWriter.get();
        throw new RuntimeException("Не удалось сохранить пользователя");
    }


    @Override
    public List<Writer> getAll() {
        List<Writer> list = writerRepository.getAll();
        if (!list.isEmpty()) return list;
        throw new RuntimeException("Не удалось получить список пользователей");
    }


    @Override
    public Writer update(long id, String firstName, String lastName) {
        Writer writer = new Writer(id, firstName, lastName, new ArrayList<>());
        Writer writerUpd = writerRepository.update(writer);
        if (writerUpd != null) return writerUpd;
        throw new RuntimeException("Не удалось обновить пользователя");
    }


    @Override
    public Writer getById(Long id) {
        Optional<Writer> optionalWriter = writerRepository.getById(id);
        if (optionalWriter.isPresent()) return optionalWriter.get();
        throw new RuntimeException("Пользователь с ID " + id + " не найден");
    }


    @Override
    public boolean delete(Long id) {
        boolean result = writerRepository.delete(id);
        if (result) return true;
        throw new RuntimeException("Не удалось удалить пользователя");
    }
}














