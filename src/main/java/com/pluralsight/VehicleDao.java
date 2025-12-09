package com.pluralsight;

import com.dealership.models.Vehicle;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class VehicleDao {

    private String url;
    private String user;
    private String password;

    public VehicleDao(Properties props) {
        this.url = props.getProperty("db.url");
        this.user = props.getProperty("db.user");
        this.password = props.getProperty("db.password");
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public List<Vehicle> getAll() {
        List<Vehicle> list = new ArrayList<>();

        String sql = "SELECT * FROM vehicles";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Vehicle v = new Vehicle(
                        rs.getInt("vehicle_id"),
                        rs.getString("make"),
                        rs.getString("model"),
                        rs.getInt("year"),
                        rs.getDouble("price"),
                        rs.getString("color"),
                        rs.getInt("mileage"),
                        rs.getBoolean("sold")
                );
                list.add(v);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void add(Vehicle v) {
        String sql = "INSERT INTO vehicles (make, model, year, price, color, mileage) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, v.getMake());
            stmt.setString(2, v.getModel());
            stmt.setInt(3, v.getYear());
            stmt.setDouble(4, v.getPrice());
            stmt.setString(5, v.getColor());
            stmt.setInt(6, v.getMileage());

            stmt.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
}