package cesim.scheme.infrastructure.persistence;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "vaccination_schemes")
public class VaccinationSchemeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String description;

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false)
    private String ageRange;

    @OneToMany(
        mappedBy = "scheme",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    private List<DoseEntity> doses = new ArrayList<>();

    // ========= Getters y Setters =========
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

    public List<DoseEntity> getDoses() { return doses; }

    public void setDoses(List<DoseEntity> doses) {
        this.doses.clear();
        if (doses != null) {
            doses.forEach(this::addDose);
        }
    }

    // ========= Métodos de conveniencia =========
    public void addDose(DoseEntity dose) {
        doses.add(dose);
        dose.setScheme(this);
    }

    public void removeDose(DoseEntity dose) {
        doses.remove(dose);
        dose.setScheme(null);
    }
}
