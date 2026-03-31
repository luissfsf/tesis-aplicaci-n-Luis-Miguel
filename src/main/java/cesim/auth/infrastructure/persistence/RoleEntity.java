package cesim.auth.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
public class RoleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    // 🧩 Constructor con solo el nombre (útil para crear roles nuevos)
    public RoleEntity(String name) {
        this.name = name;
    }

    // 🧩 Constructor completo (útil si necesitas inicializar con ID y nombre)
    public RoleEntity(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
