package application;

import java.io.File;
import java.util.Comparator;
import java.util.Scanner;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class ViewBook extends Application {

	public static final TableView<Book> tableView = new TableView<Book>();
	public static final ObservableList<Book> bookList = FXCollections.observableArrayList();

	public TableView<Book> getTableView() {
		return tableView;
	}

	public ObservableList<Book> getBookList() {
		return bookList;
	}

	@Override
	public void start(Stage primaryStage) {

		// image back
		Image back = new Image(getClass().getResourceAsStream("right-arrow.png"));
		ImageView backimage = new ImageView(back);
		backimage.setFitWidth(80);
		backimage.setFitHeight(50);

		// button to go the back page
		Button bback = new Button("Back", backimage);
		bback.setStyle("-fx-font-weight: bold; -fx-font-size: 18px; -fx-background-color: white;");
		// Action to the back button
		bback.setOnAction(e -> {
			HomeScene hoho = new HomeScene();
			Stage soso1 = new Stage();
			hoho.start(soso1);
			primaryStage.close();
		});

		// image search by id book
		Image searchid = new Image(getClass().getResourceAsStream("search (3).png"));
		ImageView searchidimage = new ImageView(searchid);
		searchidimage.setFitWidth(120);
		searchidimage.setFitHeight(120);

		// image to search by title book
		Image searchtitle = new Image(getClass().getResourceAsStream("book (4).png"));
		ImageView searchtitleimage = new ImageView(searchtitle);
		searchtitleimage.setFitWidth(120);
		searchtitleimage.setFitHeight(120);

		// image to statistic book
		Image statistic = new Image(getClass().getResourceAsStream("book (6).png"));
		ImageView statisticimage = new ImageView(statistic);
		statisticimage.setFitWidth(120);
		statisticimage.setFitHeight(120);

		// image to update book
		Image update = new Image(getClass().getResourceAsStream("phonebook.png"));
		ImageView updateimage = new ImageView(update);
		updateimage.setFitWidth(120);
		updateimage.setFitHeight(120);

		// image to delete book
		Image delete = new Image(getClass().getResourceAsStream("delete (2).png"));
		ImageView deleteimage = new ImageView(delete);
		deleteimage.setFitWidth(120);
		deleteimage.setFitHeight(120);

		// image to search author book
		Image authorsearch = new Image(getClass().getResourceAsStream("author.png"));
		ImageView authorimage = new ImageView(authorsearch);
		authorimage.setFitWidth(120);
		authorimage.setFitHeight(120);

		// icon to search id or title
		Image search = new Image(getClass().getResourceAsStream("search (2).png"));
		ImageView iconsearch = new ImageView(search);
		iconsearch.setFitWidth(20);
		iconsearch.setFitHeight(20);

		// button to search by id book
		Button bsearchid = new Button("", searchidimage);
		bsearchid.setStyle("-fx-background-color: white;");
		Label l1 = new Label("   Search ID");
		l1.setStyle("-fx-font-weight: bold; -fx-font-size: 20px;");
		VBox v1 = new VBox(5, bsearchid, l1);

		// button to search by title book
		Button bsearchtitle = new Button("", searchtitleimage);
		bsearchtitle.setStyle("-fx-background-color: white;");
		Label l2 = new Label(" Search Title");
		l2.setStyle("-fx-font-weight: bold; -fx-font-size: 20px;");
		VBox v2 = new VBox(5, bsearchtitle, l2);

		// button to search by author book
		Button bsearchauthor = new Button("", authorimage);
		bsearchauthor.setStyle("-fx-background-color: white;");
		Label l3 = new Label(" Search Author");
		l3.setStyle("-fx-font-weight: bold; -fx-font-size: 20px;");
		VBox v9 = new VBox(5, bsearchauthor, l3);

		HBox hsearch = new HBox(20);

		// Action search by id book
		bsearchid.setOnAction(e -> {
			Label lid = new Label("Book ID:");
			TextField tid = new TextField();
			Button search1id = new Button("", iconsearch);
			search1id.setStyle("-fx-background-color: white;");

			tid.setPrefColumnCount(15);
			lid.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
			lid.setTextFill(Color.BLACK);

			// مسح الأدوات الموجودة ثم الإضافة
			hsearch.getChildren().clear();
			hsearch.getChildren().addAll(lid, tid, search1id);
			tableView.setItems(bookList);// لاظهار جميع البيانات قبل البحث عن الكتاب المطلوب
			// عند الضغط على زر البحث
			search1id.setOnAction(ee -> {
				String searchId = tid.getText().trim();

				// التحقق إذا كان الحقل فارغ
				if (searchId.isEmpty()) {
					displayAlert("Error", "Please enter a number (ID) to search");
					return;
				}
				// البحث عن الكتاب في القائمة
				Book searchidbook = null;
				for (Book book : bookList) {
					if (book.getId().equals(searchId)) {
						searchidbook = book;
						break;
					}
				}
				if (searchidbook == null) {
					displayAlert("Invaled ID Book", "The book ID entered does not exist");
				} else {
					// show the data book to the table view
					tableView.setItems(FXCollections.observableArrayList(searchidbook));
				}
			});
		});

		// Action search by title book
		bsearchtitle.setOnAction(e -> {
			Label ltitle = new Label("Search Title:");
			TextField ttitle = new TextField();
			Button searchti = new Button("", iconsearch);
			searchti.setStyle("-fx-background-color: white;");

			ttitle.setPrefColumnCount(15);
			ltitle.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
			ltitle.setTextFill(Color.BLACK);

			hsearch.getChildren().clear();
			hsearch.getChildren().addAll(ltitle, ttitle, searchti);
			// to shoe the data in the table view before search
			tableView.setItems(bookList);

			// البحث أثناء الكتابة
			ttitle.textProperty().addListener((observable, wael, value) -> {
				String searchtitlee = value.trim().toLowerCase();
				if (searchtitlee.isEmpty()) {
					tableView.setItems(bookList); // إظهار جميع الكتب عند إفراغ مربع البحث
					return;
				}
				ObservableList<Book> allbooktitle = FXCollections.observableArrayList();
				for (Book book : bookList) {
					if (book.getTitle().toLowerCase().contains(searchtitlee)) {
						allbooktitle.add(book);
					}
				}
				tableView.setItems(allbooktitle);
			});

			// عند الضغط على زر البحث
			searchti.setOnAction(ev -> {
				String searchText = ttitle.getText().trim().toLowerCase();
				if (searchText.isEmpty()) {
					displayAlert("Error", "Please enter a title to search");
					return;
				}
				ObservableList<Book> searchbutton = FXCollections.observableArrayList();
				for (Book book : bookList) {
					if (book.getTitle().toLowerCase().contains(searchText)) {
						searchbutton.add(book);
					}
				}
				if (searchbutton.isEmpty()) {
					displayAlert("Not Found", "No books match your search criteria.");
				} else {
					tableView.setItems(searchbutton);
				}
			});
		});

		// Action to search Author book
		bsearchauthor.setOnAction(e -> {
			Label lauthor = new Label("Search Author:");
			TextField tauthor = new TextField();
			Button searchauthor = new Button("", iconsearch);
			searchauthor.setStyle("-fx-background-color: white;");

			tauthor.setPrefColumnCount(15);
			lauthor.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
			lauthor.setTextFill(Color.BLACK);

			hsearch.getChildren().clear();
			hsearch.getChildren().addAll(lauthor, tauthor, searchauthor);
			// to shoe the data in the table view before search
			tableView.setItems(bookList);

			// لمزامنه الكتابة مع البحث
			tauthor.textProperty().addListener((observable, wael, value) -> {
				String searchText = value.trim().toLowerCase();
				if (searchText.isEmpty()) {
					tableView.setItems(bookList); // عرض جميع البيانات إذا كان الحقل فارغًا
					return;
				}
				ObservableList<Book> allbookauthor = FXCollections.observableArrayList();
				for (Book book : bookList) {
					if (book.getAuthor().toLowerCase().contains(searchText)) {
						allbookauthor.add(book);
					}
				}
				tableView.setItems(allbookauthor);
			});

			searchauthor.setOnAction(ev -> {
				String searchidtext = tauthor.getText().trim().toLowerCase();
				if (searchidtext.isEmpty()) {
					displayAlert("Error", "Please enter an author name to search");
					return;
				}
				ObservableList<Book> searchbutton = FXCollections.observableArrayList();
				for (Book book : bookList) {
					if (book.getAuthor().toLowerCase().contains(searchidtext)) {
						searchbutton.add(book);
					}
				}
				if (searchbutton.isEmpty()) {
					displayAlert("Not Found", "No books match your search criteria.");
				} else {
					tableView.setItems(searchbutton);
				}
			});
		});
		// button to go the page update data book
		Button bupdate = new Button("", updateimage);
		bupdate.setStyle("-fx-background-color: white;");
		Label l4 = new Label("      Update");
		l4.setStyle("-fx-font-weight: bold; -fx-font-size: 20px;");
		VBox v3 = new VBox(5, bupdate, l4);

		// Action to move to the interface Update Book
		bupdate.setOnAction(e -> {
			UpdateBook updatebook = new UpdateBook();
			Stage soso1 = new Stage();
			updatebook.start(soso1);
			primaryStage.close();
		});

		// button to go the page delete book
		Button bdelete = new Button("", deleteimage);
		bdelete.setStyle("-fx-background-color: white;");
		Label l5 = new Label("      Delete");
		l5.setStyle("-fx-font-weight: bold; -fx-font-size: 20px;");
		VBox v4 = new VBox(5, bdelete, l5);

		// Action to move to the interface Delete Book
		bdelete.setOnAction(e -> {
			DeleteBook deletbook = new DeleteBook();
			Stage soso2 = new Stage();
			deletbook.start(soso2);
			primaryStage.close();
		});

		Button statisticbutton = new Button("", statisticimage);
		statisticbutton.setStyle("-fx-background-color: white;");
		Label l6 = new Label("    statistics");
		l6.setStyle("-fx-font-weight: bold; -fx-font-size: 20px;");
		VBox v5 = new VBox(5, statisticbutton, l6);

		// Action to move to the interface Statistics Book
		statisticbutton.setOnAction(e -> {
			StatisticsBook soso1 = new StatisticsBook();
			Stage soso2 = new Stage();
			soso1.start(soso2);
			primaryStage.close();
		});

		// Label to Sort
		Label lsort = new Label("Sorted :");
		lsort.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 20px;");
		ComboBox<String> combosort = new ComboBox<String>();
		combosort.getItems().addAll("by Title (Ascending)", "by Author (Ascending)", "by Year (Ascending)",
				"by Title (Descending)", "by Author(Descending)", "by Year (Descending)");
		combosort.setStyle(
				"-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 14px;-fx-background-color: white;");
		combosort.setMinWidth(100);
		combosort.setMinHeight(35);
		// Action to select combo box to display the sort type
		combosort.setOnAction(e -> {
			String choose = combosort.getValue().trim();
			// using Comparator to sort the book (Ascending/Descending)
			Comparator<Book> comparator = new Comparator<>() {

				@Override
				public int compare(Book o1, Book o2) {
					if (choose != null) {

						switch (choose) {
						case "by Title (Ascending)":

							return o1.getTitle().compareToIgnoreCase(o2.getTitle());
						case "by Author (Ascending)":

							return o1.getAuthor().compareToIgnoreCase(o2.getAuthor());

						case "by Year (Ascending)":

							return o1.getYear().compareToIgnoreCase(o2.getYear());

						case "by Title (Descending)":

							return o2.getTitle().compareToIgnoreCase(o1.getTitle());

						case "by Author (Descending)":

							return o2.getAuthor().compareToIgnoreCase(o1.getAuthor());

						case "by Year (Descending)":

							return o2.getYear().compareToIgnoreCase(o1.getYear());

						default:
							throw new IllegalArgumentException("Exception Invalid choose ");
						}
					} else {
						throw new IllegalArgumentException("Exception Invalid choose ");
					}
				}
			};
			FXCollections.sort(bookList, comparator);
			tableView.setItems(bookList);
		});

		VBox v6 = new VBox(10);
		v6.getChildren().addAll(lsort, combosort);
		v5.setAlignment(Pos.CENTER);

		HBox hbutton = new HBox(15);
		hbutton.getChildren().addAll(v1, v2, v9, v5, v3, v4, v6);

		FlowPane fwfw = new FlowPane();
		fwfw.getChildren().addAll(hbutton, bback);
		fwfw.setHgap(180);

		VBox vtop = new VBox(10);
		vtop.getChildren().addAll(fwfw, hsearch);
		vtop.setPadding(new Insets(40));
		vtop.setAlignment(Pos.TOP_CENTER);

		// هذا السطر لحذف الاعمدة قبل اضافتها من جديد لتجنب مشكلة تضاعف عدد الاعمدة عند
		// التعديل او حذف الكتاب
		tableView.getColumns().clear();
		// table column ( we have the all data as needed )
		TableColumn<Book, String> id = new TableColumn<Book, String>("Book ID");
		id.setCellValueFactory(new PropertyValueFactory<>("id"));
		id.setMinWidth(140);

		TableColumn<Book, String> title = new TableColumn<Book, String>("Title");
		title.setCellValueFactory(new PropertyValueFactory<>("title"));
		title.setMinWidth(210);

		TableColumn<Book, String> author = new TableColumn<Book, String>("Author");
		author.setCellValueFactory(new PropertyValueFactory<>("author"));
		author.setMinWidth(140);

		TableColumn<Book, String> category = new TableColumn<Book, String>("Category");
		category.setCellValueFactory(new PropertyValueFactory<>("category"));
		category.setMinWidth(170);

		TableColumn<Book, String> year = new TableColumn<Book, String>("Published Year");
		year.setCellValueFactory(new PropertyValueFactory<>("year"));
		year.setMinWidth(140);

		TableColumn<Book, String> isbn = new TableColumn<Book, String>("ISBN");
		isbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
		isbn.setMinWidth(140);

		tableView.getColumns().addAll(id, title, author, category, year, isbn);
		tableView.setPrefHeight(400);
		tableView.setStyle("-fx-table-cell-border-color: transparent;-fx-font-size: 16px;");

		VBox vfinsh = new VBox(40);
		vfinsh.getChildren().addAll(vtop, tableView);
		vfinsh.setAlignment(Pos.TOP_CENTER);

		Label addbooklabel = new Label("                                                              view Book");
		addbooklabel.setStyle("-fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 40px;");
		BorderPane popo = new BorderPane();
		popo.setTop(addbooklabel);
		popo.setCenter(vfinsh);
		// add to color by back ground in the scene
		Color color2 = Color.web("#8FBC8F");
		popo.setBackground(new Background(new BackgroundFill(color2, null, null)));

		Scene scene = new Scene(popo, 400, 400);
		primaryStage.setTitle("View Boox");
		primaryStage.setMaximized(true);
		primaryStage.setScene(scene);
		primaryStage.show();

	}

	// file chooser to Action read file
	public void adddatatoFile() {
		File file = new File("C:\\Users\\waelh\\OneDrive\\Desktop\\BookData.txt");
		if (file != null) {
			try (Scanner input = new Scanner(file)) {
				while (input.hasNextLine()) {
					String[] data = input.nextLine().split(", ");
					if (data.length == 6) {
						bookList.add(new Book(data[0], data[1], data[2], data[3], data[4], data[5]));
					}
				}
			} catch (Exception e) {
				displayAlert("Error", "Failed to read the file.");
			}
		}
	}

	// method to display an alert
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
