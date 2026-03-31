package cesim.individuals.domain.entities;

import java.time.LocalDate;
/**import java.time.LocalDateTime;*/
import java.util.List;

/**
 * Patient representa a un paciente dentro del sistema FHIR.
 * Esta implementación se utiliza únicamente para consultas, sin capacidades de creación o modificación.
 */
public record Patient(
    String id,
    List<Identifier> identifiers,
    List<Name> names,
    String gender,      // Ej.: "male", "female", "other" o "unknown".
    LocalDate birthDate
) {
    /**
     * Identifier representa el identificador de paciente, normalmente de un sistema externo (p.ej., hospital).
     */
    public record Identifier(String system, String value) {}

    /**
     * Name representa la estructura del nombre de un paciente.
     */
    public record Name(String family, List<String> given) {}
}
