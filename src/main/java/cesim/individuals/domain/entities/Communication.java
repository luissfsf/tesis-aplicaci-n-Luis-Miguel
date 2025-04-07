package cesim.individuals.domain.entities;

public record Communication(
    CodeableConcept language,
    Boolean preferred
) {}
