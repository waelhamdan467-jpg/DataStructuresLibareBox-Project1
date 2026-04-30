
package application;

import java.time.Year;

import javafx.scene.control.Alert;

public class Book {

	private String id;
	private String title;
	private String author;
	private String category;
	private String year;
	private String isbn;

	public Book() {
		super();
	}

	public Book(String id, String title, String author, String category, String year, String isbn) {
		super();
		setId(id);
		setTitle(title);
		setAuthor(author);
		setCategory(category);
		setYear(year);
		setIsbn(isbn);
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		try {
			if (id == null || id.trim().isEmpty() || !id.matches("^[0-9]+$")) {
				displayAlert("Invalid ID", "Error to the id number");
			} else {
				this.id = id;
			}
		} catch (Exception e) {
			displayAlert("Invalid ID", "The ID Can not be empty");

		}
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		if (title == null || title.trim().isEmpty()) {
			displayAlert("Invalid Title", "The Title Can not be empty");
		} else {
			this.title = title;
		}
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		if (author == null || author.trim().isEmpty()) {
			displayAlert("Invalid Author", "The Author can not be empty");
		} else {
			this.author = author;
		}
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		if (category == null || category.trim().isEmpty()) {
			displayAlert("Invalid Category", "The Category can not be empty");
		} else {

			this.category = category;
		}
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		int nowyear = Year.now().getValue();

		if (year == null || !year.matches("[0-9]{4}") || Integer.parseInt(year) > nowyear
				|| Integer.parseInt(year) <= 0) {
			displayAlert("Invalid Year", "The year you entered is incorrect");
			return;
		} else {

			this.year = year;
		}
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		if (isbn == null || !isbn.matches("[0-9]{13}")) {
			displayAlert("Invalid ISBN", "The ISBN must consist of only 13 numbers");
		} else {
			this.isbn = isbn;
		}
	}

	@Override
	public String toString() {
		return id + ", " + title + ", " + author + ", " + category + ", " + year + ", " + isbn;
	}

	public void displayAlert(String title, String content) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null); // النص الموجود في العنوان الفرعي (Header)
		alert.setContentText(content);
		alert.showAndWait();
	}
}