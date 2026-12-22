package week3Workshop;

import java.util.ArrayList;

public class CastingMain {

    public static void main(String[] args) {

        // Question 9: Upcasting

        System.out.println("QUESTION 9");

        Competitor c1 = new ArcheryCompetitor(101, "John");

        System.out.println("Score: " + c1.getOverallScore());

        // Cannot call directly:
        // c1.getArcheryDetails();


        // Question 10: ArrayList and Polymorphism

        System.out.println("\nQUESTION 10");

        Competitor c2 = new ArcheryCompetitor(102, "Alex");

        Competitor c3 = new EsportsCompetitor(103, "David");

        Competitor c4 = new ShootingCompetitor(104, "Sam");

        ArrayList<Competitor> competitors = new ArrayList<>();

        competitors.add(c2);
        competitors.add(c3);
        competitors.add(c4);

        for (Competitor c : competitors) {

            System.out.println(c.getFullDetails());
        }


     // Question 11: Downcasting

        System.out.println("\nQUESTION 11");

        XXXCompetitor c5 = new AdvancedCompetitor(
                105, new Name("Mike", "Smith"),
                "Nepal", 90, 95, 100
        );

        if (c5 instanceof AdvancedCompetitor) {

            AdvancedCompetitor a =
                    (AdvancedCompetitor) c5;

            a.extraTraining();
        }


        // Question 12: instanceof

        System.out.println("\nQUESTION 12");

        for (Competitor c : competitors) {

            if (c instanceof ArcheryCompetitor) {

                ((ArcheryCompetitor) c).getArcheryDetails();

            } else if (c instanceof EsportsCompetitor) {

                System.out.println(
                        ((EsportsCompetitor) c).getGamePlayed()
                );

            } else if (c instanceof ShootingCompetitor) {

                ((ShootingCompetitor) c).shootingDetails();
            }
        }


        // Question 13: Safe Downcasting

        System.out.println("\nQUESTION 13");

        Competitor esports = new EsportsCompetitor(106, "Tom");

        if (esports instanceof EsportsCompetitor) {

            EsportsCompetitor e =
                    (EsportsCompetitor) esports;

            System.out.println("Game Played: " + e.getGamePlayed());
        }


        // Question 14: ClassCastException

        System.out.println("\nQUESTION 14");

        Competitor archery = new ArcheryCompetitor(107, "James");

        try {

            EsportsCompetitor e =
                    (EsportsCompetitor) archery;

            System.out.println(e.getGamePlayed());

        } catch (ClassCastException ex) {

            System.out.println("Invalid Downcasting!");
            System.out.println("Cannot convert ArcheryCompetitor into EsportsCompetitor.");
        }
    }
}