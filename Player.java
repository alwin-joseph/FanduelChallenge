package FanduelChallenge;

public record Player(int number, String name) {
 
    public Player {
        if (number < 0) {
            throw new IllegalArgumentException("Jersey number cannot be negative");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Player name cannot be blank");
        }
    }
 
    @Override
    public String toString() {
        return "#" + number + " " + name;
    }
}
