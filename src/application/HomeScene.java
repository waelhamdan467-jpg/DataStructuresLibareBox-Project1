package application;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class HomeScene extends Application {

	@Override
	public void start(Stage primaryStage) {
		BorderPane root = new BorderPane();

		// The general image from the system
		Image libary = new Image(getClass().getResourceAsStream("BooxSysteme.png"));
		ImageView libaryimage = new ImageView(libary);
		libaryimage.setFitWidth(680);
		libaryimage.setFitHeight(530);

		// Send a message to the user
		libaryimage.setOnMouseClicked(e -> {
			Alert alert = new Alert(Alert.AlertType.INFORMATION);
			alert.setTitle("Library Information");
			alert.setHeaderText(null);

			TextArea textarea = new TextArea("This system was created by the student {  Wael Hamdan  } \n"
					+ "Which took a whole week of work \n"
					+ "He talks about his ( Library Management System ) through which books are added, selected and deleted, according to the user’s desire, and displays some statistics for the system in general."
					+ " I hope you like it And if you give me a mark that is worth this effort \n"
					+ "Thank you very much");
			textarea.setWrapText(true);
			textarea.setEditable(false);
			textarea.setStyle("-fx-font-size: 18px;");
			textarea.setPadding(new Insets(20));
			alert.getDialogPane().setContent(textarea);
			alert.getDialogPane().setPrefSize(600, 350);
			alert.showAndWait();
		});

		VBox imageContainer = new VBox(libaryimage);
		imageContainer.setAlignment(Pos.CENTER);
		imageContainer.setPadding(new Insets(20));

		// icon add book
		Image add = new Image(getClass().getResourceAsStream("book (3).png"));
		ImageView addimage = new ImageView(add);
		addimage.setFitWidth(200);
		addimage.setFitHeight(200);

		// icon show table view
		Image view = new Image(getClass().getResourceAsStream("book (2).png"));
		ImageView viewimage = new ImageView(view);
		viewimage.setFitWidth(200);
		viewimage.setFitHeight(200);

		// icon read data
		Image read = new Image(getClass().getResourceAsStream("archive.png"));
		ImageView readimage = new ImageView(read);
		readimage.setFitWidth(200);
		readimage.setFitHeight(200);

		// icon save data
		Image save = new Image(getClass().getResourceAsStream("writing.png"));
		ImageView saveimage = new ImageView(save);
		saveimage.setFitWidth(200);
		saveimage.setFitHeight(200);

		// to show new page to add data book
		Button addboox = new Button("", addimage);
		addboox.setStyle("-fx-background-color: white;");
		addboox.setPrefWidth(200);
		addboox.setPrefHeight(200);
		Label l1 = new Label("          Add Book");
		l1.setStyle("-fx-font-weight: bold; -fx-font-size: 20px;");
		VBox v1 = new VBox(5, addboox, l1);
		// Action to the button add book
		addboox.setOnAction(e -> {
			AddBook aoao = new AddBook();
			Stage soso1 = new Stage();
			aoao.start(soso1);
			primaryStage.close();
		});

		// to show new page ( table view )
		Button viewboox = new Button("", viewimage);
		viewboox.setStyle("-fx-background-color: white;");
		viewboox.setPrefWidth(200);
		viewboox.setPrefHeight(200);
		Label l2 = new Label("          View Book");
		l2.setStyle("-fx-font-weight: bold; -fx-font-size: 20px;");
		VBox v2 = new VBox(5, viewboox, l2);
		// Action to the button view
		viewboox.setOnAction(e -> {
			ViewBook vovo = new ViewBook();
			Stage soso2 = new Stage();
			vovo.start(soso2);
			primaryStage.close();

		});

		// read data from the file
		Button readboox = new Button("", readimage);
		readboox.setStyle("-fx-background-color: white;");
		readboox.setPrefWidth(200);
		readboox.setPrefHeight(200);
		Label l3 = new Label("        Read to File");
		l3.setStyle("-fx-font-weight: bold; -fx-font-size: 20px;");
		VBox v3 = new VBox(5, readboox, l3);
		// Action to the button read file && file chooser to read data from the file
		readboox.setOnAction(e -> {
			Readfile(primaryStage);
		});

		// save data from the file
		Button saveboox = new Button("", saveimage);
		saveboox.setStyle("-fx-background-color: white;");
		saveboox.setPrefWidth(200);
		saveboox.setPrefHeight(200);
		Label l4 = new Label("        Save to File");
		l4.setStyle("-fx-font-weight: bold; -fx-font-size: 20px;");
		VBox v4 = new VBox(5, saveboox, l4);
		// Action to the button save file && file chooser to save data from the file
		saveboox.setOnAction(e -> {
			Savetofile(primaryStage);
		});

		HBox hbutton1 = new HBox(10);
		hbutton1.getChildren().addAll(v1, v2);

		HBox hbutton2 = new HBox(10);
		hbutton2.getChildren().addAll(v3, v4);

		VBox vbutton1 = new VBox();
		vbutton1.getChildren().addAll(hbutton1, hbutton2);
		vbutton1.setAlignment(Pos.CENTER);
		vbutton1.setPadding(new Insets(140));

		root.setCenter(imageContainer);
		root.setRight(vbutton1);

		Label addbooklabel = new Label("                              Library Management System ");
		addbooklabel.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 50px;");
		BorderPane popo = new BorderPane();
		popo.setTop(addbooklabel);
		popo.setCenter(root);
		Color color2 = Color.web("#8FBC8F");
		popo.setBackground(new Background(new BackgroundFill(color2, null, null)));

		Scene scene = new Scene(popo, 400, 400);
		primaryStage.setTitle("Library Management System");
		primaryStage.setMaximized(true);
		primaryStage.setScene(scene);
		primaryStage.show();

	}

	// file chooser to Action read file
	public void Readfile(Stage primaryStage) {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Open Book File");
		fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
		File file = fileChooser.showOpenDialog(primaryStage);

		ViewBook viewbook = new ViewBook();

		if (file != null) {
			try (Scanner input = new Scanner(file)) {
				viewbook.getBookList().clear();

				ObservableList<Book> readlist = FXCollections.observableArrayList();
				while (input.hasNextLine()) {
					String[] data = input.nextLine().split(", ");
					String id = data[0];
					String title = data[1];
					String author = data[2];
					String category = data[3];
					String year = data[4];
					String isbn = data[5];
					if (data.length == 6) {
						Book newBook = new Book(id, title, author, category, year, isbn);
						// التحقق من التكرار قبل الإضافة
						boolean isDuplicate = false;
						for (Book book : readlist) {
							if (book.getId().equals(newBook.getId()) || book.getIsbn().equals(newBook.getIsbn())) {
								isDuplicate = true;
								break;
							}
						}
						// في حال كان غير مكرر تتم الاضافة
						if (!isDuplicate) {
							readlist.add(newBook);
						}
					}
				}
				// تحديث البيانات بعد إزالة التكرارات
				viewbook.getBookList().setAll(readlist);
				viewbook.getTableView().setItems(viewbook.getBookList());

			} catch (Exception e) {
				displayAlert("Error", "Failed to read the file.");
			}
		}
	}

	// file chooser to Action save file
	public void Savetofile(Stage primaryStage) {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Save Book File");
		fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
		File file = fileChooser.showSaveDialog(primaryStage);

		if (file != null) {
			try (FileWriter print = new FileWriter(file, false)) {
				ViewBook viewbook = new ViewBook();
				ArrayList<Book> printdata = new ArrayList<>();

				for (Book book : viewbook.getBookList()) {
					boolean isDuplicate = false;

					// التحقق من التكرار داخل القائمة
					for (Book books : printdata) {
						if (book.getId().equals(books.getId()) || book.getIsbn().equals(books.getIsbn())) {
							isDuplicate = true;
							break;
						}
					}
					if (!isDuplicate) {
						printdata.add(book);
					}
				}
				// كتابة الكتب غير المكررة فقط
				for (Book book : printdata) {
					print.write(book.toString() + "\n");
				}
			} catch (Exception e) {
				displayAlert("Error", "Failed to save the file.");
			}
		}
	}

	// Method to display an Alert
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
