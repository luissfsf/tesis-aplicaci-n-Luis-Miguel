package cesim.individuals.domain.entities;

import java.util.List;

/**
 * PlanDefinition define un esquema de vacunación.
 * Aquí se identifica el plan global y se agrupan las acciones (referenciadas a ActivityDefinition) que lo componen.
 */
public record PlanDefinition(
    String id,
    String title,
    String status, // Ej.: "active" o "draft".
    List<Action> actions
) {
    /**
     * Action representa cada acción que forma parte del plan.
     * La propiedad 'definitionCanonical' es una referencia canónica al ActivityDefinition correspondiente.
     */
    public record Action(String title, String definitionCanonical) {}
}




