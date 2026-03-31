package cesim.individuals.domain.entities;

import java.time.LocalDate;

/**
 * Medication representa el registro de una vacuna.
 * Según FHIR v5, la vacuna se trata como un medicamento, e incluye
 * información como el código estandarizado, fabricante, forma y datos de lotes.
 */
public record Medication(
    String id,
    Code code,
    String status, // Ej.: "active" u otro estado permitido por FHIR.
    Organization manufacturer,
    Code form,
    Batch batch
) {
    /**
     * Code representa un valor codificado, por ejemplo, usando sistemas como CVX.
     */
    public record Code(String system, String code, String display) {}

    /**
     * Organization representa al fabricante o entidad responsable.
     */
    public record Organization(String id, String name) {}

    /**
     * Batch agrupa la información del lote, con número de lote y fecha de expiración.
     */
    public record Batch(String lotNumber, LocalDate expirationDate) {}
}

