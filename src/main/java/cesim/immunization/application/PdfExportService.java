package cesim.immunization.application;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import cesim.immunization.domain.entities.Immunization;
import cesim.vaccine.infrastructure.persistence.SpringVaccineJpa;
import cesim.vaccine.infrastructure.persistence.VaccineEntity;

@Service
public class PdfExportService {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final SpringVaccineJpa vaccineJpa;

    public PdfExportService(SpringVaccineJpa vaccineJpa) {
        this.vaccineJpa = vaccineJpa;
    }

    public byte[] generateImmunizationPdf(Long patientId, List<Immunization> immunizations) {
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();

            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, out);

            document.open();

            // Título
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD);
            Paragraph title = new Paragraph("Historial de Vacunación del Paciente " + patientId, titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            // Tabla
            PdfPTable table = new PdfPTable(5);
            table.setWidthPercentage(100);

            addHeader(table, "Vacuna");
            addHeader(table, "Fecha");
            addHeader(table, "Lote");
            addHeader(table, "Sitio");
            addHeader(table, "Ruta");

            for (Immunization i : immunizations) {

                // Buscar vacuna por código
                VaccineEntity vaccine = vaccineJpa.findByVaccineNameIgnoreCase(i.getVaccineCode())
                        .orElse(null);

                String vaccineName = (vaccine != null)
                        ? vaccine.getVaccineName()
                        : i.getVaccineCode();  // fallback

                // Añadir fila
                table.addCell(vaccineName);
                table.addCell(i.getOccurrenceDateTime() != null ?
                        i.getOccurrenceDateTime().format(DATE_FORMAT) : "N/A");
                table.addCell(i.getLotNumber() != null ? i.getLotNumber() : "N/A");
                table.addCell(i.getSite() != null ? i.getSite() : "N/A");
                table.addCell(i.getRoute() != null ? i.getRoute() : "N/A");
            }

            document.add(table);
            document.close();

            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Error generando PDF", e);
        }
    }

    private void addHeader(PdfPTable table, String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(5);
        table.addCell(cell);
    }
}
