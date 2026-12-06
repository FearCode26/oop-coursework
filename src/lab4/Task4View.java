package lab4;

import app.Task;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class Task4View implements Task {

    private final CheckBox check1 = new CheckBox("1. Среднее значение списка целых чисел");
    private final CheckBox check2 = new CheckBox("2. Строки в верхний регистр с _new_");
    private final CheckBox check3 = new CheckBox("3. Квадраты уникальных элементов");
    private final CheckBox check4 = new CheckBox("4. Последний элемент коллекции");
    private final CheckBox check5 = new CheckBox("5. Сумма чётных чисел массива");
    private final CheckBox check6 = new CheckBox("6. Список строк в Map");

    private final TextArea numbers = new TextArea("1\n2\n3\n3\n4\n5");
    private final TextArea strings = new TextArea("car\naircraft\nboat");

    public Task4View() {
        check1.setSelected(true);

        numbers.setPrefRowCount(6);
        strings.setPrefRowCount(3);
    }

    public String getName() {
        return "Задание 4. Методы Stream API";
    }

    public Node createInputView() {
        VBox box = new VBox(6);
        box.setPadding(new Insets(10));
        box.getChildren().add(new Label("Отметьте нужные методы:"));
        box.getChildren().add(check1);
        box.getChildren().add(check2);
        box.getChildren().add(check3);
        box.getChildren().add(check4);
        box.getChildren().add(check5);
        box.getChildren().add(check6);

        VBox numbersBox = new VBox(4);
        numbersBox.getChildren().add(new Label("Целые числа (одно на строку):"));
        numbersBox.getChildren().add(numbers);

        VBox stringsBox = new VBox(4);
        stringsBox.getChildren().add(new Label("Строки (одна на строку):"));
        stringsBox.getChildren().add(strings);

        HBox dataRow = new HBox(10);
        dataRow.getChildren().addAll(numbersBox, stringsBox);
        HBox.setHgrow(numbersBox, Priority.ALWAYS);
        HBox.setHgrow(stringsBox, Priority.ALWAYS);
        box.getChildren().add(dataRow);
        return box;
    }

    public String execute() {
        StringBuilder result = new StringBuilder();

        try {
            if (check1.isSelected()) {
                result.append("Среднее: ").append(StreamMethods.average(getNumbers())).append("\n");
            }
            if (check2.isSelected()) {
                result.append("С префиксом: ")
                        .append(StreamMethods.upperCaseWithPrefix(getStrings())).append("\n");
            }
            if (check3.isSelected()) {
                result.append("Квадраты уникальных: ")
                        .append(StreamMethods.squaresOfUnique(getNumbers())).append("\n");
            }
            if (check4.isSelected()) {
                result.append("Последний элемент: ")
                        .append(StreamMethods.lastElement(getStrings())).append("\n");
            }
            if (check5.isSelected()) {
                int[] array = new int[getNumbers().size()];
                for (int i = 0; i < array.length; i++) {
                    array[i] = getNumbers().get(i);
                }
                result.append("Сумма чётных: ").append(StreamMethods.sumEven(array)).append("\n");
            }
            if (check6.isSelected()) {
                result.append("Map: ").append(StreamMethods.stringsToMap(getStrings())).append("\n");
            }
        } catch (Exception e) {
            return "Ошибка: " + e.getMessage();
        }

        if (result.length() == 0) {
            return "Выберите хотя бы один метод.";
        }
        return result.toString();
    }

    // числа по одному на строку
    private List<Integer> getNumbers() {
        List<Integer> list = new ArrayList<Integer>();
        String[] lines = numbers.getText().split("\n");
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                list.add(Integer.parseInt(line.trim()));
            }
        }
        return list;
    }

    // строки по одной на строку
    private List<String> getStrings() {
        List<String> list = new ArrayList<String>();
        String[] lines = strings.getText().split("\n");
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                list.add(line.trim());
            }
        }
        return list;
    }
}
