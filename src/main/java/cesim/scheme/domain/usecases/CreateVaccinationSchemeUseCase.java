package cesim.scheme.domain.usecases;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cesim.scheme.domain.entities.VaccinationScheme;
import cesim.scheme.domain.repositories.VaccinationSchemeRepository;

@Service
public class CreateVaccinationSchemeUseCase {

    private final VaccinationSchemeRepository repository;

    public CreateVaccinationSchemeUseCase(VaccinationSchemeRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public VaccinationScheme execute(VaccinationScheme scheme) {

        // ============================
        // VALIDACIONES DEL ESQUEMA
        // ============================

        // 1. Nombre obligatorio
        if (scheme.getName() == null || scheme.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del esquema es obligatorio.");
        }

        // 2. Nombre no duplicado
        repository.findAll().stream()
                .filter(s -> s.getName().equalsIgnoreCase(scheme.getName()))
                .findFirst()
                .ifPresent(s -> {
                    throw new IllegalArgumentException(
                            "Ya existe un esquema con el nombre: " + scheme.getName()
                    );
                });

        // 3. Debe tener al menos una dosis
        if (scheme.getDoses() == null || scheme.getDoses().isEmpty()) {
            throw new IllegalArgumentException("El esquema debe contener al menos una dosis.");
        }

        // 4. Validar orden de dosis (1,2,3...)
        for (int i = 0; i < scheme.getDoses().size(); i++) {
            var dose = scheme.getDoses().get(i);
            if (dose.getOrderNumber() <= 0) {
                throw new IllegalArgumentException("El número de orden de cada dosis es obligatorio y debe ser mayor que 0.");
            }
        }

        // 5. Validar ageRange formato correcto
        if (scheme.getAgeRange() != null && !scheme.getAgeRange().matches("^\\d+-\\d+$")) {
            throw new IllegalArgumentException("ageRange debe tener formato 'min-max' en meses. Ejemplo: 0-24");
        }

        // 6. Validaciones por dosis
        scheme.getDoses().forEach(d -> {
            if (d.getVaccineName() == null || d.getVaccineName().trim().isEmpty()) {
                throw new IllegalArgumentException("Cada dosis debe contener un nombre de vacuna.");
            }

            if (d.getMinAgeMonths() < 0) {
                throw new IllegalArgumentException("minAgeMonths no puede ser negativo.");
            }

            if (d.getIntervalDays() < 0) {
                throw new IllegalArgumentException("intervalDays no puede ser negativo e igual a 0.");
            }
        });

        // ============================
        // SI TODO OK → ACTIVAMOS Y GUARDAMOS
        // ============================
        scheme.setActive(true);
        return repository.save(scheme);
    }
}
