package com.literalura.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.literalura.api.dto.ApiResponse;
import com.literalura.api.dto.GutendexAuthor;
import com.literalura.api.dto.GutendexBook;
import com.literalura.model.Author;
import com.literalura.model.Book;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class BookService {
    private static final String BASE = "https://gutendex.com/books";
    private final HttpClient http = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Book> search(String query) {
        try {
            String url = BASE + "?search=" + URI.create("http://x/" + query).toASCIIString().substring(9);
            HttpRequest req = HttpRequest.newBuilder(URI.create(url)).GET().build();
            HttpResponse<String> res = http.send(req, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            if (res.statusCode() != 200) return List.of();

            ApiResponse<GutendexBook> apiRes = mapper.readValue(res.body(), new TypeReference<>() {});
            List<Book> list = new ArrayList<>();
            for (GutendexBook gb : apiRes.results()) {
                Book b = new Book();
                b.setId(gb.id());
                b.setTitle(gb.title());
                b.setDownloadCount(gb.downloadCount());
                b.setLanguage(gb.languages()!=null && !gb.languages().isEmpty() ? gb.languages().get(0) : null);
                Set<Author> authors = new HashSet<>();
                if (gb.authors()!=null) {
                    for (GutendexAuthor ga : gb.authors()) {
                        Author a = new Author();
                        a.setName(ga.name());
                        a.setBirthYear(ga.birthYear());
                        a.setDeathYear(ga.deathYear());
                        authors.add(a);
                    }
                }
                b.setAuthors(authors);
                list.add(b);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }
}
