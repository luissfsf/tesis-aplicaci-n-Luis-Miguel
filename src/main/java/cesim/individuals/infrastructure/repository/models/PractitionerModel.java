package cesim.individuals.infrastructure.repository.models;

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

import cesim.individuals.domain.entities.Practitioner;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "practitioners")
public class PractitionerModel {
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
    
    private PractitionerModel.Type type;

    @Column(columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private Practitioner resource;

    private PractitionerModel.Status status;

    public Practitioner getResource() {
        return resource;
    }
    public void setResource(Practitioner resource){
        this.resource = resource;
  }
}
