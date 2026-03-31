package cesim.immunization.infrastructure.persistence;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "immunizations")
public class ImmunizationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // FHIR: reference to the patient (external system)
    @Column(name = "patient_id", nullable = false)
    private Long patientId;

    // Vaccine administered (can link to VaccineEntity if you want later)
    @Column(name = "vaccine_code", nullable = false)
    private String vaccineCode;

    // FHIR: status (completed, not-done, entered-in-error)
    @Column(nullable = false)
    private String status;

    @Column(name = "occurrence_date_time", nullable = false)
    private LocalDateTime occurrenceDateTime;

    private String performer; // name or id of professional who applied
    private String lotNumber;
    private String route;
    private String site;

    @Column(name = "dose_number")
    private Integer doseNumber;

    private String note;

    @Column(name = "recorded_date")
    private LocalDateTime recordedDate;

    // --- Getters & Setters ---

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
}
