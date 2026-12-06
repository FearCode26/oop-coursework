package lab2;

import app.Task;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class Task2View implements Task {

    private final MethodInvoker invoker = new MethodInvoker();

    public String getName() {
        return "Задание 2. Вызов методов по аннотации @RunCount";
    }

    public Node createInputView() {
        VBox box = new VBox(8);
        box.setPadding(new Insets(10));
        box.getChildren().add(new Label(
                "Вызываются защищённые и приватные методы столько раз, сколько указано в @RunCount."));
        box.getChildren().add(new Label("Ввод данных не нужен — нажмите «Выполнить»."));
        return box;
    }

    public String execute() {
        return "Результаты вызовов:\n"
                + String.join("\n", invoker.invokeAnnotatedMethods(new DemoClass()));
    }
}
