package org.example.controller.writer;

import org.example.model.Writer;

import java.util.List;

public interface WriterController {
    List<Writer> getAll();

    Writer getById(Long id);

    public Writer save(String firstName, String lastName);

    public Writer update(Long id, String firstName, String lastName);

    public boolean delete(Long id);
}
