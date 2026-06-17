package ua.khpi.oop.lab08.model;

import java.io.Serializable;

public interface ProjectItem extends Serializable {
    String getId();

    String getTitle();

    WorkStatus getStatus();

    String toTextLine();
}
