package cesim.individuals.domain.entities;

/**
 * ActivityDefinition define una acción específica dentro de un plan (por ejemplo, una dosis).
 * Se incluye descripción, estado y parámetros de timing para la administración.
 */
public record ActivityDefinition(
    String id,
    String title,
    String status, // Ej.: "active".
    String description,
    Timing timing // Representa los parámetros temporales o repetición de la acción.
) {
    /**
     * Timing representa una versión simplificada de los parámetros de tiempo (Timing de FHIR).
     */
    public record Timing(
        Repeat repeat
    ) {
        /**
         * Repeat agrupa la duración o intervalo para la acción.
         */
        public record Repeat(Duration duration) {
            /**
             * Duration encapsula el valor y la unidad (por ej., días, semanas).
             */
            public record Duration(long value, String unit) {} // Ej.: value=21, unit="day"
        }
    }
}

