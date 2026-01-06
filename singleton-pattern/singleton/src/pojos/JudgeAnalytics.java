package pojos;

public class JudgeAnalytics {

    private static final JudgeAnalytics instance = new JudgeAnalytics();

    private JudgeAnalytics() {

    }

    public static JudgeAnalytics getJudgeAnalytics() {
        return instance;
    }

}
