import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

void main() throws IOException {

   BufferedReader reader = new BufferedReader(new FileReader("students.csv"));

   StringBuilder sb = new StringBuilder();
   String line;
   int sum = 0;

    String url = "jdbc:mysql://localhost:3306/students";
    String user = "root";
    String password = "root";
    String insertSql = "INSERT INTO students VALUES (jmeno, vek, trida) VALUES (?, ?, ?)";

    try(Connection conn = DriverManager.getConnection(url,user,password);) {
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
    } catch (SQLException e) {
        e.printStackTrace();
        }
    }


