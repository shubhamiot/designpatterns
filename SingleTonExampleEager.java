public class SingleTonExampleEager {

    public static SingleTonExampleEager s = new SingleTonExampleEager();
    private SingleTonExampleEager(){

    }

    public static SingleTonExampleEager getInstance(){
        return s;
    }

    public static void main(String[] args) {
        SingleTonExampleEager instance = SingleTonExampleEager.getInstance();
        System.out.println(instance.hashCode());
    }
}
