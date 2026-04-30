package application;

import java.io.File;
import java.io.FileWriter;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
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

public class DeleteBook extends Application {

	private ViewBook updatebook = new ViewBook();
	private TextField tid = new TextField();
	private TextField ttitel = new TextField();
	private TextField tauthor = new TextField();
	private TextField tyear = new TextField();
	private TextField tisbn = new TextField();
	private ToggleGroup t = new ToggleGroup();
	private ObservableList<Book> bookList = updatebook.getBookList();
	private int index;
	private Button next, previous;

	@Override
	public void start(Stage primaryStage) {

		Label lid = new Label("Boob ID: ");
		lid.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		lid.setPrefWidth(170); // لجعل مسافة الليبل ثابته
		tid.setPrefColumnCount(18);
		tid.setEditable(false);
		HBox h1 = new HBox(10, lid, tid);

		Label ltitel = new Label("Titel: ");
		ltitel.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		ltitel.setPrefWidth(170); // لجعل مسافة الليبل ثابته
		ttitel.setPrefColumnCount(18);
		ttitel.setEditable(false);
		HBox h2 = new HBox(10, ltitel, ttitel);

		// المؤلف
		Label lauthor = new Label("Author: ");
		lauthor.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		lauthor.setPrefWidth(170); // لجعل مسافة الليبل ثابته
		tauthor.setPrefColumnCount(18);
		tauthor.setEditable(false);
		HBox h3 = new HBox(10, lauthor, tauthor);

		// الفئة
		Label lcategory = new Label("Category: ");
		lcategory.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		lcategory.setPrefWidth(150); // لجعل مسافة الليبل ثابته

		RadioButton technologe = new RadioButton("Technologe");
		technologe.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		technologe.setDisable(true);
		RadioButton literature = new RadioButton("Literature");// الادب
		literature.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		literature.setDisable(true);
		RadioButton history = new RadioButton("History & Geography");
		history.setStyle("-fx-font-weight: bold;  -fx-font-size: 15px;");
		history.setDisable(true);
		RadioButton socialsciences = new RadioButton("Social Sciences");// العلوم الاجتماعية
		socialsciences.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		socialsciences.setDisable(true);
		RadioButton business = new RadioButton("Business");
		business.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		business.setDisable(true);
		RadioButton religion = new RadioButton("Religion");// الدين
		religion.setStyle("-fx-font-weight: bold;  -fx-font-size: 15px;");
		religion.setDisable(true);
		RadioButton medicine = new RadioButton("Medicine");
		medicine.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		medicine.setDisable(true);
		RadioButton languages = new RadioButton("Languages");
		languages.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		languages.setDisable(true);
		RadioButton environmental = new RadioButton("Environmental");
		environmental.setStyle("-fx-font-weight: bold;  -fx-font-size: 15px;");
		environmental.setDisable(true);
		RadioButton other = new RadioButton("Other");
		other.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
		other.setDisable(true);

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
		lyear.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		lyear.setPrefWidth(170); // لجعل مسافة الليبل ثابته
		tyear.setPrefColumnCount(18);
		tyear.setEditable(false);
		HBox h4 = new HBox(10, lyear, tyear);

		Label lisbn = new Label("ISBN: ");
		lisbn.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		lisbn.setPrefWidth(170); // لجعل مسافة الليبل ثابته
		tisbn.setPrefColumnCount(18);
		tisbn.setEditable(false);
		HBox h5 = new HBox(10, lisbn, tisbn);

		// icon add book
		Image delet = new Image(getClass().getResourceAsStream("delete (6).png"));
		ImageView deletimage = new ImageView(delet);
		deletimage.setFitWidth(40);
		deletimage.setFitHeight(40);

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

		Button addbutton = new Button("Delete Book", deletimage);
		addbutton.setStyle("-fx-background-color: white; -fx-font-size: 16px;-fx-font-weight: bold;");
		addbutton.setPrefWidth(200);
		addbutton.setPrefHeight(60);
		// Action to the button add book
		addbutton.setOnAction(e -> {
			deleteBook();
		});

		Button backbutton = new Button("    Back", backimage);
		backbutton.setStyle("-fx-background-color: white; -fx-font-size: 16px;-fx-font-weight: bold;");
		backbutton.setPrefWidth(200);
		backbutton.setPrefHeight(60);
		// Action to the button back
		backbutton.setOnAction(e -> {
			ViewBook deletbook = new ViewBook();
			Stage newstage = new Stage();
			deletbook.start(newstage);
			primaryStage.close();

		});

		// icon to go next book
		Image nextt = new Image(getClass().getResourceAsStream("angle-double-small-left.png"));
		ImageView nextimage = new ImageView(nextt);
		nextimage.setFitWidth(50);
		nextimage.setFitHeight(50);

		// icon to go previous book
		Image previoust = new Image(getClass().getResourceAsStream("angle-double-small-left (1).png"));
		ImageView previousimage = new ImageView(previoust);
		previousimage.setFitWidth(50);
		previousimage.setFitHeight(50);

		// Button to go next book
		next = new Button("    next", nextimage);
		next.setStyle("-fx-background-color: transparent; -fx-font-size: 16px; -fx-font-weight: bold;");
		next.setPrefWidth(200);
		next.setPrefHeight(60);
		next.setOnAction(e -> {
			NextBook();
		});

		// Button to go previous book
		previous = new Button("previous     ", previousimage);
		previous.setStyle("-fx-background-color: transparent; -fx-font-size: 16px; -fx-font-weight: bold;");
		previous.setPrefWidth(200);
		previous.setPrefHeight(60);
		previous.setContentDisplay(ContentDisplay.RIGHT);// لجعل الصورة قبل الخط
		previous.setOnAction(e -> {
			PreviousBook();
		});

		HBox hor = new HBox(20);
		hor.getChildren().addAll(next, previous);
		hor.setAlignment(Pos.CENTER);
		hor.setPadding(new Insets(70));

		HBox himage = new HBox(20);
		himage.getChildren().addAll(addbutton, backbutton);
		himage.setAlignment(Pos.CENTER);

		VBox v = new VBox(20);
		v.getChildren().addAll(h1, h2, h3, h4, h5, fradio, hor);
		v.setPadding(new Insets(15));
		v.setAlignment(Pos.TOP_LEFT);

		Label addbooklabel = new Label("                                             Delete Book");
		addbooklabel.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 50px;");
		BorderPane popo1 = new BorderPane();
		popo1.setTop(addbooklabel);
		popo1.setCenter(v);

		BorderPane popo2 = new BorderPane();
		popo2.setTop(popo1);
		popo2.setCenter(himage);

		Color color2 = Color.web("#8FBC8F");
		popo2.setBackground(new Background(new BackgroundFill(color2, null, null)));

		Scene scene = new Scene(popo2, 400, 400);
		primaryStage.setTitle("Delete Box");
		primaryStage.setMaximized(true);
		primaryStage.setScene(scene);
		primaryStage.show();

	}

	// to go the next data book
	public void NextBook() {
		if (index < bookList.size() - 1) {
			index++;
			displayDataBook(index);
		} else {
			displayAlert("End of List", "You have reached the last book.");
		}
		previous.setDisable(index == 0);
		next.setDisable(index == bookList.size() - 1);
	}

	// to go the Previous data book
	public void PreviousBook() {
		if (index > 0) {
			index--;
			displayDataBook(index);
		} else {
			displayAlert("Start of List", "You are at the first book.");
		}
		// to move in button
		previous.setDisable(index == 0);
		next.setDisable(index == bookList.size() - 1);
	}

	// to show data to each book
	public void displayDataBook(int index) {
		Book book = bookList.get(index);
		tid.setText(book.getId());
		ttitel.setText(book.getTitle());
		tauthor.setText(book.getAuthor());
		tyear.setText(book.getYear());
		tisbn.setText(book.getIsbn());

		for (Toggle toggle : t.getToggles()) {
			RadioButton rb = (RadioButton) toggle;
			if (rb.getText().equals(book.getCategory())) {
				rb.setSelected(true);
				break;
			}
		}
		// to move in button
		previous.setDisable(index == 0);
		next.setDisable(index == bookList.size() - 1);
	}

	// to suer delete book , and save change
	public void deleteBook() {
		if (bookList.isEmpty())
			return;

		// إنشاء نافذة تأكيد للحذف
		Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
		confirmAlert.setTitle("Confirm Deletion");
		confirmAlert.setHeaderText(null);
		confirmAlert.setContentText("Are you sure you want to delete this book?");

		confirmAlert.showAndWait().ifPresent(response -> {
			if (response == ButtonType.OK) {
				// تنفيذ عملية الحذف إذا وافق المستخدم
				bookList.remove(index);
				SaveToFile("C:\\Users\\waelh\\OneDrive\\Desktop\\BookData.txt");
				displayAlert1("Success", "Book deleted successfully.");

				// إذا أصبحت القائمة فارغة بعد الحذف
				if (bookList.isEmpty()) {
					displayAlert("No Books Left", "All books have been deleted.");
					return;
				}

				// تحديث الفهرس لعرض كتاب آخر بعد الحذف
				index = Math.min(index, bookList.size() - 1);
				displayDataBook(index);
			}
		});
	}

	// save change to the general file
	public void SaveToFile(String path) {
		File file = new File(path);
		try (FileWriter print = new FileWriter(file, false)) {
			for (Book book : updatebook.getBookList()) {
				print.write(book.getId() + ", " + book.getTitle() + ", " + book.getAuthor() + ", " + book.getCategory()
						+ ", " + book.getYear() + ", " + book.getIsbn() + "\n");
			}
		} catch (Exception e) {
			displayAlert("Error", "Error saving to file");
		}
	}

	// method to display the alert error
	public void displayAlert(String title, String content) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(title);
		alert.setHeaderText(null); // النص الموجود في العنوان الفرعي (Header)
		alert.setContentText(content);
		alert.showAndWait();
	}

	// method to display the alert Success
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
