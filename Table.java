package two;

public class Table {
    private int number;
    private boolean occupied;

    public Table(int number) {
        this.number = number;
        this.occupied = false;
    }

    public int getNumber() { return number; }
    public boolean isOccupied() { return occupied; }
    public void seat() { occupied = true; }
    public void free() { occupied = false; }
}
