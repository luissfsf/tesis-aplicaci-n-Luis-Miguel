package cesim.immunization.domain.entities;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Modelo de dominio para Immunization (evento de vacunación aplicado).
 * Alineado con la entidad JPA de infraestructura.
 */
public class Immunization {

    private Long id;

    /**
     * Identificador del paciente en el sistema externo.
     */
    private Long patientId;

    /**
     * Código o identificador de la vacuna administrada (mejor que el nombre libre).
     */
    private String vaccineCode;

    /**
     * Estado del registro (ej. "completed", "entered-in-error", "not-done").
     */
    private String status;

    /**
     * Fecha y hora de la aplicación de la vacuna.
     */
    private LocalDateTime occurrenceDateTime;

    /**
     * Profesional o institución que realizó la administración.
     */
    private String performer;

    private String lotNumber;
    private String route;
    private String site;

    /**
     * Número de dosis dentro del esquema (1, 2, booster...).
     */
    private Integer doseNumber;

    private String note;

    /**
     * Fecha en que fue registrado el evento en el sistema.
     */
    private LocalDateTime recordedDate;

    public Immunization() { }

    /**
     * Constructor completo — útil para mapping desde JPA.
     */
    public Immunization(Long id,
                        Long patientId,
                        String vaccineCode,
                        String status,
                        LocalDateTime occurrenceDateTime,
                        String performer,
                        String lotNumber,
                        String route,
                        String site,
                        Integer doseNumber,
                        String note,
                        LocalDateTime recordedDate) {
        this.id = id;
        this.patientId = patientId;
        this.vaccineCode = vaccineCode;
        this.status = status;
        this.occurrenceDateTime = occurrenceDateTime;
        this.performer = performer;
        this.lotNumber = lotNumber;
        this.route = route;
        this.site = site;
        this.doseNumber = doseNumber;
        this.note = note;
        this.recordedDate = recordedDate;
    }

    // --- Getters y Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public String getVaccineCode() { return vaccineCode; }
    public void setVaccineCode(String vaccineCode) { this.vaccineCode = vaccineCode; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getOccurrenceDateTime() { return occurrenceDateTime; }
    public void setOccurrenceDateTime(LocalDateTime occurrenceDateTime) { this.occurrenceDateTime = occurrenceDateTime; }

    public String getPerformer() { return performer; }
    public void setPerformer(String performer) { this.performer = performer; }

    public String getLotNumber() { return lotNumber; }
    public void setLotNumber(String lotNumber) { this.lotNumber = lotNumber; }

    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }

    public String getSite() { return site; }
    public void setSite(String site) { this.site = site; }

    public Integer getDoseNumber() { return doseNumber; }
    public void setDoseNumber(Integer doseNumber) { this.doseNumber = doseNumber; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public LocalDateTime getRecordedDate() { return recordedDate; }
    public void setRecordedDate(LocalDateTime recordedDate) { this.recordedDate = recordedDate; }

    @Override
    public String toString() {
        return "Immunization{" +
                "id=" + id +
                ", patientId=" + patientId +
                ", vaccineCode='" + vaccineCode + '\'' +
                ", status='" + status + '\'' +
                ", occurrenceDateTime=" + occurrenceDateTime +
                ", performer='" + performer + '\'' +
                ", lotNumber='" + lotNumber + '\'' +
                ", route='" + route + '\'' +
                ", site='" + site + '\'' +
                ", doseNumber=" + doseNumber +
                ", note='" + note + '\'' +
                ", recordedDate=" + recordedDate +
                '}';
    }

    // equals / hashCode (basados en id)

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Immunization)) return false;
        Immunization that = (Immunization) o;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
}
