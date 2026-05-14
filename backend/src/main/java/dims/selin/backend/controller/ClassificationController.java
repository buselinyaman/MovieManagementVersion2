package dims.selin.backend.controller;

import dims.selin.backend.dtos.ClassificationDTO;
import dims.selin.backend.model.Classification;
import dims.selin.backend.service.CategoryService;
import dims.selin.backend.service.ClassificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import java.io.ByteArrayOutputStream;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/classification")
public class ClassificationController {
    private static final Logger LOGGER = LoggerFactory.getLogger(ClassificationController.class);

    private final ClassificationService classificationService;
    private final CategoryService categoryService;

    public ClassificationController(ClassificationService classificationService, CategoryService categoryService) {
        this.classificationService = classificationService;
        this.categoryService = categoryService;
    }

    @GetMapping(value = "/all", produces = "application/json")
    public ResponseEntity<List<ClassificationDTO>> getClassifications() {
        return new ResponseEntity<>(classificationService.getAlClassifications(), HttpStatus.OK);
    }

    @GetMapping(value = "/get/{id}", produces = "application/json")
    public ResponseEntity<ClassificationDTO> getClassification(@PathVariable Long id) {
        if (id == null || id == 0) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        return new ResponseEntity<>(classificationService.getClassificationById(id), HttpStatus.OK);
    }

    @PostMapping(value = "/add", consumes = "application/json", produces = "application/json")
    public ResponseEntity<ClassificationDTO> addClassification(@RequestBody Classification classification) {
        LOGGER.info("Adding classification {}", classification);

        return new ResponseEntity<>(classificationService.createClassification(classification), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ClassificationDTO> updateClassification(@PathVariable Long id, @RequestBody Classification classification) {
        if (id == null || id == 0 || classification == null)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        return new ResponseEntity<>(classificationService.updateClassification(id, classification), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Classification> deleteClassification(@PathVariable Long id) {
        if (id == null || id == 0)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        classificationService.deleteClassification(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }
    @GetMapping("/pdf")
    public ResponseEntity<byte[]> generatePdf() {
        try {
            List<ClassificationDTO> classifications = classificationService.getAlClassifications();

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, outputStream);

            document.open();
            document.add(new Paragraph("Classification Report"));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(4);
            table.addCell("ID");
            table.addCell("Movie");
            table.addCell("Category");
            table.addCell("Date");

            for (ClassificationDTO classification : classifications) {
                table.addCell(String.valueOf(classification.getId()));
                table.addCell(classification.getMovieDTO().getTitle());
                table.addCell(classification.getCategoryDTO().getName());
                table.addCell(classification.getClassificationDate()
                        .toLocalDate()
                        .format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")));
            }

            document.add(table);
            document.close();

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=classification-report.pdf")
                    .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}