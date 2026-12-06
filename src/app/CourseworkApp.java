package app;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import lab1.Task1View;
import lab2.Task2View;
import lab3.Task3View;
import lab4.Task4View;

import java.util.ArrayList;

public class CourseworkApp {

    private final TabPane tabs = new TabPane();
    private int runCount = 1;

    public CourseworkApp() {
        ArrayList<Task> tasks = new ArrayList<Task>();
        tasks.add(new Task1View());
        tasks.add(new Task2View());
        tasks.add(new Task3View());
        tasks.add(new Task4View());

        for (int i = 0; i < tasks.size(); i++) {
            tabs.getTabs().add(createTab(tasks.get(i)));
        }
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
    }

    public BorderPane getView() {
        BorderPane root = new BorderPane();
        root.setCenter(tabs);
        return root;
    }

    // Табы
    private Tab createTab(Task task) {
        TextArea result = new TextArea();
        result.setEditable(false);
        result.setWrapText(true);
        VBox.setVgrow(result, Priority.ALWAYS);

        Button runButton = new Button("Выполнить");
        runButton.setOnAction(e -> {
            String text = task.execute();
            result.appendText("\n--- Выполнение " + runCount + " ---\n" + text + "\n");
            runCount++;
        });

        HBox buttons = new HBox(runButton);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        VBox content = new VBox(8);
        content.setPadding(new Insets(10));
        content.getChildren().add(task.createInputView());
        content.getChildren().add(buttons);
        content.getChildren().add(new Label("Результат (только для чтения):"));
        content.getChildren().add(result);

        Tab tab = new Tab(task.getName(), content);
        tab.setClosable(false);
        return tab;
    }
}
