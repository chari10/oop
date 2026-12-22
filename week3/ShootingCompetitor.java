package week3Workshop;

public class ShootingCompetitor extends Competitor {

    public ShootingCompetitor(int id, String name) {
        super(id, name);
    }

    @Override
    public double getOverallScore() {
        return 95;
    }

    public void shootingDetails() {
        System.out.println("This competitor participates in shooting.");
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Sport: Shooting";
    }
}