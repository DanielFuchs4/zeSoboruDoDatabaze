import java.sql.*;

void main() throws IOException {

   BufferedReader reader = new BufferedReader(new FileReader("src/students.csv"));

   StringBuilder sb = new StringBuilder();
   String line;
   int sum = 0;

    String url = "jdbc:mysql://localhost:3306/studenti";
    String user = "root";
    String password = "";
    String insertSql = "INSERT INTO studenti (jmeno, vek, trida) VALUES (?, ?, ?)";

    try(Connection conn = DriverManager.getConnection(url,user,password);) {

        String delete = "TRUNCATE TABLE studenti";
        PreparedStatement stmt = conn.prepareStatement(delete);
        stmt.executeUpdate();

        PreparedStatement pstmt = conn.prepareStatement(insertSql);
        System.out.println("Připojení bylo úspěšné");
        System.out.println("-------------------------");
        System.out.println("");



        reader.readLine();
        while ((line = reader.readLine()) != null) {

            String jmeno = line.split(",")[0].trim();
            int vek = Integer.parseInt(line.split(",")[1].trim());
            String trida =  line.split(",")[2].trim();
            pstmt.setString(1, jmeno);
            pstmt.setInt(2, vek);
            pstmt.setString(3, trida);
            pstmt.addBatch();
        }
        pstmt.executeBatch();

        String sql = "SELECT * FROM studenti ORDER BY vek DESC";
        PreparedStatement pstmt1 = conn.prepareStatement(sql);
        ResultSet rs = pstmt1.executeQuery();
        while (rs.next()) {
            String jmeno = rs.getString("jmeno");
            int vek = rs.getInt("vek");
            String trida = rs.getString("trida");

            System.out.println(jmeno + " " + vek + " " + trida);
        }
    } catch (SQLException e) {
        e.printStackTrace();
        }
    }


