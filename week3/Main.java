package week3Workshop;

public class Main {

    public static void main(String[] args) {

        Name n1 = new Name("Hanish ", "kafle");

        XXXCompetitor c1 = new XXXCompetitor(
                101, n1, "Beginner", "Nepal",
                80, 90, 85
        );

        System.out.println("Question 1 & 2");

        System.out.println(c1.getFullDetails());

        c1.setCountry("India");

        System.out.println("\nUpdated Country: " + c1.getCountry());


        // Question 3

        System.out.println("\nQuestion 3");

        Name n2 = new Name("David", "messi");

        System.out.println(n2);


        // Question 4 & 5

        System.out.println("\nQuestion 4 & 5");

        XXXCompetitor c2 = new BeginnerCompetitor(
                102, new Name("cr7", "thiago"),
                "Nepal", 70, 80, 90
        );

        XXXCompetitor c3 = new IntermediateCompetitor(
                103, new Name("Sam", "Lee"),
                "India", 80, 85, 90
        );

        XXXCompetitor c4 = new AdvancedCompetitor(
                104, new Name("Mike", "Smith"),
                "Nepal", 90, 95, 100
        );

        System.out.println("Beginner: " + c2.getOverallScore());
        System.out.println("Intermediate: " + c3.getOverallScore());
        System.out.println("Advanced: " + c4.getOverallScore());


        // Question 5: Method Overloading

        System.out.println("\nMethod Overloading");

        System.out.println("Average: " +
                c1.getOverallScore(80, 90, 85));

        System.out.println("Weighted Average: " +
                c1.getOverallScore(80, 90, 85, "Advanced"));


        // Question 6

        System.out.println("\nQuestion 6");

        System.out.println("Competitor ID: " + c1.getCompetitorID());

        // c1.competitorID = 200;
        // Compilation error because competitorID is final.


        // Question 7

        System.out.println("\nQuestion 7");

        CompetitionRules rules = new CompetitionRules();

        rules.displayRules();


        // Question 8: Upcasting

        System.out.println("\nQuestion 8");

        XXXCompetitor c5 = new AdvancedCompetitor(
                105, new Name("Tom", "Wilson"),
                "Nepal", 90, 95, 100
        );

        System.out.println(c5.getOverallScore());


        // Question 11: Downcasting

        System.out.println("\nQuestion 11");

        if (c5 instanceof AdvancedCompetitor) {

            AdvancedCompetitor advanced =
                    (AdvancedCompetitor) c5;

            advanced.extraTraining();
        }
    }
}