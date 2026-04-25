package com.erp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.erp.util.DBConnection;

public class ExamDAO {

    // 🔹 Get questions + options
    public static List<Map<String, Object>> getQuestions(int examId) {

        List<Map<String, Object>> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT q.question_id, q.question_text, o.option_id, o.option_text, o.is_correct " +
                         "FROM questions q " +
                         "LEFT JOIN options o ON q.question_id=o.question_id " +
                         "WHERE q.exam_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, examId);

            ResultSet rs = ps.executeQuery();

            Map<Integer, Map<String, Object>> map = new HashMap<>();

            while (rs.next()) {

                int qid = rs.getInt("question_id");

                map.putIfAbsent(qid, new HashMap<>());
                Map<String, Object> q = map.get(qid);

                q.put("id", qid);
                q.put("text", rs.getString("question_text"));

                List<Map<String, Object>> options =
                        (List<Map<String, Object>>) q.getOrDefault("options", new ArrayList<>());

                Map<String, Object> opt = new HashMap<>();
                opt.put("id", rs.getInt("option_id"));
                opt.put("text", rs.getString("option_text"));
                opt.put("correct", rs.getBoolean("is_correct"));

                options.add(opt);
                q.put("options", options);
            }

            list.addAll(map.values());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔹 Get user_id
    public static int getUserId(String email) throws Exception {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT user_id FROM users WHERE email=?");
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
				return rs.getInt("user_id");
			}
        }
        return -1;
    }

    // 🔹 Check if already attempted
    public static boolean hasAttempted(int userId, int examId) {

        boolean exists = false;

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "SELECT 1 FROM exam_attempts WHERE user_id=? AND exam_id=?"
            );

            ps.setInt(1, userId);
            ps.setInt(2, examId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                exists = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exists;
    }

    // 🔹 Create exam attempt
    public static int createAttempt(int userId, int examId) {

        int attemptId = -1;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO exam_attempts(user_id, exam_id) VALUES (?,?)";

            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, userId);
            ps.setInt(2, examId);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                attemptId = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return attemptId;
    }

    // 🔹 Save answers
    public static void saveAnswer(int attemptId, int questionId, int optionId) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO answers(attempt_id, question_id, selected_option) VALUES (?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, attemptId);
            ps.setInt(2, questionId);
            ps.setInt(3, optionId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 Calculate score
    public static int calculateScore(int attemptId) {

        int score = 0;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT COUNT(*) AS total " +
                         "FROM answers a " +
                         "JOIN options o ON a.selected_option=o.option_id " +
                         "WHERE a.attempt_id=? AND o.is_correct=TRUE";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, attemptId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                score = rs.getInt("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return score;
    }

    // 🔹 Finish attempt
    public static void submitAttempt(int attemptId) {

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "UPDATE exam_attempts SET status='SUBMITTED', end_time=NOW() WHERE attempt_id=?"
            );

            ps.setInt(1, attemptId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 Audit Log
    public static void logAction(int userId, String action, String ip, String agent) {

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO audit_logs(user_id, action, ip_address, user_agent) VALUES (?,?,?,?)"
            );

            ps.setInt(1, userId);
            ps.setString(2, action);
            ps.setString(3, ip);
            ps.setString(4, agent);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}