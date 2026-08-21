package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabasePopulateService {

    public static void main(String[] args) {
        String sqlFile = "../sql/populate_db.sql";

        try {
            String sql = Files.readString(Path.of(sqlFile));
            Connection connection = Database.getInstance().getConnection();

            try (Statement statement = connection.createStatement()) {
                for (String query : sql.split(";")) {
                    if (!query.trim().isEmpty()) {
                        statement.execute(query);
                    }
                }
            }
        } catch (IOException | SQLException e) {
            throw new RuntimeException("Failed to populate database", e);
        }
    }
}
