# literalura-challenge — Catálogo de Libros (CLI)

Aplicación de consola (Command Line Interface) que consulta la API pública Gutendex para buscar libros, los persiste en PostgreSQL y ofrece un menú con varias opciones (libros, autores, filtros por idioma y autores vivos en un año). **Gutendex**.

Este repo incluye dos implementaciones:
- **boot-maven-postgres/** (Spring Boot 3.x + Maven + PostgreSQL)

## Requisitos
- Java 17/21
- Maven 3.9+
- PostgreSQL 16+


## Funcionalidades
- Buscar libros por título y guardar uno. 
- Listar libros y autores guardados. 
- Consultar autores vivos en un año específico. 
- Filtrar libros por idioma (en, es, fr, pt, it, de...). 
- Ver Top 10 por descargas (sobre los libros guardados).


## Uso
```bash
=== LiterAlura (Spring Boot) ===
1) Buscar y guardar libro por título
2) Listar libros guardados
3) Listar autores guardados
4) Listar autores vivos en un año
5) Listar libros por idioma
6) Top 10 por descargas
7) Salir
```

1: Ingresa el título o parte del título (ej.: don quijote).
```bash
Opción: 1
Título: don quijote
Guardado: [996] Don Quijote de la Mancha | es | ↓12045
```

2: Muestra todos los libros ya guardados en la base de datos.
```bash
Opción: 2
[996] Don Quijote de la Mancha | es | ↓12045
[1342] Pride and Prejudice | en | ↓65012
```

3: Muestra todos los autores persistidos. Cuando hay años disponibles, se muestran junto al nombre.
```bash
Opción: 3
Miguel de Cervantes (1547-1616)
Jane Austen (1775-1817)
Autor Desconocido ()
```

4: Pide un año (YYYY) y lista los autores que estaban vivos en ese año.
```bash
Opción: 4
Año: 1605
Miguel de Cervantes (1547-1616)
```

5: Pide un código ISO 639-1 (ej.: es, en, fr) y muestra los libros guardados cuyo primer idioma coincide, ordenados por descargas (desc)
```bash
Opción: 5
Idioma (en, es, fr...): es
[996] Don Quijote de la Mancha | es | ↓12045
```

6: Toma los libros ya guardados y muestra los 10 con mayor downloadCount (desc).
```bash
Opción: 6
[1342] Pride and Prejudice | en | ↓65012
[996] Don Quijote de la Mancha | es | ↓12045
```

Opción 7) Salir

Cierra la aplicación de forma segura.



## Arranque rápido (Spring Boot + PostgreSQL)
```bash
cd boot-maven-postgres
# (opcional) Levantar Postgres en Docker
# docker run -d --name pg-literalura -e POSTGRES_PASSWORD=postgres -e POSTGRES_USER=postgres -e POSTGRES_DB=literalura -p 5432:5432 postgres:16
./mvnw spring-boot:run