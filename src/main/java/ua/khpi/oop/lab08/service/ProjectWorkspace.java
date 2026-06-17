package ua.khpi.oop.lab08.service;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import ua.khpi.oop.lab08.exception.InvalidProjectItemException;
import ua.khpi.oop.lab08.model.ProjectItem;
import ua.khpi.oop.lab08.model.WorkStatus;

public class ProjectWorkspace implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<ProjectItem> items = new ArrayList<>();

    public void addItem(ProjectItem item) throws InvalidProjectItemException {
        if (item == null) {
            throw new InvalidProjectItemException("Project item must not be null");
        }
        if (findById(item.getId()).isPresent()) {
            throw new InvalidProjectItemException("Duplicate project item id: " + item.getId());
        }
        items.add(item);
    }

    public List<ProjectItem> getItems() {
        return List.copyOf(items);
    }

    public Optional<ProjectItem> findById(String id) {
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }
        return items.stream()
                .filter(item -> item.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    public List<ProjectItem> findByStatus(WorkStatus status) {
        return items.stream()
                .filter(item -> item.getStatus() == status)
                .toList();
    }

    public int size() {
        return items.size();
    }
}
