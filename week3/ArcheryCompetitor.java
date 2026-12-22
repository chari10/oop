package week3Workshop;

public class ArcheryCompetitor extends Competitor {

    public ArcheryCompetitor(int id, String name) {
        super(id, name);
    }

    @Override
    public double getOverallScore() {
        return 85;
    }

    public void getArcheryDetails() {
        System.out.println("This competitor plays Archery.");
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Sport: Archery";
    }
}