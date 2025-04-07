package cesim.individuals.domain.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record Practitioner(
    String resourceType,
    List<Identifier> identifier,
    boolean active,
    List<HumanName> name,
    List<ContactPoint> telecom,
    Practitioner.Gender gender,
    LocalDate birthDate,
    Boolean deceasedBoolean,
    LocalDateTime deceasedDateTime,
    List<Address> address,
    List<Attachment> photo,
    List<Qualification> qualification,
    List<Communication> communication
) {
    public record Qualification(
        List<Identifier> identifier,
        CodeableConcept code,
        Period period,
        Reference issuer
    ) {}

    public enum Gender {
        MALE("male"),
        FEMALE("female"),
        OTHER("other"),
        UNKNOWN("unknown");

        private final String value;

        Gender(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }
}