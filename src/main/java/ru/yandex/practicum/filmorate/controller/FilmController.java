package ru.yandex.practicum.filmorate.controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.filmorate.exception.EntityNotFoundException;
import ru.yandex.practicum.filmorate.model.Film;

import java.util.*;

@RestController
@RequestMapping("/api/films")
public class FilmController {

    private Integer lastId = 1;
    private final Map<Integer, Film> films = new HashMap<>();

    private static final Logger log = LoggerFactory.getLogger(FilmController.class);

    @GetMapping
    public Collection<Film> getFilms() {
        return films.values();
    }

    @PostMapping
    public Film addFilm(@Valid @RequestBody Film film) {
        film.setId(lastId++);
        films.put(film.getId(), film);
        log.info("Film added: {}", film);

        return film;
    }

    @PutMapping("/{id}")
    public Film updateFilm(@Valid @RequestBody Film film, @PathVariable int id) {
        if (films.replace(id, film) == null) {
            throw new EntityNotFoundException("Film not found, id = " + id);
        }
        log.info("Film updated: {}", film);

        return film;
    }
}