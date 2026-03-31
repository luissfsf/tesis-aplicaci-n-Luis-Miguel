package cesim.auth.infrastructure.config;

import java.util.ArrayList;

import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Paths;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "CESIM API - Auth",
        version = "1.0",
        description = "Endpoints protegidos con autenticación JWT."
    ),
    security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
    name = "bearerAuth",
    type = SecuritySchemeType.HTTP,
    scheme = "bearer",
    bearerFormat = "JWT"
)
public class OpenApiSecurityConfig {

    @Bean
    public OpenApiCustomizer securityExclusionsCustomizer() {
        return openApi -> {
            Paths paths = openApi.getPaths();
            if (paths != null) {
                paths.forEach((path, pathItem) -> {
                    for (PathItem.HttpMethod method : pathItem.readOperationsMap().keySet()) {
                        Operation operation = pathItem.readOperationsMap().get(method);
                        if (operation != null) {
                            
                            if (path.startsWith("/api/auth/login")) {
                                operation.setSecurity(new ArrayList<>());
                            }
                            else {
                                operation.addSecurityItem(
                                    new io.swagger.v3.oas.models.security.SecurityRequirement().addList("bearerAuth")
                                );
                            }
                        }
                    }
                });
            }
        };
    }
}
