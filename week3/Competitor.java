package week3Workshop;

public class Competitor {

    protected int id;
    protected String name;

    public Competitor(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public double getOverallScore() {
        return 50;
    }

    public String getFullDetails() {
        return "ID: " + id + ", Name: " + name;
    }
}