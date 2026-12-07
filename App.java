import Period1.OS;
import Period2.DBMS;


public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        OS os = new OS();
        DBMS dbms = new DBMS();

        System.out.println("Operating System teacher name: " + os.teacherName());
        System.out.println("Database Management System teacher name: " + dbms.teacherName());

    }
}
