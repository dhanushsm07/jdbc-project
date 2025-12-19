package dao;

import model.Applicant;
import util.DBConnection;

import java.sql.*;

public class ApplicantDAO {

    public void addApllicant(Applicant applicant) throws SQLException {
        String sql = "INSERT INTO internship_applications (name,email,experience,resume) " +
                "VALUES(?,?,?,?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

                ps.setString(1, applicant.getName());
                ps.setString(2, applicant.getEmail());
                ps.setString(3, applicant.getBackground_experience());
                ps.setString(4, applicant.getResume());

                ps.executeUpdate();

            ResultSet resultSet = ps.getGeneratedKeys();

            if(resultSet.next()){
                System.out.println("Applicant added with ID: " + resultSet.getInt(1));
            }

        }
    }

    public void getAllApplicants() throws SQLException {

        String sql = "SELECT * FROM internship_applications";

        try (Connection con = DBConnection.getConnection();
             Statement statement = con.createStatement();
             ResultSet rs = statement.executeQuery(sql);) {

            System.out.println("\nID | Name | Email | Experience | Resume");
            System.out.println("------------------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("email") + " | " +
                                rs.getString("experience") + " | " +
                                rs.getString("resume")
                );
            }
        }
    }

    public boolean updateApplicant(int id, Applicant applicant) throws SQLException {
        String sql = "UPDATE internship_applications " +
                "SET name = ?, email = ?, experience = ?, resume = ? " +
                "WHERE id = ?";

        try(Connection connection = DBConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, applicant.getName());
            preparedStatement.setString(2, applicant.getEmail());
            preparedStatement.setString(3, applicant.getBackground_experience());
            preparedStatement.setString(4, applicant.getResume());

            preparedStatement.setInt(5, id);

            return preparedStatement.executeUpdate() > 0;
        }
    }

    public boolean deleteApplicant(int id) throws SQLException{
        String sql = "DELETE FROM internship_applications WHERE id=?";

        try(Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    public Applicant getApplicantById(int id) throws SQLException {

        String sql = "SELECT * FROM internship_applications WHERE id = ?";

        try(Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)){

            ps.setInt(1, id);

            ResultSet resultSet = ps.executeQuery();

            if(resultSet.next()){
                Applicant applicant = new Applicant();

                applicant.setId(resultSet.getInt("id"));
                applicant.setName(resultSet.getString("name"));
                applicant.setEmail(resultSet.getString("email"));
                applicant.setBackground_experience(resultSet.getString("experience"));
                applicant.setResume(resultSet.getString("resume"));

                return applicant;

            }
        }
        return null;
    }
}
