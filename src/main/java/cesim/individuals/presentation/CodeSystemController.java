package cesim.individuals.presentation;

import org.springframework.web.bind.annotation.RestController;

import cesim.individuals.domain.entities.CodeSystem;
import cesim.individuals.domain.usecases.SearchCodeSystemUsecase;
import cesim.individuals.domain.utils.Page;
import cesim.individuals.domain.utils.Pageable;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@Tag(
    name = "Code System", 
    description = "The code system related service", 
    externalDocs = @io.swagger.v3.oas.annotations.ExternalDocumentation(
        description = "FHIR Code System Documentation",
        url = "https://www.hl7.org/fhir/codesystem.html"
    )
)
@RequestMapping("/api/v1/codesystems")
@RequiredArgsConstructor
public class CodeSystemController {
    private final SearchCodeSystemUsecase searchCodeSystemUsecase;

    @GetMapping("/search")
    public CompletableFuture<Page<CodeSystem>> getMethodName(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "asc") String sortDirection,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "") String search) {
        return searchCodeSystemUsecase
                .execute(new SearchCodeSystemUsecase.Input(new Pageable(page, size, sortBy, sortDirection), search))
                .thenApply(SearchCodeSystemUsecase.Output::page);
    }
}
