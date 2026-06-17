package ua.khpi.oop.lab05.model;

public final class UniversityCampusBuilding extends EducationalBuilding {
    private final String facultyName;
    private int laboratories;

    public UniversityCampusBuilding(
            String address,
            int floors,
            String serviceType,
            int dailyVisitors,
            String institutionName,
            int classrooms,
            String facultyName,
            int laboratories
    ) {
        super(address, floors, serviceType, dailyVisitors, institutionName, classrooms);
        if (facultyName == null || facultyName.isBlank()) {
            throw new IllegalArgumentException("facultyName must not be empty");
        }
        if (laboratories < 0) {
            throw new IllegalArgumentException("laboratories must not be negative");
        }
        this.facultyName = facultyName;
        this.laboratories = laboratories;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public int getLaboratories() {
        return laboratories;
    }

    public void addLaboratories(int amount) {
        if (amount < 1) {
            throw new IllegalArgumentException("amount must be positive");
        }
        laboratories += amount;
    }

    @Override
    public String description() {
        return super.description()
                + ", facultyName=" + facultyName
                + ", laboratories=" + laboratories;
    }
}
