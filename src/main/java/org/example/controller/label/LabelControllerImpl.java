package org.example.controller.label;

import org.example.model.Label;
import org.example.service.label.LabelService;

import java.util.List;

public class LabelControllerImpl implements LabelController {

    LabelService labelService;

    public LabelControllerImpl(LabelService labelService) {
        this.labelService = labelService;
    }

    @Override
    public List<Label> getAll() {
        return labelService.getAll();
    }

    @Override
    public Label getById(Long id) {
        return labelService.getById(id);
    }

    @Override
    public Label save(String name, Long postId) {
        return labelService.save(new Label(name, postId));
    }

    @Override
    public Label update(Long id, String name) {
        return labelService.update(new Label(id, name));
    }

    @Override
    public boolean delete(Long id) {
        return labelService.delete(id);
    }
}
