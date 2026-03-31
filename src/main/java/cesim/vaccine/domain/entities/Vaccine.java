package cesim.vaccine.domain.entities;

import java.time.LocalDate;

public class Vaccine {

    private Long id;
    private String vaccineName;
    private String route;
    private String anatomicalSite;
    private LocalDate administrationDate;
    private boolean active;

    public Vaccine() {}

    public Vaccine(Long id, String vaccineName, String route, String anatomicalSite,
                   LocalDate administrationDate, boolean active) {
        this.id = id;
        this.vaccineName = vaccineName;
        this.route = route;
        this.anatomicalSite = anatomicalSite;
        this.administrationDate = administrationDate;
        this.active = active;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getVaccineName() { return vaccineName; }
    public void setVaccineName(String vaccineName) { this.vaccineName = vaccineName; }

    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }

    public String getAnatomicalSite() { return anatomicalSite; }
    public void setAnatomicalSite(String anatomicalSite) { this.anatomicalSite = anatomicalSite; }

    public java.time.LocalDate getAdministrationDate() { return administrationDate; }
    public void setAdministrationDate(java.time.LocalDate administrationDate) { this.administrationDate = administrationDate; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
