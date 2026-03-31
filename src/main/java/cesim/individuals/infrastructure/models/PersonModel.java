package cesim.individuals.infrastructure.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.data.annotation.CreatedDate;

import cesim.individuals.domain.entities.Person;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "persons")
public class PersonModel {

    public enum Type {
        SYSTEM,
        VALUESET
    }

    public enum Status {
        DRAFT,
        ACTIVE,
        RETIRED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @CreatedDate
    private LocalDateTime timestamp;

    @Enumerated(EnumType.STRING)
    private PersonModel.Type type;

    @Column(columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private Person resource;

    @Enumerated(EnumType.STRING)
    private PersonModel.Status status;

    public Person getResource() {
        return resource;
    }

    public void setResource(Person resource){
        this.resource = resource;
    }

}
