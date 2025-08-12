package com.literalura.core;

import com.literalura.api.BookService;
import com.literalura.model.Author;
import com.literalura.model.Book;
import com.literalura.repository.AuthorRepository;
import com.literalura.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

@Service
public class Catalog {
    private final BookService api;
    private final BookRepository books;
    private final AuthorRepository authors;

    public Catalog(BookService api, BookRepository books, AuthorRepository authors) {
        this.api = api; this.books = books; this.authors = authors;
    }

    @Transactional
    public Book fetchAndSaveOneByTitle(String title) {
        var results = api.search(title);
        if (results.isEmpty()) return null;
        Book chosen = results.get(0);

        var attached = new HashSet<Author>();
        for (Author a : chosen.getAuthors()) {
            var found = authors.findFirstByNameIgnoreCaseAndBirthYearAndDeathYear(
                    a.getName(), a.getBirthYear(), a.getDeathYear()).orElse(null);
            attached.add(found != null ? found : authors.save(a));
        }
        chosen.setAuthors(attached);
        return books.save(chosen);
    }
}
