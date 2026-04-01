package service;

import database.DBConnection;
import model.Evaluation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EvaluationService {

    public void addEvaluation(int alternativeId, int criterionId, double value) {
        try (Connection c = DBConnection.getConnection()) {

            String checkSql = "SELECT id FROM evaluations WHERE alternative_id=? AND criterion_id=?";
            PreparedStatement checkPs = c.prepareStatement(checkSql);
            checkPs.setInt(1, alternativeId);
            checkPs.setInt(2, criterionId);
            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                String updateSql = "UPDATE evaluations SET value=? WHERE alternative_id=? AND criterion_id=?";
                PreparedStatement updatePs = c.prepareStatement(updateSql);
                updatePs.setDouble(1, value);
                updatePs.setInt(2, alternativeId);
                updatePs.setInt(3, criterionId);
                updatePs.executeUpdate();
                System.out.println("Оцінка оновлена");
            } else {
                String insertSql = "INSERT INTO evaluations(alternative_id, criterion_id, value) VALUES (?, ?, ?)";
                PreparedStatement insertPs = c.prepareStatement(insertSql);
                insertPs.setInt(1, alternativeId);
                insertPs.setInt(2, criterionId);
                insertPs.setDouble(3, value);
                insertPs.executeUpdate();
                System.out.println("Оцінка додана");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Evaluation> getAll() {
        List<Evaluation> list = new ArrayList<>();

        try (Connection c = DBConnection.getConnection()) {
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM evaluations");

            while (rs.next()) {
                list.add(new Evaluation(
                        rs.getInt("alternative_id"),
                        rs.getInt("criterion_id"),
                        rs.getDouble("value")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}