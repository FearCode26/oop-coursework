package lab1;

// Пешком
public class WalkStrategy implements MoveStrategy {

    @Override
    public String move() {
        return "Герой идёт пешком.";
    }
}
