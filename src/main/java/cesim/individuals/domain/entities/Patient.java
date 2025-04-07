package cesim.individuals.domain.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record Patient(
        String resourceType,
        List<Identifier> identifier,
        boolean active,
        List<HumanName> name,
        List<ContactPoint> telecom,
        Patient.Gender gender,
        LocalDate birthDate,
        Boolean deceasedBoolean,
        LocalDateTime deceasedDateTime,
        List<Address> address,
        CodeableConcept maritalStatus,
        Boolean multipleBirthBoolean,
        Integer multipleBirthInteger,
        List<Attachment> photo,
        List<Contact> contact,
        List<Communication> communication,
        List<Reference> generalPractitioner,
        Reference managingOrganization,
        List<Link> link) {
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
