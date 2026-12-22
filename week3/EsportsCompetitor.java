package week3Workshop;

public class EsportsCompetitor extends Competitor {

    public EsportsCompetitor(int id, String name) {
        super(id, name);
    }

    @Override
    public double getOverallScore() {
        return 90;
    }

    public String getGamePlayed() {
        return "Valorant";
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Sport: Esports";
    }
}