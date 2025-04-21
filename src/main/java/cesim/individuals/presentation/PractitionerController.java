package cesim.individuals.presentation;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@Tag(
    name = "Practitioners", 
    description = "The practitioners related service", 
    externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
        description = "FHIR Code System Documentation",
        url = "https://www.hl7.org/fhir/codesystem.html"
    )
)
@RequestMapping("/api/v1/practitioners")
@RequiredArgsConstructor
public class PractitionerController {
    
}
