package com.literalura;

import com.literalura.core.Catalog;
import com.literalura.model.Book;
import com.literalura.repository.AuthorRepository;
import com.literalura.repository.BookRepository;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {
    private final Catalog catalog;
    private final BookRepository books;
    private final AuthorRepository authors;

    public LiteraluraApplication(Catalog catalog, BookRepository books, AuthorRepository authors) {
        this.catalog = catalog; this.books = books; this.authors = authors;
    }

    public static void main(String[] args) { SpringApplication.run(LiteraluraApplication.class, args); }

    @Override public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        int opt;
        do {
            System.out.println("\n=== LiterAlura (Spring Boot) ===");
            System.out.println("1) Buscar y guardar libro por título");
            System.out.println("2) Listar libros guardados");
            System.out.println("3) Listar autores guardados");
            System.out.println("4) Listar autores vivos en un año");
            System.out.println("5) Listar libros por idioma");
            System.out.println("6) Top 10 por descargas");
            System.out.println("7) Salir");
            System.out.print("Opción: ");
            opt = Integer.parseInt(sc.nextLine());
            switch (opt) {
                case 1 -> {
                    System.out.print("Título: ");
                    Book saved = catalog.fetchAndSaveOneByTitle(sc.nextLine().trim());
                    System.out.println(saved==null?"No se encontró":("Guardado: "+saved));
                }
                case 2 -> books.findAll().forEach(System.out::println);
                case 3 -> authors.findAll().forEach(System.out::println);
                case 4 -> {
                    System.out.print("Año: ");
                    int y = Integer.parseInt(sc.nextLine());
                    authors.aliveInYear(y).forEach(System.out::println);
                }
                case 5 -> {
                    System.out.print("Idioma (en, es, fr...): ");
                    books.findByLanguageIgnoreCaseOrderByDownloadCountDesc(sc.nextLine().trim())
                            .forEach(System.out::println);
                }
                case 6 -> books.findAll().stream()
                        .sorted((a,b)->Integer.compare(b.getDownloadCount(), a.getDownloadCount()))
                        .limit(10)
                        .forEach(System.out::println);
                case 7 -> System.out.println("Hasta luego!");
                default -> System.out.println("Opción inválida");
            }
        } while (opt != 7);
    }
}
