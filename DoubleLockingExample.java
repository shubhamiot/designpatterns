public class DoubleLockingExample {

    private static DoubleLockingExample instance;
    private DoubleLockingExample(){

    }

    public static DoubleLockingExample getInstance(){
        if(instance == null){
            synchronized (DoubleLockingExample.class){
                if(instance == null){
                    instance = new DoubleLockingExample();
                }
            }
        }
        return instance;
    }

    public static void main(String[] args) {
        DoubleLockingExample instance1 = DoubleLockingExample.getInstance();
        System.out.println(instance1.hashCode());
    }
}
