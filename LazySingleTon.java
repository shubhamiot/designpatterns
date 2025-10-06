public class LazySingleTon {


    private static LazySingleTon instance;
    private LazySingleTon(){

    }

    public static LazySingleTon getInstance(){
        if(instance == null){
            instance = new LazySingleTon();
        }
        return instance;
    }

    public static void main(String[] args) {

        LazySingleTon instance1 = LazySingleTon.getInstance();
        System.out.println(instance1);
    }
}
