package ua.khpi.oop.lab05.model;

public class EducationalBuilding extends PublicBuilding {
    private final String institutionName;
    private int classrooms;

    public EducationalBuilding(
            String address,
            int floors,
            String serviceType,
            int dailyVisitors,
            String institutionName,
            int classrooms
    ) {
        super(address, floors, serviceType, dailyVisitors);
        if (institutionName == null || institutionName.isBlank()) {
            throw new IllegalArgumentException("institutionName must not be empty");
        }
        if (classrooms < 1) {
            throw new IllegalArgumentException("classrooms must be positive");
        }
        this.institutionName = institutionName;
        this.classrooms = classrooms;
    }

    public String getInstitutionName() {
        return institutionName;
    }

    public int getClassrooms() {
        return classrooms;
    }

    public void addClassrooms(int amount) {
        if (amount < 1) {
            throw new IllegalArgumentException("amount must be positive");
        }
        classrooms += amount;
    }

    @Override
    public String description() {
        return super.description()
                + ", institutionName=" + institutionName
                + ", classrooms=" + classrooms;
    }
}
