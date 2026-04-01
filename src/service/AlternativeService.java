package service;

import database.DBConnection;
import model.Alternative;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlternativeService {

    public void addAlternative(String name, String description) {
        try (Connection c = DBConnection.getConnection()) {
            String sql = "INSERT INTO alternatives(name, description) VALUES (?, ?)";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, description);
            ps.executeUpdate();
            System.out.println("Альтернатива додана");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Alternative> getAll() {
        List<Alternative> list = new ArrayList<>();

        try (Connection c = DBConnection.getConnection()) {
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM alternatives");

            while (rs.next()) {
                list.add(new Alternative(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updateAlternative(int id, String name, String description) {
        try (Connection c = DBConnection.getConnection()) {
            String sql = "UPDATE alternatives SET name=?, description=? WHERE id=?";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, description);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Альтернатива оновлена");
            } else {
                System.out.println("Альтернативу з таким ID не знайдено");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}