public class SingleSynchronizedExample {

    private static SingleSynchronizedExample instance;
    private SingleSynchronizedExample(){
    }

    public static synchronized SingleSynchronizedExample getInstance(){
        if(instance == null)
        {
            instance = new SingleSynchronizedExample();
        }
        return instance;
    }

    public static void main(String[] args) {
        SingleSynchronizedExample instance1 = getInstance();
        System.out.println(instance1);
    }
}
