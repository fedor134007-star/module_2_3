package org.example.service.label;

import org.example.model.Label;

import java.util.List;

public interface LabelService {

    Label save(Label label);

    List<Label> getAll();

    Label update(Label label);

    Label getById(Long id);

    boolean delete(Long id);


}
