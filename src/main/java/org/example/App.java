import java.sql.*;
import java.util.Scanner;
public class App {
    public static Scanner sc= new Scanner(System.in);
    static Connection getconnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/crud";
            String username = "root";
            String password = "Ayyanar@216";
            return DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            System.out.println("connection failed");
            e.printStackTrace();
            return null;
        }
    }

    static void insert(int id, String name){
        try{
            Connection con =getconnection();
            String query="insert into student values(?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);
            ps.setString(2,name);
            ps.executeUpdate();
            System.out.println("inserted");
        }
        catch(Exception e){
            e.printStackTrace();
            System.out.println("insert failed");
        }
    }

    static void read(){
        try {
            Connection con = getconnection();
            String query = "select * from student";
            Statement s = con.createStatement();
            ResultSet res = s.executeQuery(query);
            while (res.next()) {
                System.out.println(res.getInt("id") + " " + res.getString("name"));
            }
        }
        catch (Exception e) {
            System.out.println("read failed");
            e.printStackTrace();
        }
    }

    static void update(int id){
        try{
            Connection con=getconnection();
            String query="update student set name=? where id=?";
            PreparedStatement ps= con.prepareStatement(query);
            System.out.println("enter new name");
            String upname=sc.nextLine();
            ps.setString(1,upname);
            ps.setInt(2,id);
            ps.executeUpdate();
            System.out.println("updated");
        }
        catch(Exception e){
            System.out.println("update failed");
            e.printStackTrace();
        }
    }

    static void delete(int id){
        try{
            Connection con=getconnection();
            String query="delete from student where id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);
            ps.executeUpdate();
            System.out.println("deleted");
        }
        catch(Exception e){
            System.out.println("delete failed");
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        while (true){
            System.out.println("Main menu");
            System.out.println("1.insert");
            System.out.println("2.read");
            System.out.println("3.update");
            System.out.println("4.delete");
            System.out.println("5.exit");
            System.out.println("Enter your choice");
            int choice= sc.nextInt();

            switch(choice){
                case 1:
                    System.out.println("enter id to insert");
                    int insid=sc.nextInt();
                    sc.nextLine();
                    System.out.println("enter name to insert");
                    String insname=sc.nextLine();
                    insert(insid,insname);
                    break;

                case 2:
                    read();
                    break;

                case 3:
                    System.out.println("enter id to update");
                    int upid=sc.nextInt();
                    sc.nextLine();
                    update(upid);
                    break;

                case 4:
                    System.out.println("enter id to delete");
                    int delid=sc.nextInt();
                    delete(delid);
                    break;

                case 5:
                    System.out.println("exit");
                    break;

                default:
                    System.out.println("invalid choice");


            }
        }

    }


}