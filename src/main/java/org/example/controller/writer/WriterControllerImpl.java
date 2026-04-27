package org.example.controller.writer;

import org.example.model.Writer;
import org.example.service.writer.WriterService;

import java.util.List;

public class WriterControllerImpl implements WriterController {

    private WriterService writerService;

    public WriterControllerImpl(WriterService writerService) {
        this.writerService = writerService;
    }

    public void setWriterService(WriterService writerService) {
        this.writerService = writerService;
    }

    @Override
    public List<Writer> getAll() {
        return writerService.getAll();
    }

    @Override
    public Writer getById(Long id) {
        return writerService.getById(id);
    }

    @Override
    public Writer save(String firstName, String lastName) {
        return writerService.save(firstName, lastName);
    }

    @Override
    public Writer update(Long id, String firstName, String lastName) {
        return writerService.update(id, firstName, lastName);
    }

    @Override
    public boolean delete(Long id) {
        return writerService.delete(id);
    }
}
