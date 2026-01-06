import pojos.JudgeAnalytics;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        JudgeAnalytics instance1 = JudgeAnalytics.getJudgeAnalytics();
        JudgeAnalytics instance2 = JudgeAnalytics.getJudgeAnalytics();

        System.out.println(instance1);
        System.out.println(instance2);

    }
}
