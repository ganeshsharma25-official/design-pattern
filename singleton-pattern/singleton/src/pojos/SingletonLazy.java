package pojos;

public class SingletonLazy {

    private static SingletonLazy instance;

    private SingletonLazy() {
    }

    public static SingletonLazy getInstance() {
        if (instance == null) {
            instance = new SingletonLazy();
        }
        return instance;
    }

}

// thread unsafe..
// not recommended, make it thread safe
/*
 * it can be made thread safe by adding Synchronized method
 * 
 * bill pugh method
 * 
 * 
 */