package cesim.immunization.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import cesim.immunization.domain.entities.Immunization;
import cesim.immunization.domain.repositories.ImmunizationRepository;
import lombok.NonNull;

@Repository
public class ImmunizationRepositoryJpa implements ImmunizationRepository {

    private final SpringImmunizationJpa jpa;

    public ImmunizationRepositoryJpa(SpringImmunizationJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public Immunization save(Immunization immunization) {
        ImmunizationEntity entity = new ImmunizationEntity();
        entity.setId(immunization.getId());
        entity.setPatientId(immunization.getPatientId());
        entity.setVaccineCode(immunization.getVaccineCode());
        entity.setStatus(immunization.getStatus());
        entity.setOccurrenceDateTime(immunization.getOccurrenceDateTime());
        entity.setPerformer(immunization.getPerformer());
        entity.setLotNumber(immunization.getLotNumber());
        entity.setRoute(immunization.getRoute());
        entity.setSite(immunization.getSite());
        entity.setDoseNumber(immunization.getDoseNumber());
        entity.setNote(immunization.getNote());
        entity.setRecordedDate(immunization.getRecordedDate());

        ImmunizationEntity saved = jpa.save(entity);

        immunization.setId(saved.getId());
        return immunization;
    }

    @Override
    public Optional<Immunization> findById(@NonNull Long id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public List<Immunization> findAll() {
        return jpa.findAll(Sort.by(Sort.Direction.ASC, "id")).stream()
            .map(this::toDomain)
            .toList();
    }

    private Immunization toDomain(ImmunizationEntity e) {
        return new Immunization(
            e.getId(),
            e.getPatientId(),
            e.getVaccineCode(),
            e.getStatus(),
            e.getOccurrenceDateTime(),
            e.getPerformer(),
            e.getLotNumber(),
            e.getRoute(),
            e.getSite(),
            e.getDoseNumber(),
            e.getNote(),
            e.getRecordedDate()
        );
    }

    @Override
    public List<Immunization> findByPatientId(Long patientId) {
        return jpa.findByPatientId(patientId).stream()
            .map(this::toDomain)
            .toList();
    }

}
