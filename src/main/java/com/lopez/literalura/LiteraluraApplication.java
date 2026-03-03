package com.lopez.literalura;

import com.lopez.literalura.model.Libro;
import com.lopez.literalura.repository.LibroRepository;
import com.lopez.literalura.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Scanner;
import java.util.List;
import java.util.stream.Collectors;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {
    @Autowired
    private LibroRepository repository;
    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumo = new ConsumoAPI();
    private ConvertirDatos conversor = new ConvertirDatos();

    public static void main(String[] args) { SpringApplication.run(LiteraluraApplication.class, args); }

    @Override
    public void run(String... args) {
        var menu = """
                *******************************************
                1 - Buscar libro por título
                2 - Listar libros registrados
                3 - Listar autores registrados
                4 - Listar autores vivos en un determinado año
                5 - Listar libros por idioma
                0 - Salir
                *******************************************
                """;

        while (true) {
            System.out.println(menu);
            var op = teclado.nextLine();
            if (op.equals("0")) break;

            switch (op) {
                case "1": buscarLibroWeb(); break;
                case "2": mostrarLibros(); break;
                case "3": mostrarAutores(); break;
                case "4": mostrarAutoresVivos(); break;
                case "5": mostrarPorIdioma(); break;
                default: System.out.println("Opción no válida");
            }
        }
    }

    private void buscarLibroWeb() {
        System.out.println("Escribe el nombre del libro que deseas buscar:");
        var nombre = teclado.nextLine();
        var json = consumo.obtenerDatos("https://gutendex.com/books/?search=" + nombre.replace(" ", "+"));
        var res = conversor.obtenerLista(json);

        if (res != null && res.size() > 0) {
            var d = res.get(0);
            Libro l = new Libro(
                    d.get("title").asText(),
                    d.get("authors").get(0).get("name").asText(),
                    d.get("languages").get(0).asText(),
                    d.get("download_count").asDouble()
            );
            // IMPORTANTE: Aquí podrías agregar un método en el Repo para que no guarde duplicados
            repository.save(l);
            System.out.println("----- LIBRO ENCONTRADO -----");
            System.out.println(l);
        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    private void mostrarLibros() {
        List<Libro> libros = repository.findAll();
        libros.forEach(System.out::println);
    }

    private void mostrarAutores() {
        // Obtenemos todos los libros y sacamos los autores únicos
        repository.findAll().stream()
                .map(Libro::getAutor)
                .distinct()
                .forEach(System.out::println);
    }

    private void mostrarAutoresVivos() {
        System.out.println("Este es un plus para el challenge. Por ahora, ¡mira tus libros registrados!");
        mostrarAutores();
    }

    private void mostrarPorIdioma() {
        System.out.println("Ingrese el idioma (es, en, fr, pt):");
        var idioma = teclado.nextLine();
        List<Libro> filtrados = repository.findAll().stream()
                .filter(l -> l.getIdioma().equalsIgnoreCase(idioma))
                .collect(Collectors.toList());

        if (filtrados.isEmpty()) {
            System.out.println("No hay libros en ese idioma registrados.");
        } else {
            filtrados.forEach(System.out::println);
        }
    }
}