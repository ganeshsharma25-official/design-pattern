package pojos;

public class SingletonThreadsafe2 {

    private static volatile SingletonThreadsafe2 instance;

    private SingletonThreadsafe2() {

    }

    public static SingletonThreadsafe2 getInstance() {
        if (instance == null) {
            synchronized (SingletonThreadsafe2.class) {
                if (instance == null) {
                    instance = new SingletonThreadsafe2();
                }
            }
        }

        return instance;
    }

}
