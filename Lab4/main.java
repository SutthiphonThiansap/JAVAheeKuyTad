import Lib.MyData;

public class main {

    public static void main(String[] args) {
        MyData x = new MyData();
        x.setDate(16,8,2006);
        System.out.println(x.toString());
        x.setMonth(20);
    }
}