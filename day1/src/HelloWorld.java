import java.util.ArrayList;
import java.util.List;

public class HelloWorld {
    public static void main(String[] args){
        //System.out.println("Hello world!");
        int age = 25;
        ArrayList ages = new ArrayList();

        /***Manual boxing***/
        ages.add(new Integer(age));

        System.out.println("All ages "+ages);
        /***Out boxing**/
        Object objAge1 = ages.get(0);
        Integer wrapperObject = (Integer)objAge1;
        int age1 = wrapperObject.intValue();

        System.out.println("First age "+age1);

        /***Auto boxing**/
        age = 30;
        ages.add(age);
        System.out.println("Second age "+ages);

        /***Out boxing**/
        System.out.println("Second age "+ages.get(0));
        return;
    }
}
