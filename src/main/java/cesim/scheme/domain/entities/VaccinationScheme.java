package cesim.scheme.domain.entities;

import java.util.List;

public class VaccinationScheme {

    private Long id;
    private String name;
    private String description;
    private boolean active;
    private String ageRange;
    private List<Dose> doses;

    public VaccinationScheme(Long id, String name, String description, boolean active,
                             String ageRange, List<Dose> doses) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.active = active;
        this.ageRange = ageRange;
        this.doses = doses;
    }

    public VaccinationScheme() { }

    // --- Getters y Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public String getAgeRange() { return ageRange; }
    public void setAgeRange(String ageRange) { this.ageRange = ageRange; }

    public List<Dose> getDoses() { return doses; }
    public void setDoses(List<Dose> doses) { this.doses = doses; }

    // --- Clase interna Dose ---
    public static class Dose {
        private Long id;
        private int orderNumber;
        private String vaccineName; // ✅ ahora usamos el nombre, no el ID
        private int minAgeMonths;
        private int intervalDays;
        private String route;
        private String anatomicalSite;

        public Dose(Long id, int orderNumber, String vaccineName,
                    int minAgeMonths, int intervalDays,
                    String route, String anatomicalSite) {
            this.id = id;
            this.orderNumber = orderNumber;
            this.vaccineName = vaccineName;
            this.minAgeMonths = minAgeMonths;
            this.intervalDays = intervalDays;
            this.route = route;
            this.anatomicalSite = anatomicalSite;
        }

        public Dose() { }

        // Getters y Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public int getOrderNumber() { return orderNumber; }
        public void setOrderNumber(int orderNumber) { this.orderNumber = orderNumber; }

        public String getVaccineName() { return vaccineName; }
        public void setVaccineName(String vaccineName) { this.vaccineName = vaccineName; }

        public int getMinAgeMonths() { return minAgeMonths; }
        public void setMinAgeMonths(int minAgeMonths) { this.minAgeMonths = minAgeMonths; }

        public int getIntervalDays() { return intervalDays; }
        public void setIntervalDays(int intervalDays) { this.intervalDays = intervalDays; }

        public String getRoute() { return route; }
        public void setRoute(String route) { this.route = route; }

        public String getAnatomicalSite() { return anatomicalSite; }
        public void setAnatomicalSite(String anatomicalSite) { this.anatomicalSite = anatomicalSite; }
    }
}
