package com.example.sfapp.db;

import java.sql.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.io.File;

public class Database {
    private static final String DB_FILE = "app.db";
    private static final String JDBC_URL = "jdbc:sqlite:" + DB_FILE;

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL);
    }

    public static void init() {
        boolean newDb = !new File(DB_FILE).exists();  // check if DB file already exists

        try (Connection conn = getConnection()) {
            try (Statement st = conn.createStatement()) {
                st.execute("PRAGMA foreign_keys = ON");
            }

            // Only create schema + seed data if the DB is new
            if (newDb) {
                runSQL(conn, readResource("/db/schema.sql"));
                runSQL(conn, readResource("/db/seed.sql"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void runSQL(Connection conn, String sql) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    private static String readResource(String path) throws IOException {
        try (InputStream in = Database.class.getResourceAsStream(path)) {
            if (in == null) throw new FileNotFoundException("Resource not found: " + path);
            byte[] bytes = in.readAllBytes();
            return new String(bytes, StandardCharsets.UTF_8);
        }
    }
}
