package dims.selin.backend.controller;

import dims.selin.backend.dtos.MovieDTO;
import dims.selin.backend.model.Movie;
import dims.selin.backend.service.MovieService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import java.io.ByteArrayOutputStream;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/movie")
public class MovieController {
    private final static Logger logger = LoggerFactory.getLogger(MovieController.class);
    private final MovieService movieService;

    public MovieController(MovieService movieService) {this.movieService = movieService;}

    @GetMapping("/all")
    public ResponseEntity<List<MovieDTO>> getAllMovies() {
        return new ResponseEntity<>(movieService.getAlMovies(), HttpStatus.OK);
    }
    @GetMapping(value = "/get/{id}", produces = "application/json")
    public ResponseEntity<MovieDTO> getMovie(@PathVariable Long id) {
        if (id == null || id == 0) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        logger.info("Get movie by id {}", id);
        return new ResponseEntity<>(movieService.getMovieById(id), HttpStatus.OK);
    }
    @PostMapping(value = "/add", consumes = "application/json", produces = "application/json")
    public ResponseEntity<MovieDTO> addMovie(@RequestBody Movie movie) {
        return new ResponseEntity<>(movieService.createMovie(movie), HttpStatus.CREATED);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<MovieDTO> updateMovie(@PathVariable Long id, @RequestBody Movie movie) {
        if (id == null || id == 0 || movie == null) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(movieService.updateMovie(id, movie), HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Movie> deleteMovie(@PathVariable Long id) {
        if (id == null || id == 0) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        movieService.deleteMovie(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PostMapping("/upload")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file) {

        try {

            String fileName = file.getOriginalFilename();

            Path path = Paths.get("uploads");

            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }

            Files.copy(file.getInputStream(),
                    path.resolve(fileName),
                    StandardCopyOption.REPLACE_EXISTING);

            return ResponseEntity.ok(fileName);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Upload failed");
        }
    }
    @GetMapping("/image/{fileName}")
    public ResponseEntity<Resource> getImage(@PathVariable String fileName) {

        try {

            Path path = Paths.get("uploads").resolve(fileName);

            Resource resource = new UrlResource(path.toUri());

            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(resource);

        } catch (Exception e) {

            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/pdf")
    public ResponseEntity<byte[]> generatePdf() {
        try {
            List<MovieDTO> movies = movieService.getAlMovies();

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, outputStream);

            document.open();
            document.add(new Paragraph("Movie Report"));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(4);
            table.addCell("ID");
            table.addCell("Title");
            table.addCell("Director");
            table.addCell("Year");

            for (MovieDTO movie : movies) {
                table.addCell(String.valueOf(movie.getId()));
                table.addCell(movie.getTitle());
                table.addCell(movie.getDirector());
                table.addCell(String.valueOf(movie.getYear()));
            }

            document.add(table);
            document.close();

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=movie-report.pdf")
                    .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}