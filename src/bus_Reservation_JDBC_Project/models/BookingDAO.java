package bus_Reservation_JDBC_Project.models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class BookingDAO {
    public int getBookedCount(int busNo, Date date) throws SQLException{
        String query="select count(passenger_name) from booking where bus_no=? and travel_date=? ";
        Connection con = DbConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query);
        java.sql.Date sqldate=new java.sql.Date(date.getTime());
        ps.setInt(1,busNo);
        ps.setDate(2,sqldate);
        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1);
    }

    public void addBooking(Booking booking) throws SQLException{
        String query="insert into booking values (?,?,?)";
        Connection con = DbConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1,booking.passengerName);
        ps.setInt(2,booking.busNo);
        java.sql.Date sqldate = new java.sql.Date(booking.date.getTime());
        ps.setDate(3,sqldate);

        ps.executeUpdate();

    }

}
