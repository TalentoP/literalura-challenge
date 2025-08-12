package com.literalura.repository;

import com.literalura.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    @Query("SELECT a FROM Author a WHERE (a.birthYear IS NULL OR a.birthYear <= :y) AND (a.deathYear IS NULL OR a.deathYear >= :y) ORDER BY a.name")
    List<Author> aliveInYear(@Param("y") int year);

    Optional<Author> findFirstByNameIgnoreCaseAndBirthYearAndDeathYear(String name, Integer birthYear, Integer deathYear);
}
