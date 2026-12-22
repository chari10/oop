package week3Workshop;

public class AdvancedCompetitor extends XXXCompetitor {

    public AdvancedCompetitor(int id, Name name, String country,
                              double s1, double s2, double s3) {

        super(id, name, "Advanced", country, s1, s2, s3);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 1.1;
    }

    public void extraTraining() {
        System.out.println("Advanced competitor is doing extra training.");
    }
}