interface Prototype{
    public PrototypeExample clone();
}
public class PrototypeExample implements Prototype {

    int id;
    String name;
    String place;

    public PrototypeExample(int id, String name, String place) {
        this.id = id;
        this.name = name;
        this.place = place;
    }

    @Override
    public PrototypeExample clone() {
        return new PrototypeExample(id, name, place);
    }

    @Override
    public String toString() {
        return "PrototypeExample{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", place='" + place + '\'' +
                '}';
    }

    public static void main(String[] args) {
        PrototypeExample prototypeExample = new PrototypeExample(1, "shubham", "patna");
        System.out.println(prototypeExample);
        PrototypeExample clone = prototypeExample.clone();
        System.out.println(clone);
    }

}
