import java.util.Scanner;

public class Main {
    public static String rice[] = { "White Rice", "Tomato Rice", "Lemon Rice", "Ghee Rice" };
    public static String wheat[] = { "Chapatti", "Puri" };
    public static String maitha[] = { "Parotta", "Naan" };
    public static int rice_prize[] = { 80, 40, 40, 50 };
    public static int wheat_prize[] = { 30, 25 }; 
    public static int maitha_prize[] = { 50, 60 }; 

    static void rice(String rice[], int size_rice) {
        System.out.println("\n\nRice Items:");
        for (int i = 0; i < size_rice; i++) {
            System.out.println(i + 1 + ". " + rice[i]);
        }
    }

    static void wheat(String wheat[], int size_wheat1) {
        System.out.println("\n\nWheat Items:");
        for (int i = 0; i < size_wheat1; i++) {
            System.out.println(i + 1 + ". " + wheat[i]);
        }
    }

    static void maitha(String maitha[], int size_maitha1) {
        System.out.println("\n\nMaitha Items:");
        for (int i = 0; i < size_maitha1; i++) {
            System.out.println(i + 1 + ". " + maitha[i]);
        }
    }

    static void get_Rice(String rice[], int size_rice, int rice_prize[]) {
        System.out.println("**** RICE ITEMS ****");
        for (int i = 0; i < size_rice; i++) {
            System.out.println(i + 1 + ". " + rice[i] + " --> " + rice_prize[i] + " Rs");
        }
    }

    static void get_Wheat(String wheat[], int size_wheat1, int wheat_prize[]) {
        System.out.println("**** WHEAT ITEMS ****");
        for (int i = 0; i < size_wheat1; i++) {
            System.out.println(i + 1 + ". " + wheat[i] + " --> " + wheat_prize[i] + " Rs");
        }
    }

    static void get_Maitha(String maitha[], int size_maitha1, int maitha_prize[]) {
        System.out.println("**** MAITHA ITEMS ****");
        for (int i = 0; i < size_maitha1; i++) {
            System.out.println(i + 1 + ". " + maitha[i] + " --> " + maitha_prize[i] + " Rs");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n\n\n-------------------- HOTEL NAME --------------------------");
        System.out.println("------------------------------------- Phone No: 123456789");
        System.out.println("--------------------- MENU -------------------------------");

        rice(rice, rice.length);
        wheat(wheat, wheat.length);
        maitha(maitha, maitha.length);

        System.out.println("\n\n");
        System.out.print("PLEASE SELECT AN ITEM (Rice, Wheat, Maitha): ");
        String input1 = sc.nextLine();

        switch (input1) {
            case "Rice":
                get_Rice(rice, rice.length, rice_prize);
                break;
            case "Wheat":
                get_Wheat(wheat, wheat.length, wheat_prize);
                break;
            case "Maitha":
                get_Maitha(maitha, maitha.length, maitha_prize);
                break;
            default:
                System.out.println("Invalid selection. Please choose between Rice, Wheat, or Maitha.");
                break;
        }

        sc.close(); 
    }
}
