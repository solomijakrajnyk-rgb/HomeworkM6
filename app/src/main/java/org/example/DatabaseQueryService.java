package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueryService {

    private final Connection connection;

    public DatabaseQueryService() {
        this.connection = Database.getInstance().getConnection();
    }

    public List<LongestProject> findLongestProject() {
        String sql = readSqlFile("../sql/find_longest_project.sql");
        List<LongestProject> result = new ArrayList<>();

        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String name = rs.getString("NAME");
                int monthCount = rs.getInt("MONTH_COUNT");

                result.add(new LongestProject(name, monthCount));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute findLongestProject query", e);
        }

        return result;
    }

    public List<MaxProjectCountClient> findMaxProjectsClient() {
        String sql = readSqlFile("../sql/find_max_projects_client.sql");
        List<MaxProjectCountClient> result = new ArrayList<>();

        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String name = rs.getString("NAME");
                int projectCount = rs.getInt("PROJECT_COUNT");

                result.add(new MaxProjectCountClient(name, projectCount));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute findMaxProjectsClient query", e);
        }

        return result;
    }

    public List<MaxSalaryWorker> findMaxSalaryWorker() {
        String sql = readSqlFile("../sql/find_max_salary_worker.sql");
        List<MaxSalaryWorker> result = new ArrayList<>();

        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String name = rs.getString("NAME");
                int salary = rs.getInt("SALARY");

                result.add(new MaxSalaryWorker(name, salary));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute findMaxSalaryWorker query", e);
        }

        return result;
    }

    public List<YoungestEldestWorker> findYoungestEldestWorkers() {
        String sql = readSqlFile("../sql/find_youngest_eldest_workers.sql");
        List<YoungestEldestWorker> result = new ArrayList<>();

        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String type = rs.getString("TYPE");
                String name = rs.getString("NAME");
                LocalDate birthday = LocalDate.parse(rs.getString("BIRTHDAY"));

                result.add(new YoungestEldestWorker(type, name, birthday));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute findYoungestEldestWorkers query", e);
        }

        return result;
    }

    public List<ProjectPrice> printProjectPrices() {
        String sql = readSqlFile("../sql/print_project_prices.sql");
        List<ProjectPrice> result = new ArrayList<>();

        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String name = rs.getString("NAME");
                long price = rs.getLong("PRICE");

                result.add(new ProjectPrice(name, price));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to execute printProjectPrices query", e);
        }

        return result;
    }

    private String readSqlFile(String filePath) {
        try {
            return Files.readString(Path.of(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read SQL file: " + filePath, e);
        }
    }
}







