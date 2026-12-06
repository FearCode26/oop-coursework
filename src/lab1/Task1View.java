package lab1;

import app.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class Task1View implements Task {

    private final Hero hero = new Hero(new WalkStrategy());
    private final ComboBox<String> strategy = new ComboBox<String>();

    public Task1View() {
        strategy.getItems().add("Пешком");
        strategy.getItems().add("Верхом на лошади");
        strategy.getItems().add("Полёт");
        strategy.getSelectionModel().select(0);
    }

    public String getName() {
        return "Задание 1. Стратегия перемещения героя";
    }

    public Node createInputView() {
        HBox box = new HBox(10);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(10));
        box.getChildren().add(new Label("Способ перемещения:"));
        box.getChildren().add(strategy);
        return box;
    }

    public String execute() {
        switch (strategy.getSelectionModel().getSelectedIndex()) {
            case 1 -> hero.setMoveStrategy(new HorseRideStrategy());
            case 2 -> hero.setMoveStrategy(new FlyStrategy());
            default -> hero.setMoveStrategy(new WalkStrategy());
        }

        return "Выбран способ: " + strategy.getValue() + "\n" + hero.move();
    }
}
