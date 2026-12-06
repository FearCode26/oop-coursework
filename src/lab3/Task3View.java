package lab3;

import app.Task;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Task3View implements Task {

    private final TextField dictPath = new TextField();
    private final TextField textPath = new TextField();
    private final TextArea text = new TextArea();
    private final Translator translator = new Translator();

    public Task3View() {
        dictPath.setEditable(false);
        textPath.setEditable(false);
        text.setPrefRowCount(3);
        text.setWrapText(true);
    }

    public String getName() {
        return "Задание 3. Переводчик";
    }

    public Node createInputView() {
        Button dictButton = new Button("Выбрать файл...");
        dictButton.setOnAction(e -> chooseFile(dictPath, dictButton, "Выбор словаря", false));

        Button textButton = new Button("Выбрать файл...");
        textButton.setOnAction(e -> chooseFile(textPath, textButton, "Выбор текста", true));

        HBox dictRow = new HBox(10);
        dictRow.getChildren().addAll(new Label("Словарь:"), dictPath, dictButton);

        HBox textRow = new HBox(10);
        textRow.getChildren().addAll(new Label("Файл текста:"), textPath, textButton);

        VBox box = new VBox(8);
        box.setPadding(new Insets(10));
        box.getChildren().add(dictRow);
        box.getChildren().add(textRow);
        box.getChildren().add(new Label("Текст для перевода (можно ввести вручную):"));
        box.getChildren().add(text);
        return box;
    }

    // Выбрать файл, для текста сразу прочитать его содержимое
    private void chooseFile(TextField field, Button button, String title, boolean loadText) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle(title);
        File dataDir = new File("data");
        if (dataDir.isDirectory()) {
            chooser.setInitialDirectory(dataDir);
        }

        File file = chooser.showOpenDialog(button.getScene().getWindow());
        if (file == null) {
            return;
        }

        field.setText(file.getAbsolutePath());
        if (loadText) {
            try {
                text.setText(String.join("\n", Files.readAllLines(file.toPath())));
            } catch (IOException e) {
                new Alert(Alert.AlertType.ERROR, "Не удалось прочитать файл: " + e.getMessage())
                        .showAndWait();
            }
        }
    }

    public String execute() {
        if (dictPath.getText().isEmpty()) {
            return "Сначала выберите файл словаря.";
        }

        try {
            translator.loadDictionary(dictPath.getText());
            return "Результат перевода:\n" + translator.translate(text.getText());
        } catch (FileReadException | InvalidFileFormatException e) {
            return "Ошибка: " + e.getMessage();
        }
    }
}
