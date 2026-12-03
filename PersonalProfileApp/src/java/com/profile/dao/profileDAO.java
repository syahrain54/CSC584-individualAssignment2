/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.profile.dao;
import com.profile.model.ProfileBean;
import com.profile.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author honor
 */
public class profileDAO {
     public boolean insertProfile(ProfileBean profile)
            throws SQLException {

        String sql = "INSERT INTO profile "
                + "(studentID, name, programme, email, "
                + "hobbies, introduction) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, profile.getStudentID());
            ps.setString(2, profile.getName());
            ps.setString(3, profile.getProgramme());
            ps.setString(4, profile.getEmail());
            ps.setString(5, profile.getHobbies());
            ps.setString(6, profile.getIntroduction());

            return ps.executeUpdate() > 0;
        }
    }
     public List<ProfileBean> getAllProfiles()
            throws SQLException {

        List<ProfileBean> profiles = new ArrayList<>();

        String sql = "SELECT * FROM profile";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                ProfileBean profile = new ProfileBean();

                profile.setStudentID(rs.getString("studentID"));
                profile.setName(rs.getString("name"));
                profile.setProgramme(rs.getString("programme"));
                profile.setEmail(rs.getString("email"));
                profile.setHobbies(rs.getString("hobbies"));
                profile.setIntroduction(rs.getString("introduction"));

                profiles.add(profile);
            }
        }

        return profiles;
    }
public List<ProfileBean> searchProfiles(String keyword)
            throws SQLException {

        List<ProfileBean> profiles = new ArrayList<>();

        String sql = "SELECT * FROM profile "
                + "WHERE studentID LIKE ? OR name LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ProfileBean profile = new ProfileBean();

                    profile.setStudentID(rs.getString("studentID"));
                    profile.setName(rs.getString("name"));
                    profile.setProgramme(rs.getString("programme"));
                    profile.setEmail(rs.getString("email"));
                    profile.setHobbies(rs.getString("hobbies"));
                    profile.setIntroduction(rs.getString("introduction"));

                    profiles.add(profile);
                }
            }
        }

        return profiles;
    } 
}
