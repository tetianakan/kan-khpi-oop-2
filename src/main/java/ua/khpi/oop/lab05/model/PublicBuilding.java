package ua.khpi.oop.lab05.model;

public class PublicBuilding extends Building {
    private final String serviceType;
    private int dailyVisitors;

    public PublicBuilding(String address, int floors, String serviceType, int dailyVisitors) {
        super(address, floors);
        if (serviceType == null || serviceType.isBlank()) {
            throw new IllegalArgumentException("serviceType must not be empty");
        }
        if (dailyVisitors < 0) {
            throw new IllegalArgumentException("dailyVisitors must not be negative");
        }
        this.serviceType = serviceType;
        this.dailyVisitors = dailyVisitors;
    }

    public String getServiceType() {
        return serviceType;
    }

    public int getDailyVisitors() {
        return dailyVisitors;
    }

    public void registerVisitors(int visitors) {
        if (visitors < 0) {
            throw new IllegalArgumentException("visitors must not be negative");
        }
        dailyVisitors += visitors;
    }

    @Override
    public String description() {
        return super.description()
                + ", serviceType=" + serviceType
                + ", dailyVisitors=" + dailyVisitors;
    }
}
