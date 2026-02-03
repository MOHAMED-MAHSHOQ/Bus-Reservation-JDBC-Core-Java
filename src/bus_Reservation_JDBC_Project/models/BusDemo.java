package bus_Reservation_JDBC_Project.models;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class BusDemo {
    public static void main(String[] args) throws SQLException {

        BusDAO busdao = new BusDAO();
        busdao.displayBusInfo();



        int userOpt=1;
        Scanner sc = new Scanner(System.in);


        while(userOpt==1){
            System.out.println("Enter 1 to Book and 2 to Exit");
            userOpt=sc.nextInt();
            if(userOpt==1) {
                Booking booking = new Booking();
                if(booking.isAvailable()){
                   BookingDAO bookingdao = new BookingDAO();
                   bookingdao.addBooking(booking);
                    System.out.println("Your Booking is Confirmed ");
                }
                else {
                    System.out.println("Sorry. Bus is full. Try another Bus or Date");
                }
            }
        }
    }
}
