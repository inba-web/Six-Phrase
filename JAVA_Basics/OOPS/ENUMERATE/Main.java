package OOPS.ENUMERATE;

import OOPS.ENUMERATE.EnumExample.Day;
import OOPS.ENUMERATE.*;

public class Main {

    public static void main(String[] args) {

        // Day month = Day.MAY;

        // System.out.println("This Month Is: " + month);

        // switch (month) {
        //     case MAY:
        //         System.out.println("It's holiday month");
        //         break;
        //     case JUNE:
        //         System.out.println("It's reopen ");
        //         break;
        //     default:
        //         System.out.println("It's a working.");
        // }

        Person p1 = Person.JOHN;
        Person p2 = Person.RAM;

        System.out.println(p1.getAge());
        System.out.println(p1.age);

        System.out.println(p2.age);
        System.out.println(p2.city);
}
}