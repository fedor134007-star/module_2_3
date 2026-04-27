package org.example.service.label;

import org.example.model.Label;
import org.example.repository.GenericRepository;

import java.util.List;
import java.util.Optional;

public class LabelServiceImpl implements LabelService {

    private final GenericRepository<Label, Long> labelRepository;

    public LabelServiceImpl(GenericRepository<Label, Long> labelRepository) {
        this.labelRepository = labelRepository;
    }


    @Override
    public Label save(Label label) {
        Optional<Label> optionalLabel = labelRepository.save(label);
        if (optionalLabel.isPresent()) return optionalLabel.get();
        throw new RuntimeException("Не удалось сохранить лейбл");
    }

    @Override
    public List<Label> getAll() {
        List<Label> list = labelRepository.getAll();
        if (!list.isEmpty()) return list;
        throw new RuntimeException("Не удалось получить список лейблов");
    }

    @Override
    public Label update(Label label) {
        Label labelUpd = labelRepository.update(label);
        if (labelUpd != null) return labelUpd;
        throw new RuntimeException("Не удалось обновить лейбл");
    }

    @Override
    public Label getById(Long id) {
        Optional<Label> optionalLabel = labelRepository.getById(id);
        if (optionalLabel.isPresent()) return optionalLabel.get();
        throw new RuntimeException("Лейбл с ID " + id + " не найден");
    }

    @Override
    public boolean delete(Long id) {
        boolean result = labelRepository.delete(id);
        if (result) return true;
        throw new RuntimeException("Не удалось удалить лейбл");
    }
}
