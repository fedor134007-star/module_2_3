package org.example.controller.label;

import org.example.model.Label;
import org.example.model.Writer;

import java.util.List;

public interface LabelController {

    List<Label> getAll();

    Label getById(Long id);

    public Label save(String name, Long postId);

    public Label update(Long id ,String name);

    public boolean delete(Long id);
}
