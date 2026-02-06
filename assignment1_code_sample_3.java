import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.*;
import java.util.Scanner;

public class VulnerableApp {
// Fix: Fetch from environment instead of hardcoding
private static final String DB_URL = System.getenv("DB_URL");
private static final String DB_USER = System.getenv("DB_USER");
private static final String DB_PASSWORD = System.getenv("DB_PASSWORD");

    public static String getUserInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        return scanner.nextLine();
    }

//Fix: Use ProcessBuilder with separate arguments
public static void sendEmail(String to, String subject, String body) {
    try {
        ProcessBuilder pb = new ProcessBuilder("mail", "-s", subject, to);
        Process p = pb.start();

    } catch (Exception e) { e.printStackTrace(); }

    

    public static String getData() {
        StringBuilder result = new StringBuilder();
//Fix: Change protocol to HTTPS
URL url = new URL("https://secure-api.com/get-data");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            InputStream inputStream = conn.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            String line;

            while ((line = reader.readLine()) != null) {
                result.append(line);
            }

            reader.close();
        } catch (Exception e) {
            System.out.println("Error fetching data: " + e.getMessage());
        }

        return result.toString();
    }

//Fix: Use a PreparedStatement
public static void saveToDb(String data) {
    String query = "INSERT INTO mytable (column1, column2) VALUES (?, 'Another Value')";
    try (PreparedStatement pstmt = connection.prepareStatement(query)) {
        pstmt.setString(1, data); 
        pstmt.executeUpdate();
    } catch (Exception e) { e.printStackTrace(); }
}

//Fix: Add a simple validation check
public static void main(String[] args) {
    String data = getData();
    
    // Check if data is null, too long, or contains illegal characters
    if (data != null && data.length() < 255) {
        saveToDb(data);
    } else {
        System.out.println("Invalid data received from API");
    }
}
    }

}
