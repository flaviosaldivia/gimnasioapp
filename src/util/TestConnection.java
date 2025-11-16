package util;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {
        try (Connection conn = DBUtil.getConnection()) {
            System.out.println("CONEXIÓN EXITOSA!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}