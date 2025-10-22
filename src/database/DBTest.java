package database;

import java.sql.Connection;
public class DBTest {
    public static void main(String[] args) {
        try(Connection conn = DatabaseConnection.getConnection()){
            System.out.println("Connected to PostgreSQL!");
        } catch (Exception e){
            System.out.println("Failed! "+ e.getMessage());
        }
    }
}
