
package cesim.individuals.domain.entities;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Immunization registra el evento de administración de una vacuna.
 * Se utiliza para la asignación (creación del registro) y para la consulta del historial inmunológico.
 */
public record Immunization(
    String id,
    String status, // Ej.: "completed"
    Medication.Code vaccineCode, // Código de la vacuna administrada (usando el record Code de Medication)
    PatientReference patient,      // Referencia al paciente.
    LocalDateTime occurrenceDateTime, // Fecha y hora de administración.
    String lotNumber,
    List<Performer> performers      // Lista de profesionales que administraron la vacuna.
) {
    /**
     * PatientReference vincula el evento con el paciente correspondiente.
     */
    public record PatientReference(String reference, String display) {}

    /**
     * Performer representa al profesional (Practitioner) que aplicó la vacuna.
     */
    public record Performer(PractitionerReference actor) {}

    /**
     * PractitionerReference es una referencia al recurso Practitioner. s
     */
    public record PractitionerReference(String reference, String display) {}
}
