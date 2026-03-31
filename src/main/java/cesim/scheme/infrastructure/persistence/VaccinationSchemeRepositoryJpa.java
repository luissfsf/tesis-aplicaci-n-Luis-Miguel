package cesim.scheme.infrastructure.persistence;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import cesim.scheme.domain.entities.VaccinationScheme;
import cesim.scheme.domain.repositories.VaccinationSchemeRepository;
import cesim.vaccine.infrastructure.persistence.SpringVaccineJpa;
import cesim.vaccine.infrastructure.persistence.VaccineEntity;
import lombok.NonNull;

@Repository
public class VaccinationSchemeRepositoryJpa implements VaccinationSchemeRepository {

    private final SpringVaccinationSchemeJpa jpa;
    private final SpringVaccineJpa vaccineJpa;

    public VaccinationSchemeRepositoryJpa(
            @Lazy SpringVaccinationSchemeJpa jpa,
            @Lazy SpringVaccineJpa vaccineJpa) {
        this.jpa = jpa;
        this.vaccineJpa = vaccineJpa;
    }

    @Override
    @Transactional
    public VaccinationScheme save(VaccinationScheme scheme) {

        // ============================
        // VALIDACIÓN DE VACUNAS EXISTENTES Y ACTIVAS
        // ============================

        scheme.getDoses().forEach(d -> {
            VaccineEntity vaccine = vaccineJpa.findByVaccineNameIgnoreCase(d.getVaccineName())
                .orElseThrow(() -> new IllegalArgumentException(
                    "No existe vacuna con el nombre: " + d.getVaccineName()
                ));

            if (!vaccine.isActive()) {
                throw new IllegalArgumentException(
                "La vacuna " + d.getVaccineName() + " existe pero no está activa"
            );
            }
        });

        // ============================
        // MAPEOS Y GUARDADO
        // ============================

        VaccinationSchemeEntity entity = new VaccinationSchemeEntity();
        entity.setId(scheme.getId());
        entity.setName(scheme.getName());
        entity.setDescription(scheme.getDescription());
        entity.setActive(scheme.isActive());
        entity.setAgeRange(scheme.getAgeRange());

        entity.setDoses(
            scheme.getDoses().stream().map(d -> {
                DoseEntity doseEntity = new DoseEntity();
                doseEntity.setId(d.getId());
                doseEntity.setOrderNumber(d.getOrderNumber());
                doseEntity.setMinAgeMonths(d.getMinAgeMonths());
                doseEntity.setIntervalDays(d.getIntervalDays());
                doseEntity.setRoute(d.getRoute());
                doseEntity.setAnatomicalSite(d.getAnatomicalSite());
                doseEntity.setScheme(entity);

                VaccineEntity vaccine = vaccineJpa.findByVaccineNameIgnoreCase(d.getVaccineName())
                    .orElseThrow(() -> new IllegalArgumentException(
                        "No existe vacuna con el nombre: " + d.getVaccineName()
                    ));
                    if (!vaccine.isActive()) {
                        throw new IllegalArgumentException(
                            "La vacuna " + d.getVaccineName() + " existe pero no está activa"
                        );
                    }

doseEntity.setVaccine(vaccine);

                return doseEntity;
            }).collect(Collectors.toList())
        );

        VaccinationSchemeEntity saved = jpa.save(entity);

        return new VaccinationScheme(
            saved.getId(),
            saved.getName(),
            saved.getDescription(),
            saved.isActive(),
            saved.getAgeRange(),
            saved.getDoses().stream().map(d ->
                new VaccinationScheme.Dose(
                    d.getId(),
                    d.getOrderNumber(),
                    d.getVaccine() != null ? d.getVaccine().getVaccineName() : null,
                    d.getMinAgeMonths(),
                    d.getIntervalDays(),
                    d.getRoute(),
                    d.getAnatomicalSite()
                )
            ).collect(Collectors.toList())
        );
    }

    @Override
    public Optional<VaccinationScheme> findById(@NonNull Long id) {
        return jpa.findById(id).map(e ->
            new VaccinationScheme(
                e.getId(),
                e.getName(),
                e.getDescription(),
                e.isActive(),
                e.getAgeRange(),
                e.getDoses().stream().map(d ->
                    new VaccinationScheme.Dose(
                        d.getId(),
                        d.getOrderNumber(),
                        d.getVaccine() != null ? d.getVaccine().getVaccineName() : null,
                        d.getMinAgeMonths(),
                        d.getIntervalDays(),
                        d.getRoute(),
                        d.getAnatomicalSite()
                    )
                ).collect(Collectors.toList())
            )
        );
    }

    @Override
    public List<VaccinationScheme> findAll() {
        return jpa.findAll().stream().map(e ->
            new VaccinationScheme(
                e.getId(),
                e.getName(),
                e.getDescription(),
                e.isActive(),
                e.getAgeRange(),
                e.getDoses().stream().map(d ->
                    new VaccinationScheme.Dose(
                        d.getId(),
                        d.getOrderNumber(),
                        d.getVaccine() != null ? d.getVaccine().getVaccineName() : null,
                        d.getMinAgeMonths(),
                        d.getIntervalDays(),
                        d.getRoute(),
                        d.getAnatomicalSite()
                    )
                ).collect(Collectors.toList())
            )
        ).collect(Collectors.toList());
    }
}
