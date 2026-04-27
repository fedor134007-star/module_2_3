package org.example.service.writer;

import org.example.model.Writer;

import java.util.List;

public interface WriterService {

    Writer save(String name, String last_name);

    List<Writer> getAll();

    Writer update(long id, String firstName, String lastName);

    Writer getById(Long id);

    boolean delete(Long id);
}
