import java.time.*;
public class time {
    public static void main(String[] args) {
        LocalTime time = LocalTime.now();
        LocalDate date = LocalDate.now();
        LocalDateTime dateTime = LocalDateTime.now();

        System.out.println("Time : " + time);
        System.out.println("Date : " + date);
        System.out.println("Date and Time : " + dateTime);
    }
}
