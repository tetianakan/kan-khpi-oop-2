package ua.khpi.oop.lab05.model;

public final class MedicalBuilding extends PublicBuilding {
    private final int departmentCount;
    private final boolean hasEmergencyService;

    public MedicalBuilding(
            String address,
            int floors,
            String serviceType,
            int dailyVisitors,
            int departmentCount,
            boolean hasEmergencyService
    ) {
        super(address, floors, serviceType, dailyVisitors);
        if (departmentCount < 1) {
            throw new IllegalArgumentException("departmentCount must be positive");
        }
        this.departmentCount = departmentCount;
        this.hasEmergencyService = hasEmergencyService;
    }

    public int getDepartmentCount() {
        return departmentCount;
    }

    public boolean hasEmergencyService() {
        return hasEmergencyService;
    }

    @Override
    public String description() {
        return super.description()
                + ", departmentCount=" + departmentCount
                + ", hasEmergencyService=" + hasEmergencyService;
    }
}
