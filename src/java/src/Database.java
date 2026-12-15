import java.sql.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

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




    public static List<TemplateCell> loadCells(int templateId) throws SQLException {
        List<TemplateCell> cells = new ArrayList<>();

        String sql = "select * from template_cell " + "where template_id = ? order by position_number";

        try (Connection connection = connect();
            PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, templateId);

            try (ResultSet rs = ps.executeQuery()){
                while (rs.next()){
                    cells.add(new TemplateCell(
                            rs.getInt("cell_id"),
                            rs.getInt("template_id"),
                            rs.getInt("position_number"),
                            rs.getInt("x"),
                            rs.getInt("y"),
                            rs.getInt("width"),
                            rs.getInt("height")
                    ));
                }
            }
        }

        if (cells.isEmpty()) {
            throw new SQLException("Шаблон не содержит ячеек");
        }

        return cells;

    }




    private static int insert(Connection connection, String sql, Object... values) throws SQLException {

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (int i = 0; i < values.length; i++){
                ps.setObject(i + 1, values[i]);
            }

            ps.executeUpdate();
        
        }

        try (Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("select last_insert_rowid()")) {

            rs.next();
            return rs.getInt(1);
        }

    }


    public static int saveInspection(Blister blister, InspectionImage image, Operator operator, Inspection inspection) throws SQLException {

        try (Connection connection = connect()){

            connection.setAutoCommit(false);
            try {
                int blisterId = insert(connection, "insert into blister(series_id, template_id) values (?, ?)", blister.getSeriesId(), blister.getTemplateId());

                int operatorId = insert(connection, "insert into operator(display_name) values (?)", operator.getDisplayName());

                int imageId = insert(connection, "insert into inspection_image(blister_id, file_path, captured_at) values (?, ?, ?)", blisterId, image.getFilePath(), image.getCapturedAt());

                int inspectionId = insert(connection,
                        "insert into inspection(image_id, operator_id, created_at, automatic_status, final_status, confirmed_at) values (?, ?, ?, ?, ?, ?)",
                        imageId, operatorId,
                        inspection.getCreatedAt(),
                        inspection.getAutomaticStatus().name().toLowerCase(Locale.ROOT),
                        inspection.getFinalStatus().name().toLowerCase(Locale.ROOT),
                        inspection.getConfirmedAt());

                String sql = "insert into cell_result(inspection_id, cell_id, automatic_state) values (?, ?, ?)";

                try (PreparedStatement ps = connection.prepareStatement(sql)) {

                    for (CellResult result : inspection.getResults()){
                        ps.setInt(1, inspectionId);
                        ps.setInt(2, result.getCellId());
                        ps.setString(3, result.getAutomaticState().toString());
                        ps.executeUpdate();
                    }
                }

                connection.commit();


                return inspectionId;

            } catch (SQLException | RuntimeException e) {
                connection.rollback();
                throw e;
            }
        }
        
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

