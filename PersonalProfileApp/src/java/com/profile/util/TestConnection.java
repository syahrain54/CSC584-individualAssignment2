/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.profile.util;
import java.sql.Connection;
/**
 *
 * @author honor
 */
public class TestConnection {
    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }    
}
