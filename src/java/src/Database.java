import java.sql.*;
import java.nio.file.*;

public class Database {
    private static final Path DB_PATH = Path.of("../../db/quality_control.db");


    public static Connection connect() throws SQLException{
        if (!Files.isRegularFile(DB_PATH)) {
            throw new SQLException("Файл базы данных не найден: " + DB_PATH.toAbsolutePath());
        }
        
        Connection connection = DriverManager.getConnection("jdbc:sqlite:" + DB_PATH.toAbsolutePath());

        try (Statement statement = connection.createStatement()){
           statement.execute("pragma foreign_keys = on");
        } catch (SQLException e) {
            connection.close();
            throw e;
        }


        return connection;
    }

    public static void main(String[] args) throws SQLException {
        String sql = "select count(*) from blister";

        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)){

            System.out.println("Подключение к SQLite успешно");

            if (result.next()) {
                System.out.println("Количество блистеров: " + result.getInt(1));
            }
        }


    }

}

