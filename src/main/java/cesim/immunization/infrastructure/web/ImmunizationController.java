package cesim.immunization.infrastructure.web;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cesim.immunization.application.PdfExportService;
import cesim.immunization.domain.entities.Immunization;
import cesim.immunization.domain.repositories.ImmunizationRepository;
import cesim.immunization.domain.usecases.CreateImmunizationUseCase;

@RestController
@RequestMapping("/api/immunizations")
public class ImmunizationController {

    private final ImmunizationRepository repository;
    private final CreateImmunizationUseCase createImmunizationUseCase;
    private final PdfExportService pdfExportService;

    public ImmunizationController(
            ImmunizationRepository repository,
            CreateImmunizationUseCase createImmunizationUseCase,
            PdfExportService pdfExportService
    ) {
        this.repository = repository;
        this.createImmunizationUseCase = createImmunizationUseCase;
        this.pdfExportService = pdfExportService;
    }

    // 📋 Obtener todas las inmunizaciones
    @GetMapping
    public List<Immunization> listAll() {
        return repository.findAll();
    }

    // 🔍 Obtener una inmunización por ID
    @GetMapping("/{id}")
    public ResponseEntity<Immunization> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 💉 Crear una nueva inmunización
    @PostMapping
    public ResponseEntity<?> createImmunization(@RequestBody Immunization immunization) {
        try {
            Immunization saved = createImmunizationUseCase.execute(immunization);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno al crear la inmunización.");
        }
    }

    // 📄 Exportar historial de vacunación del paciente a PDF
    @GetMapping("/patients/{patientId}/export/pdf")
    public ResponseEntity<byte[]> exportPdf(@PathVariable Long patientId) {

        List<Immunization> immunizations = repository.findByPatientId(patientId);

        if (immunizations.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        byte[] pdf = pdfExportService.generateImmunizationPdf(patientId, immunizations);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.set(
                HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=historial_vacunacion_" + patientId + ".pdf"
        );

        return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
    }
}
