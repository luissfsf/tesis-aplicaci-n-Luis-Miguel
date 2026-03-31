package cesim.scheme.infrastructure.persistence;

import cesim.vaccine.infrastructure.persistence.VaccineEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "doses")
public class DoseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Número de orden dentro del esquema (1, 2, refuerzo, etc.)
     */
    @Column(nullable = false)
    private int orderNumber;

    /**
     * Edad mínima del paciente en meses para esta dosis.
     */
    private int minAgeMonths;

    /**
     * Intervalo en días desde la dosis anterior.
     */
    private int intervalDays;

    private String route;
    private String anatomicalSite;

    /**
     * Vacuna utilizada en esta dosis.
     * Se asume que VaccineEntity está en cesim.vaccine.infrastructure.persistence
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vaccine_id", nullable = false)
    private VaccineEntity vaccine;

    /**
     * Esquema al que pertenece esta dosis.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scheme_id", nullable = false)
    private VaccinationSchemeEntity scheme;

    // --- Getters y Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getOrderNumber() { return orderNumber; }
    public void setOrderNumber(int orderNumber) { this.orderNumber = orderNumber; }

    public int getMinAgeMonths() { return minAgeMonths; }
    public void setMinAgeMonths(int minAgeMonths) { this.minAgeMonths = minAgeMonths; }

    public int getIntervalDays() { return intervalDays; }
    public void setIntervalDays(int intervalDays) { this.intervalDays = intervalDays; }

    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }

    public String getAnatomicalSite() { return anatomicalSite; }
    public void setAnatomicalSite(String anatomicalSite) { this.anatomicalSite = anatomicalSite; }

    public VaccineEntity getVaccine() { return vaccine; }
    public void setVaccine(VaccineEntity vaccine) { this.vaccine = vaccine; }

    public VaccinationSchemeEntity getScheme() { return scheme; }
    public void setScheme(VaccinationSchemeEntity scheme) { this.scheme = scheme; }
}
