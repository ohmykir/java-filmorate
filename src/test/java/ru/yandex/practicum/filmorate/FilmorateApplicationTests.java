package ru.yandex.practicum.filmorate;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.model.User;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class FilmorateApplicationTests {

	private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

	private Film film() {
		Film film = new Film();
		film.setName("Film");
		film.setReleaseDate(LocalDate.of(2000, 1, 1));
		film.setDuration(100);
		return film;
	}

	private User user() {
		User user = new User();
		user.setEmail("neo@example.com");
		user.setLogin("neo");
		return user;
	}

	private boolean isValid(Object model) {
		return validator.validate(model).isEmpty();
	}

	@Test
	void filmNameMustNotBeBlank() {
		Film film = film();
		film.setName(" ");
		assertFalse(isValid(film));
	}

	@Test
	void descriptionMaxLengthIs200() {
		Film film = film();
		film.setDescription("a".repeat(200));
		assertTrue(isValid(film));
		film.setDescription("a".repeat(201));
		assertFalse(isValid(film));
	}

	@Test
	void releaseDateNotBeforeFirstFilm() {
		Film film = film();
		film.setReleaseDate(LocalDate.of(1895, 12, 28));
		assertTrue(isValid(film));
		film.setReleaseDate(LocalDate.of(1895, 12, 27));
		assertFalse(isValid(film));
	}

	@Test
	void durationMustBePositive() {
		Film film = film();
		film.setDuration(1);
		assertTrue(isValid(film));
		film.setDuration(0);
		assertFalse(isValid(film));
	}

	@Test
	void emailMustBeCorrect() {
		User user = user();
		user.setEmail("");
		assertFalse(isValid(user));
		user.setEmail("neo.example.com");
		assertFalse(isValid(user));
	}

	@Test
	void loginMustNotBeEmptyOrContainSpaces() {
		User user = user();
		user.setLogin("");
		assertFalse(isValid(user));
		user.setLogin("ne o");
		assertFalse(isValid(user));
	}

	@Test
	void birthdayMustNotBeInFuture() {
		User user = user();
		user.setBirthday(LocalDate.now());
		assertTrue(isValid(user));
		user.setBirthday(LocalDate.now().plusDays(1));
		assertFalse(isValid(user));
	}

	@Test
	void emptyModelsAreInvalid() {
		assertFalse(isValid(new Film()));
		assertFalse(isValid(new User()));
	}

}
