package dims.selin.backend.controller;

import dims.selin.backend.dtos.CategoryDTO;
import dims.selin.backend.model.Category;
import dims.selin.backend.model.Movie;
import dims.selin.backend.service.CategoryServiceImpl;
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
@RequestMapping("/category")
public class CategoryController {

    private CategoryServiceImpl categoryService;

    public CategoryController(CategoryServiceImpl categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<CategoryDTO>> getAllCategories() {

        return new ResponseEntity<>(
                categoryService.getAlCategories(),
                HttpStatus.OK
        );
    }

    @GetMapping(value = "/get/{id}", produces = "application/json")
    public ResponseEntity<CategoryDTO> getCategory(@PathVariable Long id) {

        if (id == null || id == 0)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        return new ResponseEntity<>(
                categoryService.getCategoryById(id),
                HttpStatus.OK
        );
    }

    @PostMapping(
            value = "/add",
            consumes = "application/json",
            produces = "application/json"
    )
    public ResponseEntity<CategoryDTO> addCategory(
            @RequestBody Category category
    ) {

        return new ResponseEntity<>(
                categoryService.createCategory(category),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CategoryDTO> updateCategory(
            @PathVariable Long id,
            @RequestBody Category category
    ) {

        if (id == null || id == 0 || category == null)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        return new ResponseEntity<>(
                categoryService.updateCategory(id, category),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Movie> deleteCategory(@PathVariable Long id) {

        if (id == null || id == 0)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        categoryService.deleteCategory(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }
    @GetMapping("/pdf")
    public ResponseEntity<byte[]> generatePdf() {
        try {
            List<CategoryDTO> categories = categoryService.getAlCategories();

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, outputStream);

            document.open();
            document.add(new Paragraph("Category Report"));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(2);
            table.addCell("ID");
            table.addCell("Category");


            for (CategoryDTO category : categories) {
                table.addCell(String.valueOf(category.getId()));
                table.addCell(category.getName());
            }

            document.add(table);
            document.close();

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=category-report.pdf")
                    .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}