package pojos;

public class SingletonThreadsafe1 {
    private static SingletonThreadsafe1 instance;

    private SingletonThreadsafe1() {

    }

    public static synchronized SingletonThreadsafe1 getInstance() {
        if (instance == null) {

            instance = new SingletonThreadsafe1();

        }

        return instance;
    }
}

// inefficient every getInstance method call is synchronied even after the
// object creation..
// might make application slow down substantially
