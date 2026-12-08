public class Task5_EmployeePerformanceRanking {
    public static void findSecondHighest(int[] scores) {
        if (scores == null || scores.length < 2) {
            System.out.println("Second distinct highest score does not exist.");
            return;
        }

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int score : scores) {
            if (score > highest) {
                secondHighest = highest;
                highest = score;
            } else if (score > secondHighest && score < highest) {
                secondHighest = score;
            }
        }

        if (secondHighest == Integer.MIN_VALUE) {
            System.out.println("Second distinct highest score does not exist.");
        } else {
            System.out.println("Second Highest Score: " + secondHighest);
        }
    }

    public static void main(String[] args) {
        int[] scores = {85, 92, 75, 92, 88, 85, 70};
        findSecondHighest(scores);
    }
}
