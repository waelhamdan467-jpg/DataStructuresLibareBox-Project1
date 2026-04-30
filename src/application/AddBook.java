package application;

import java.io.File;
import java.io.FileWriter;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class AddBook extends Application {
	@Override
	public void start(Stage primaryStage) {

		Label lid = new Label("Boob ID: ");
		TextField tid = new TextField();
		lid.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		lid.setPrefWidth(170); // لجعل مسافة الليبل ثابته
		tid.setPrefColumnCount(18);
		HBox h1 = new HBox(10, lid, tid);

		Label ltitel = new Label("Titel: ");
		TextField ttitel = new TextField();
		ltitel.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		ltitel.setPrefWidth(170); // لجعل مسافة الليبل ثابته
		ttitel.setPrefColumnCount(18);
		HBox h2 = new HBox(10, ltitel, ttitel);

		// المؤلف
		Label lauthor = new Label("Author: ");
		TextField tauthor = new TextField();
		lauthor.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		lauthor.setPrefWidth(170); // لجعل مسافة الليبل ثابته
		tauthor.setPrefColumnCount(18);
		HBox h3 = new HBox(10, lauthor, tauthor);

		// الفئة
		Label lcategory = new Label("Category: ");
		lcategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		lcategory.setPrefWidth(150); // لجعل مسافة الليبل ثابته

		RadioButton technologe = new RadioButton("Technologe");
		technologe.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		RadioButton literature = new RadioButton("Literature");// الادب
		literature.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		RadioButton history = new RadioButton("History & Geography");
		history.setStyle("-fx-font-weight: bold;  -fx-font-size: 15px;");
		RadioButton socialsciences = new RadioButton("Social Sciences");// العلوم الاجتماعية
		socialsciences.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		RadioButton business = new RadioButton("Business");
		business.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		RadioButton religion = new RadioButton("Religion");// الدين
		religion.setStyle("-fx-font-weight: bold;  -fx-font-size: 15px;");
		RadioButton medicine = new RadioButton("Medicine");
		medicine.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		RadioButton languages = new RadioButton("Languages");
		languages.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		RadioButton environmental = new RadioButton("Environmental");
		environmental.setStyle("-fx-font-weight: bold;  -fx-font-size: 15px;");
		RadioButton other = new RadioButton("Other");
		other.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");

		ToggleGroup t = new ToggleGroup();
		technologe.setToggleGroup(t);
		literature.setToggleGroup(t);
		history.setToggleGroup(t);
		socialsciences.setToggleGroup(t);
		business.setToggleGroup(t);
		religion.setToggleGroup(t);
		medicine.setToggleGroup(t);
		languages.setToggleGroup(t);
		environmental.setToggleGroup(t);
		other.setToggleGroup(t);

		HBox hradio1 = new HBox(20);
		hradio1.getChildren().addAll(technologe, literature, history, socialsciences, business);

		HBox hradio2 = new HBox(20);
		hradio2.getChildren().addAll(religion, medicine, languages, environmental, other);

		VBox vradio = new VBox(20);
		vradio.getChildren().addAll(hradio1, hradio2);

		FlowPane fradio = new FlowPane();
		fradio.getChildren().addAll(lcategory, vradio);
		fradio.setHgap(20);

		Label lyear = new Label("Published Year: ");
		TextField tyear = new TextField();
		lyear.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		lyear.setPrefWidth(170); // لجعل مسافة الليبل ثابته
		tyear.setPrefColumnCount(18);
		HBox h4 = new HBox(10, lyear, tyear);

		Label lisbn = new Label("ISBN: ");
		TextField tisbn = new TextField();
		lisbn.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		lisbn.setPrefWidth(170); // لجعل مسافة الليبل ثابته
		tisbn.setPrefColumnCount(18);
		HBox h5 = new HBox(10, lisbn, tisbn);

		// icon add book
		Image add = new Image(getClass().getResourceAsStream("book (5).png"));
		ImageView addimage = new ImageView(add);
		addimage.setFitWidth(50);
		addimage.setFitHeight(50);

		// icon back the last page
		Image back = new Image(getClass().getResourceAsStream("right-arrow.png"));
		ImageView backimage = new ImageView(back);
		backimage.setFitWidth(50);
		backimage.setFitHeight(50);

		// icon clear data
		Image clear = new Image(getClass().getResourceAsStream("dust (1).png"));
		ImageView clearimage = new ImageView(clear);
		clearimage.setFitWidth(50);
		clearimage.setFitHeight(50);

		// button to add the data book iv the table view 
		Button addbutton = new Button("Add Book", addimage);
		addbutton.setStyle("-fx-background-color: white; -fx-font-size: 16px;-fx-font-weight: bold;");
		addbutton.setPrefWidth(200);
		addbutton.setPrefHeight(60);
		// Action to the button add book
		addbutton.setOnAction(e -> {

			boolean valid = adddataBook(tid, ttitel, tauthor, t, tyear, tisbn);

			if (valid) {
				displayAlert1("Success !!!!!", "The book has been added successfully!!!");

				tid.clear();
				ttitel.clear();
				tauthor.clear();
				t.selectToggle(null);
				tyear.clear();
				tisbn.clear();

				ViewBook added = new ViewBook();
				Stage newstage = new Stage();
				added.start(newstage);
				primaryStage.close();

			}
		});

		//button to back the home scene
		Button backbutton = new Button("    Back", backimage);
		backbutton.setStyle("-fx-background-color: white; -fx-font-size: 16px;-fx-font-weight: bold;");
		backbutton.setPrefWidth(200);
		backbutton.setPrefHeight(60);
		// Action to the button back
		backbutton.setOnAction(e -> {
			HomeScene home = new HomeScene();
			Stage soso = new Stage();
			home.start(soso);
			primaryStage.close();
		});

		//button to clear the all text field 
		Button clearbutton = new Button("  Clear", clearimage);
		clearbutton.setStyle("-fx-background-color: white; -fx-font-size: 16px;-fx-font-weight: bold;");
		clearbutton.setPrefWidth(200);
		clearbutton.setPrefHeight(60);
		// Action to the button back
		clearbutton.setOnAction(e -> {
			ttitel.clear();
			tauthor.clear();
			t.selectToggle(null);
			tyear.clear();
			tisbn.clear();
		});

		HBox himage = new HBox(20);
		himage.getChildren().addAll(clearbutton, backbutton);
		himage.setAlignment(Pos.CENTER);

		VBox vimage = new VBox(20);
		vimage.getChildren().addAll(addbutton, himage);
		vimage.setAlignment(Pos.CENTER);

		VBox v = new VBox(20);
		v.getChildren().addAll(h1, h2, h3, h4, h5, fradio);
		v.setPadding(new Insets(15));
		v.setAlignment(Pos.TOP_LEFT);

		//the title of scene
		Label addbooklabel = new Label("                                                Add Book");
		addbooklabel.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 50px;");
		BorderPane popo1 = new BorderPane();
		popo1.setTop(addbooklabel);
		popo1.setCenter(v);

		// image book
		Image book = new Image(getClass().getResourceAsStream("stack-of-books.png"));
		ImageView bookimage = new ImageView(book);
		bookimage.setFitWidth(400);
		bookimage.setFitHeight(400);

		BorderPane popo2 = new BorderPane();
		popo2.setTop(popo1);
		popo2.setCenter(vimage);
		popo2.setRight(bookimage);

		Color color2 = Color.web("#8FBC8F");
		popo2.setBackground(new Background(new BackgroundFill(color2, null, null)));    

		Scene scene = new Scene(popo2, 400, 400);
		primaryStage.setTitle("Add Box");
		primaryStage.setMaximized(true);
		primaryStage.setScene(scene);
		primaryStage.show();

	}

	// method to add the data of the book
	public boolean adddataBook(TextField tid, TextField ttitel, TextField tauthor, ToggleGroup t, TextField tyear,
			TextField tisbn) {
		RadioButton youchoos = (RadioButton) t.getSelectedToggle();
		if (tid.getText().isEmpty() || ttitel.getText().isEmpty() || tauthor.getText().isEmpty() || youchoos == null
				|| tyear.getText().isEmpty() || tisbn.getText().isEmpty()) {
			displayAlert("Error", "Please fill out all empty fields");
			return false;
		}
		// التأكد من ان رقم الكتاب يساوي 13 رقم وانه لا يحتوي على نصوص فقط ارقام
		if (tisbn.getText().length() != 13 || !tisbn.getText().matches("\\d+")) {
			displayAlert("Error", "ISBN must be exactly 13 digits.");
			return false;
		}

		Book newBook = new Book(tid.getText(), ttitel.getText(), tauthor.getText(), youchoos.getText(), tyear.getText(),
				tisbn.getText());
		saveBookToFile(newBook);

		ViewBook vbook = new ViewBook();
		vbook.getBookList().add(newBook);
		vbook.getTableView().setItems(vbook.getBookList());
		return true;
	}

	//save the new data book to the file
	public void saveBookToFile(Book book) {
		File file = new File("C:\\Users\\waelh\\OneDrive\\Desktop\\BookData.txt");
		try (FileWriter print = new FileWriter(file, true)) {
			print.write(book.getId() + ", " + book.getTitle() + ", " + book.getAuthor() + ", " + book.getCategory()
					+ ", " + book.getYear() + ", " + book.getIsbn() + "\n");
			print.close();
		} catch (Exception e) {
			displayAlert("Error", "Error to write book");
		}
	}

	// method to display an alert error
	public void displayAlert(String title, String content) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null); // النص الموجود في العنوان الفرعي (Header)
		alert.setContentText(content);
		alert.showAndWait();
	}

	// method to display an alert information
	public void displayAlert1(String title, String content) {
		Alert success = new Alert(Alert.AlertType.INFORMATION);
		success.setTitle(title);
		success.setHeaderText(null);
		success.setContentText(content);
		success.showAndWait();
	}

	public static void main(String[] args) {
		launch(args);
	}

}
