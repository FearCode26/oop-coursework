package lab1;

// Полёт
public class FlyStrategy implements MoveStrategy {

    @Override
    public String move() {
        return "Герой летит.";
    }
}
