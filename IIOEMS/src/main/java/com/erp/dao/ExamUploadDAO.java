package com.erp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.json.JSONArray;
import org.json.JSONObject;

import com.erp.util.DBConnection;

public class ExamUploadDAO {

    public static void uploadExam(String jsonData) {

        try (Connection con = DBConnection.getConnection()) {

            JSONObject obj = new JSONObject(jsonData);
            JSONObject exam = obj.getJSONObject("exam");

            // 🔹 Insert Exam
            PreparedStatement ps1 = con.prepareStatement(
                "INSERT INTO exams(exam_name, duration, start_time, end_time, total_marks) VALUES (?,?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );

            ps1.setString(1, exam.getString("exam_name"));
            ps1.setInt(2, exam.getInt("duration"));
            ps1.setString(3, exam.getString("start_time"));
            ps1.setString(4, exam.getString("end_time"));
            ps1.setInt(5, exam.getInt("total_marks"));

            ps1.executeUpdate();

            ResultSet rs = ps1.getGeneratedKeys();
            int examId = 0;
            if (rs.next()) {
				examId = rs.getInt(1);
			}

            // 🔹 Questions
            JSONArray questions = obj.getJSONArray("questions");

            for (int i = 0; i < questions.length(); i++) {

                JSONObject q = questions.getJSONObject(i);

                PreparedStatement ps2 = con.prepareStatement(
                    "INSERT INTO questions(exam_id, question_text, type, marks) VALUES (?, ?, 'MCQ', ?)",
                    Statement.RETURN_GENERATED_KEYS
                );

                ps2.setInt(1, examId);
                ps2.setString(2, q.getString("question_text"));
                ps2.setInt(3, q.getInt("marks"));

                ps2.executeUpdate();

                ResultSet rsQ = ps2.getGeneratedKeys();
                int questionId = 0;
                if (rsQ.next()) {
					questionId = rsQ.getInt(1);
				}

                // 🔹 Options
                JSONArray opts = q.getJSONArray("options");

                for (int j = 0; j < opts.length(); j++) {

                    JSONObject o = opts.getJSONObject(j);

                    PreparedStatement ps3 = con.prepareStatement(
                        "INSERT INTO options(question_id, option_text, is_correct) VALUES (?,?,?)"
                    );

                    ps3.setInt(1, questionId);
                    ps3.setString(2, o.getString("text"));
                    ps3.setBoolean(3, o.getBoolean("is_correct"));

                    ps3.executeUpdate();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}