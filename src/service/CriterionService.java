package service;

import database.DBConnection;
import model.Criterion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CriterionService {

    public void addCriterion(String name, String type, double weight, String description) {
        try (Connection c = DBConnection.getConnection()) {
            String sql = "INSERT INTO criteria(name, type, weight, description) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, type);
            ps.setDouble(3, weight);
            ps.setString(4, description);
            ps.executeUpdate();
            System.out.println("Критерій додано");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Criterion> getAll() {
        List<Criterion> list = new ArrayList<>();

        try (Connection c = DBConnection.getConnection()) {
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM criteria");

            while (rs.next()) {
                list.add(new Criterion(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getDouble("weight"),
                        rs.getString("description")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updateCriterion(int id, String name, String type, double weight, String description) {
        try (Connection c = DBConnection.getConnection()) {
            String sql = "UPDATE criteria SET name=?, type=?, weight=?, description=? WHERE id=?";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, type);
            ps.setDouble(3, weight);
            ps.setString(4, description);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Критерій оновлено");
            } else {
                System.out.println("Критерій з таким ID не знайдено");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}