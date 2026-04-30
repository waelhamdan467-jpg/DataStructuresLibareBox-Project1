package application;

import java.time.Year;
import java.util.ArrayList;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class StatisticsBook extends Application {
	private Label lnumberbook, lsearchyear, lsearchauthor;
	private ComboBox<String> numberbook, searchyear, searchauthor, combocatgory;
	private TextField tauthor, tyear, tactiv;
	private TextArea catgorytext, authortext, yeartext, largnumberbook, smallnumberbook, authorlargbook, authorsmalbook,
			checkactive;

	@Override
	public void start(Stage primaryStage) {
		BorderPane root = new BorderPane();

		// Search Number of Book
		lnumberbook = new Label("Number of Book:");
		lnumberbook.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		numberbook = new ComboBox<String>();
		numberbook.getItems().addAll("by Category", "by Author", "Published in a given year");
		numberbook.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		numberbook.setMinWidth(60);
		numberbook.setMinHeight(25);

		VBox choose1 = new VBox(20);
		// Action to combo box selected
		numberbook.setOnAction(e -> {
			String chooes = numberbook.getValue();
			choose1.setPadding(new Insets(93, 550, 0, 0));

			if (chooes != null) {
				switch (chooes) {

				case "by Category": {

					// to clear last nodes
					choose1.getChildren().clear();

					Label lcatgory = new Label("Enter the Category you want to search for ");
					lcatgory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

					combocatgory = new ComboBox<String>();
					combocatgory.getItems().addAll("Technologe", "Literature", "History & Geography", "Social Sciences",
							"Business", "Religion", "Medicine", "Languages", "Environmental", "Other");
					combocatgory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
					combocatgory.setMinWidth(200);
					combocatgory.setMinHeight(30);
					Button buttoncatgory = new Button("Check");
					buttoncatgory.setStyle(
							"-fx-text-fill: black; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-color: white;");
					buttoncatgory.setPrefWidth(65);
					buttoncatgory.setPrefHeight(10);

					catgorytext = new TextArea();
					catgorytext.setEditable(false);
					catgorytext.setPrefSize(200, 200);
					// Action to display number of category book
					buttoncatgory.setOnAction(e1 -> {
						NumberCatgory(catgorytext);
					});
					HBox hcatgoryy = new HBox(20);
					hcatgoryy.getChildren().addAll(combocatgory, buttoncatgory);

					choose1.getChildren().addAll(lcatgory, hcatgoryy, catgorytext);

					break;
				}
				case "by Author": {

					// to clear last nodes
					choose1.getChildren().clear();

					Label lauthor = new Label("Enter the Athor you want to search for ");
					lauthor.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
					tauthor = new TextField();
					tauthor.setMinWidth(200);
					tauthor.setMinHeight(30);
					Button buttontauthor = new Button("Check");
					buttontauthor.setStyle(
							"-fx-text-fill: black; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-color: white;");
					buttontauthor.setPrefWidth(65);
					buttontauthor.setPrefHeight(10);

					authortext = new TextArea();
					authortext.setEditable(false);
					authortext.setPrefSize(200, 200);
					// Action to display number of Author book
					buttontauthor.setOnAction(e1 -> {
						NumberAuthor(authortext);
					});
					HBox hauthorr = new HBox(20);
					hauthorr.getChildren().addAll(tauthor, buttontauthor);

					choose1.getChildren().addAll(lauthor, hauthorr, authortext);

					break;
				}
				case "Published in a given year": {
					// to clear last nodes
					choose1.getChildren().clear();

					Label lyear = new Label("Enter the year number ");
					lyear.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
					tyear = new TextField();
					tyear.setMinWidth(200);
					tyear.setMinHeight(30);
					Button buttonyear = new Button("Check");
					buttonyear.setStyle(
							"-fx-text-fill: black; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-color: white;");
					buttonyear.setPrefWidth(65);
					buttonyear.setPrefHeight(10);

					yeartext = new TextArea();
					yeartext.setEditable(false);
					yeartext.setPrefSize(200, 200);
					// Action of number of book by year
					buttonyear.setOnAction(e1 -> {
						Numberbookofyear(yeartext);
					});
					HBox hyear = new HBox(20);
					hyear.getChildren().addAll(tyear, buttonyear);

					choose1.getChildren().addAll(lyear, hyear, yeartext);

					break;
				}
				default:
					throw new IllegalArgumentException("Unexpected value: ");
				}
			} else {
				throw new IllegalArgumentException("Unexpected value: ");
			}
		});
		HBox hnumberbook = new HBox(20);
		hnumberbook.getChildren().addAll(lnumberbook, numberbook);

		// Search by Years
		lsearchyear = new Label("Search Year has a:");
		lsearchyear.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		searchyear = new ComboBox<String>();
		searchyear.getItems().addAll("Largest number of books", "Small number of books");
		searchyear.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		searchyear.setMinWidth(60);
		searchyear.setMinHeight(25);

		// Action to combo box selected
		searchyear.setOnAction(e -> {
			String chooes = searchyear.getValue();
			choose1.setPadding(new Insets(93, 200, 200, 150));

			if (chooes != null) {
				switch (chooes) {
				case "Largest number of books": {
					choose1.getChildren().clear();

					largnumberbook = new TextArea();
					largnumberbook.setEditable(false);
					largnumberbook.setPrefSize(200, 400);
					choose1.getChildren().addAll(largnumberbook);
					Largenumberbook(largnumberbook);

					break;
				}
				case "Small number of books": {
					choose1.getChildren().clear();

					smallnumberbook = new TextArea();
					smallnumberbook.setEditable(false);
					smallnumberbook.setPrefSize(200, 400);
					choose1.getChildren().addAll(smallnumberbook);
					Smallnumberbook(smallnumberbook);

					break;
				}
				default:
					throw new IllegalArgumentException("Unexpected value: ");
				}
			} else {
				throw new IllegalArgumentException("Unexpected value: ");
			}
		});

		HBox hsearchyear = new HBox(20);
		hsearchyear.getChildren().addAll(lsearchyear, searchyear);

		// Search by Author
		lsearchauthor = new Label("Search Author by:");
		lsearchauthor.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		searchauthor = new ComboBox<String>();
		searchauthor.getItems().addAll("Largest number of books", "Small number of books");
		searchauthor.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;");
		searchauthor.setMinWidth(60);
		searchauthor.setMinHeight(25);

		// Action to combo box selected
		searchauthor.setOnAction(e -> {
			String chooes = searchauthor.getValue();
			choose1.setPadding(new Insets(93, 200, 200, 150));

			if (chooes != null) {
				switch (chooes) {
				case "Largest number of books": {
					choose1.getChildren().clear();

					authorlargbook = new TextArea();
					authorlargbook.setEditable(false);
					authorlargbook.setPrefSize(200, 400);
					choose1.getChildren().addAll(authorlargbook);
					Largeauthorbook(authorlargbook);

					break;
				}
				case "Small number of books": {
					choose1.getChildren().clear();

					authorsmalbook = new TextArea();
					authorsmalbook.setEditable(false);
					authorsmalbook.setPrefSize(200, 400);
					choose1.getChildren().addAll(authorsmalbook);
					Smallauthorbook(authorsmalbook);

					break;
				}
				default:
					throw new IllegalArgumentException("Unexpected value: ");
				}
			} else {
				throw new IllegalArgumentException("Unexpected value: ");
			}
		});

		HBox hsearchauthor = new HBox(20);
		hsearchauthor.getChildren().addAll(lsearchauthor, searchauthor);

		// Check if Author is Active or not
		Label lactiv = new Label("Enter an Author name to check if is (active, inactive)");
		lactiv.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		tactiv = new TextField();
		tactiv.setMinWidth(200);
		tactiv.setMinHeight(30);
		Button buttonactive = new Button("Check");
		buttonactive.setStyle(
				"-fx-text-fill: black; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-color: white;");
		buttonactive.setPrefWidth(65);
		buttonactive.setPrefHeight(10);
		// Action to check if the author is active or no
		buttonactive.setOnAction(e -> {
			choose1.getChildren().clear();
			choose1.setPadding(new Insets(93, 200, 200, 150));
			checkactive = new TextArea();
			Checkauthoractiv(tactiv, checkactive);
			choose1.getChildren().addAll(checkactive);
		});

		HBox hactiv = new HBox(20);
		hactiv.getChildren().addAll(tactiv, buttonactive);

		VBox vactive = new VBox(20);
		vactive.getChildren().addAll(lactiv, hactiv);

		VBox vstat = new VBox(80);
		vstat.getChildren().addAll(hnumberbook, hsearchyear, hsearchauthor, vactive);
		vstat.setPadding(new Insets(100, 0, 0, 50));

		// image back
		Image back = new Image(getClass().getResourceAsStream("right-arrow.png"));
		ImageView backimage = new ImageView(back);
		backimage.setFitWidth(70);
		backimage.setFitHeight(50);

		// button to go the back page
		Button bback = new Button("Back", backimage);
		bback.setStyle("-fx-font-weight: bold; -fx-font-size: 18px; -fx-background-color: white;");

		// Action to the back button
		bback.setOnAction(e -> {
			ViewBook hoho = new ViewBook();
			Stage soso1 = new Stage();
			hoho.start(soso1);
			primaryStage.close();
		});

		// Title on the page
		Label statlabel = new Label("                                      Statistics and Reports ");
		statlabel.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 50px;");
		HBox hback = new HBox(270);
		hback.getChildren().addAll(statlabel, bback);
		hback.setPadding(new Insets(15, 0, 0, 0));

		Color color2 = Color.web("#8FBC8F");
		root.setBackground(new Background(new BackgroundFill(color2, null, null)));

		Label lolol = new Label("\t \t ");

		root.setCenter(choose1);
		root.setRight(lolol);
		root.setLeft(vstat);
		root.setTop(hback);

		Scene scene = new Scene(root, 400, 400);
		primaryStage.setTitle("Statistics Book");
		primaryStage.setScene(scene);
		primaryStage.setMaximized(true);
		primaryStage.show();

	}

	// method to display number of Category
	public void NumberCatgory(TextArea textareacatgory) {
		ViewBook viewcatory = new ViewBook();
		int countercatgory = 0;

		for (Book bookcatgory : viewcatory.getBookList()) {
			if (combocatgory.getValue().equals(bookcatgory.getCategory())) {
				countercatgory += 1;
			}
		}
		textareacatgory
				.setText("Number of books from the category  " + combocatgory.getValue() + "\nis :  " + countercatgory);
		textareacatgory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
	}

	// method to display number of Author
	public void NumberAuthor(TextArea textareaauthor) {
		ViewBook viewauthor = new ViewBook();
		int counterauthor = 0;
		if (tauthor.getText().trim().isEmpty()) {
			displayAlert("Invalid Author", "This Author does not exist");
			return;
		}
		for (Book bookauthor : viewauthor.getBookList()) {
			if (tauthor.getText().equals(bookauthor.getAuthor())) {
				counterauthor += 1;
			}
		}
		textareaauthor.setText("Number of books from the Author  " + tauthor.getText() + "\nis :  " + counterauthor);
		textareaauthor.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
	}

	// method to display number of book by year
	public void Numberbookofyear(TextArea textareanumberbook) {
		ViewBook viewyear = new ViewBook();
		int counteryear = 0;
		if (tyear.getText().trim().isEmpty()) {
			displayAlert("Invalid Year", "This Year does not exist");
			return;
		}
		for (Book bookyear : viewyear.getBookList()) {
			if (tyear.getText().equals(bookyear.getYear())) {
				counteryear += 1;
			}
		}
		textareanumberbook.setText("Number of books from the year  " + tyear.getText() + "\nis :  " + counteryear);
		textareanumberbook.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
	}

	// Method to display large number of book in the year
	public void Largenumberbook(TextArea largenumberofbook) {
		try {
			ViewBook largenumber = new ViewBook();
			ArrayList<String> years = new ArrayList<>();
			ArrayList<Integer> number = new ArrayList<>();

			for (Book book : largenumber.getBookList()) {
				String yearbook = book.getYear();
				boolean exist = false;

				for (int i = 0; i < years.size(); i++) {
					if (years.get(i).equals(yearbook)) {
						number.set(i, number.get(i) + 1); // زيادة العدد في حال وجود السنة مسبقًا
						exist = true;
						break;
					}
				}
				// إذا لم تكن السنة موجودة، نضيفها إلى القائمة
				if (!exist) {
					years.add(yearbook);
					number.add(1); // إضافة العدد الصحيح وليس النص
				}
			}
			if (number.isEmpty()) {
				displayAlert("Error", "There is no data to display your request");
				return;
			}
			// ايجاد الحد الاقصى لعدد الكتب
			int maxbooks = 0;
			for (int count : number) {
				if (count > maxbooks) {
					maxbooks = count;
				}
			}
			// البحث عن جميع السنوات التي تحقق هذا العدد
			ArrayList<String> maxyear = new ArrayList<>();
			for (int i = 0; i < number.size(); i++) {
				if (number.get(i) == maxbooks) {
					maxyear.add(years.get(i));
				}
			}

			largenumberofbook.setText("The years with the largest number of books published are:\n");
			for (int i = 0; i < number.size(); i++) {
				if (number.get(i) == maxbooks) {
					// في حالة وجود اكثر من كتاب يتم طباعتهن
					largenumberofbook.appendText("- " + years.get(i) + " (" + maxbooks + " books )\n");
				}
			}
			largenumberofbook.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

		} catch (Exception e) {

			displayAlert("Error", "An erro in calculating the data");

		}
	}

	// Method to display small number of book in the year
	public void Smallnumberbook(TextArea smallnumberofbook) {
		try {
			ViewBook smallnumber = new ViewBook();
			ArrayList<String> years = new ArrayList<>();
			ArrayList<Integer> number = new ArrayList<>();

			for (Book book : smallnumber.getBookList()) {
				String yearbook = book.getYear();
				boolean exist = false;

				for (int i = 0; i < years.size(); i++) {
					if (years.get(i).equals(yearbook)) {
						number.set(i, number.get(i) + 1); // زيادة العدد في حال وجود السنة مسبقًا
						exist = true;
						break;
					}
				}
				// إذا لم تكن السنة موجودة، نضيفها إلى القائمة
				if (!exist) {
					years.add(yearbook);
					number.add(1); // إضافة العدد الصحيح وليس النص
				}
			}
			if (number.isEmpty()) {
				displayAlert("Error", "There is no data to display your request");
				return;
			}
			// ايجاد الحد الأدنى لعدد الكتب
			int minbooks = Integer.MAX_VALUE;
			for (int count : number) {
				if (count < minbooks) {
					minbooks = count;
				}
			}
			// البحث عن جميع السنوات التي تحقق هذا العدد
			ArrayList<String> minyear = new ArrayList<>();
			for (int i = 0; i < number.size(); i++) {
				if (number.get(i) == minbooks) {
					minyear.add(years.get(i));
				}
			}
			smallnumberofbook.setText("The years with the smallest number of books published are:\n");
			for (int i = 0; i < number.size(); i++) {
				if (number.get(i) == minbooks) {
					// في حالة وجود اكثر من كتاب يتم طباعتهن
					smallnumberofbook.appendText("- " + years.get(i) + " (" + minbooks + " books )\n");
				}
			}
			smallnumberofbook.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

		} catch (Exception e) {

			displayAlert("Error", "An error in calculating the data");
		}
	}

	// Show the author who has published the largest number of books, along with the
	// titles of these books.
	public void Largeauthorbook(TextArea maxauthorbook) {
		try {
			ViewBook viewBook = new ViewBook();
			ArrayList<String> authors = new ArrayList<>();
			ArrayList<Integer> bookCounts = new ArrayList<>();

			// حساب عدد الكتب لكل مؤلف
			for (Book book : viewBook.getBookList()) {
				String author = book.getAuthor();
				boolean exist = false;

				for (int i = 0; i < authors.size(); i++) {
					if (authors.get(i).equals(author)) {
						bookCounts.set(i, bookCounts.get(i) + 1);
						exist = true;
						break;
					}
				}
				// إذا لم يكن المؤلف موجودًا، نضيفه إلى القائمة
				if (!exist) {
					authors.add(author);
					bookCounts.add(1);
				}
			}
			if (bookCounts.isEmpty()) {
				displayAlert("Error", "There is no data to display your request");
				return;
			}
			// إيجاد الحد الأقصى لعدد الكتب المنشورة
			int maxBooks = 0;
			for (int count : bookCounts) {
				if (count > maxBooks) {
					maxBooks = count;
				}
			}
			// البحث عن جميع المؤلفين الذين نشروا نفس العدد الأكبر من الكتب
			ArrayList<String> maxauthors = new ArrayList<>();
			for (int i = 0; i < bookCounts.size(); i++) {
				if (bookCounts.get(i) == maxBooks) {
					maxauthors.add(authors.get(i));
				}
			}
			maxauthorbook.setText("The author with the largest number of books is :\n");
			for (int i = 0; i < maxauthors.size(); i++) {
				String author = maxauthors.get(i);
				maxauthorbook.appendText("\n ➤ " + author + " { " + maxBooks + " books }\n");
				// البحث عن عناوين الكتب التابعة لهذا المؤلف
				for (int j = 0; j < viewBook.getBookList().size(); j++) {
					Book book = viewBook.getBookList().get(j);
					if (book.getAuthor().equals(author)) {
						maxauthorbook.appendText("   - " + book.getTitle() + "\n");
					}
				}
			}
			maxauthorbook.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		} catch (Exception e) {

			displayAlert("Error", "An error in calculating the data");
		}
	}

	// Show the author who has published the fewest books, along with the titles of
	// these books.
	public void Smallauthorbook(TextArea minauthorbook) {
		try {
			ViewBook viewBook = new ViewBook();
			ArrayList<String> authors = new ArrayList<>();
			ArrayList<Integer> bookcounter = new ArrayList<>();

			if (viewBook.getBookList() == null) {
				displayAlert("Error", "Book list is null. Check data initialization.");
				return;
			}
			// حساب عدد الكتب لكل مؤلف
			for (Book book : viewBook.getBookList()) {
				String author = book.getAuthor();
				boolean exist = false;

				for (int i = 0; i < authors.size(); i++) {
					if (authors.get(i).equals(author)) {
						bookcounter.set(i, bookcounter.get(i) + 1);
						exist = true;
						break;
					}
				}
				// إذا لم يكن المؤلف موجودًا، نضيفه إلى القائمة
				if (!exist) {
					authors.add(author);
					bookcounter.add(1);
				}
			}
			if (bookcounter.isEmpty()) {
				displayAlert("Error", "There is no data to display your request.");
				return;
			}
			// إيجاد الحد الأدنى لعدد الكتب المنشورة
			int minbook = Integer.MAX_VALUE;
			for (int count : bookcounter) {
				if (count < minbook) {
					minbook = count;
				}
			}
			// البحث عن جميع المؤلفين الذين نشروا نفس العدد الأدنى من الكتب
			ArrayList<String> minauthors = new ArrayList<>();
			for (int i = 0; i < bookcounter.size(); i++) {
				if (bookcounter.get(i) == minbook) {
					minauthors.add(authors.get(i));
				}
			}
			minauthorbook.setText("The author with the fewest books is :\n");
			for (int i = 0; i < minauthors.size(); i++) {
				String author = minauthors.get(i);
				minauthorbook.appendText("\n ➤ " + author + " { " + minbook + " books }\n");
				// البحث عن عناوين الكتب التابعة لهذا المؤلف
				for (int j = 0; j < viewBook.getBookList().size(); j++) {
					Book book = viewBook.getBookList().get(j);
					if (book.getAuthor().equals(author)) {
						minauthorbook.appendText("   - " + book.getTitle() + "\n");
					}
				}
			}
			minauthorbook.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");

		} catch (Exception e) {

			displayAlert("Error", "An error occurred while calculating the data.");
		}
	}

	// Method to check if author is active or no
	public void Checkauthoractiv(TextField tactiv, TextArea authorStatus) {
		try {
			String authorname = tactiv.getText().trim(); // الحصول على اسم المؤلف من المستخدم

			// To check if the user insert the name or no
			if (authorname.isEmpty()) {
				displayAlert("Error", "Please enter author name");
				return;
			}
			ViewBook viewcheckbook = new ViewBook();
			int currentyear = Year.now().getValue(); // الحصول على السنة الحالية
			boolean existathour = false;
			boolean isactive = false;

			for (Book book : viewcheckbook.getBookList()) {
				if (book.getAuthor().equalsIgnoreCase(authorname)) {
					// if exist the author
					existathour = true;
					int bookyear = Integer.parseInt(book.getYear());

					if (bookyear >= (currentyear - 5)) {
						// في حال وجود كتاب خلال اخر خمس سنوات
						isactive = true;
					}
				}
			}
			// إذا لم يتم العثور على المؤلف في القائمة، يتم عرض رسالة خطأ
			if (!existathour) {
				displayAlert("Error", "This author does not exist");
				return;
			}
			// طباعة النتيجة مباشرة في الـ TextArea
			if (isactive) {
				authorStatus.setText("This Author ( " + authorname + " ) is  Active");
			} else {
				authorStatus.setText("This Author ( " + authorname + " ) is not Active");
			}
			authorStatus.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 25px;");
			authorStatus.setMinWidth(200);
			authorStatus.setMinHeight(50);

		} catch (Exception e) {

			displayAlert("Error", "An error occurred while calculating the data.");
		}
	}

	// Alert method
	public void displayAlert(String title, String content) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null); // النص الموجود في العنوان الفرعي (Header)
		alert.setContentText(content);
		alert.showAndWait();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
