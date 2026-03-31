package cesim.immunization.domain.usecases;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import cesim.immunization.domain.entities.Immunization;
import cesim.immunization.domain.repositories.ImmunizationRepository;
@Service
public class CreateImmunizationUseCase {

    private final ImmunizationRepository repository;

    public CreateImmunizationUseCase(ImmunizationRepository repository) {
        this.repository = repository;
    }

    public Immunization execute(Immunization immunization) {
        // ✅ 1️⃣ Ejecutar las validaciones ANTES de guardar
        validate(immunization);

        // ✅ 2️⃣ Guardar si pasa todas las validaciones
        return repository.save(immunization);
    }

    private void validate(Immunization immunization) {
        // 1️⃣ patientId obligatorio
        if (immunization.getPatientId() == null || immunization.getPatientId() <= 0) {
            throw new IllegalArgumentException("El campo 'patientId' es obligatorio y debe ser mayor que 0.");
        }

        // 2️⃣ vaccineCode obligatorio
        if (immunization.getVaccineCode() == null || immunization.getVaccineCode().isBlank()) {
            throw new IllegalArgumentException("El campo 'vaccineCode' es obligatorio.");
        }

        // 3️⃣ status válido
        String status = immunization.getStatus();
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("El campo 'status' es obligatorio.");
        }

        if (!status.equalsIgnoreCase("completed") &&
            !status.equalsIgnoreCase("in-progress") &&
            !status.equalsIgnoreCase("entered-in-error") &&
            !status.equalsIgnoreCase("not-done")) {
            throw new IllegalArgumentException("El campo 'status' debe ser uno de: completed, in-progress, entered-in-error, not-done.");
        }

        // 4️⃣ La fecha de vacunación no puede ser futura
        if (immunization.getOccurrenceDateTime() != null &&
            immunization.getOccurrenceDateTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("El campo 'occurrenceDateTime' no puede ser una fecha futura.");
        }

        // 5️⃣ Número de dosis no negativo
        if (immunization.getDoseNumber() != null && immunization.getDoseNumber() < 0) {
            throw new IllegalArgumentException("El campo 'doseNumber' no puede ser negativo.");
        }
    }
}
