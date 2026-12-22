package week3Workshop;

public class BeginnerCompetitor extends XXXCompetitor {

    public BeginnerCompetitor(int id, Name name, String country,
                              double s1, double s2, double s3) {

        super(id, name, "Beginner", country, s1, s2, s3);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 0.9;
    }
}