package cesim.individuals.domain.usecases;

import java.util.concurrent.CompletableFuture;

import cesim.individuals.domain.entities.CodeSystem;
import cesim.individuals.domain.usecases.dependencies.SearchCodeSystemService;
import cesim.individuals.domain.utils.Page;
import cesim.individuals.domain.utils.Pageable;

public class SearchCodeSystemUsecase implements Usecase<SearchCodeSystemUsecase.Input, SearchCodeSystemUsecase.Output> {
    final SearchCodeSystemService codeSystemService;

    public SearchCodeSystemUsecase(SearchCodeSystemService codeSystemService) {
        this.codeSystemService = codeSystemService;
    }
    
    @Override
    public CompletableFuture<SearchCodeSystemUsecase.Output> execute(SearchCodeSystemUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Page<CodeSystem> page = codeSystemService.search(request.pageable(), request.query());
            return new Output(page);
        });
    }

    public static record Input(
            Pageable pageable,
            String query) {
    }

    public static record Output( 
            Page<CodeSystem> page) {
    }
}
