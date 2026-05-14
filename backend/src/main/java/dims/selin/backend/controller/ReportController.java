package dims.selin.backend.controller;

import dims.selin.backend.dtos.CategoryDTO;
import dims.selin.backend.dtos.ClassificationDTO;
import dims.selin.backend.dtos.MovieDTO;
import dims.selin.backend.service.CategoryServiceImpl;
import dims.selin.backend.service.ClassificationServiceImpl;
import dims.selin.backend.service.MovieServiceImpl;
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
@RequestMapping("/report")
public class ReportController {

    private MovieServiceImpl movieService;
    private CategoryServiceImpl categoryService;
    private ClassificationServiceImpl classificationService;

    public ReportController(MovieServiceImpl movieService,
                            CategoryServiceImpl categoryService,
                            ClassificationServiceImpl classificationService) {
        this.movieService = movieService;
        this.categoryService = categoryService;
        this.classificationService = classificationService;
    }

    @GetMapping("/all")
    public ResponseEntity<byte[]> generatePdf() {
        try {
            List<MovieDTO> movies = movieService.getAlMovies();
            List<CategoryDTO> categories = categoryService.getAlCategories();
            List<ClassificationDTO> classifications = classificationService.getAlClassifications();

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, outputStream);

            document.open();

            document.add(new Paragraph("Movie Report"));
            document.add(new Paragraph(" "));

            PdfPTable movieTable = new PdfPTable(4);
            movieTable.addCell("ID");
            movieTable.addCell("Title");
            movieTable.addCell("Director");
            movieTable.addCell("Year");

            for (MovieDTO movie : movies) {
                movieTable.addCell(String.valueOf(movie.getId()));
                movieTable.addCell(movie.getTitle());
                movieTable.addCell(movie.getDirector());
                movieTable.addCell(String.valueOf(movie.getYear()));
            }

            document.add(movieTable);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Category Report"));
            document.add(new Paragraph(" "));

            PdfPTable categoryTable = new PdfPTable(2);
            categoryTable.addCell("ID");
            categoryTable.addCell("Category");

            for (CategoryDTO category : categories) {
                categoryTable.addCell(String.valueOf(category.getId()));
                categoryTable.addCell(category.getName());
            }

            document.add(categoryTable);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Classification Report"));
            document.add(new Paragraph(" "));

            PdfPTable classificationTable = new PdfPTable(4);
            classificationTable.addCell("ID");
            classificationTable.addCell("Movie");
            classificationTable.addCell("Category");
            classificationTable.addCell("Date");

            for (ClassificationDTO classification : classifications) {
                classificationTable.addCell(String.valueOf(classification.getId()));
                classificationTable.addCell(classification.getMovieDTO().getTitle());
                classificationTable.addCell(classification.getCategoryDTO().getName());
                classificationTable.addCell(classification.getClassificationDate()
                        .toLocalDate()
                        .format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")));
            }

            document.add(classificationTable);

            document.close();

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=movie-management-report.pdf")
                    .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}