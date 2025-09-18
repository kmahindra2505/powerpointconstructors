// DBConnection.java
 class DBConnection {
    // eager initialization (created when the class is loaded)
    private static final DBConnection conObject
            = new DBConnection();

    // private constructor prevents creation from outside
    private DBConnection() {
        System.out.println("DBConnection created");
    }

    // public accessor — returns the single instance
    public static DBConnection getInstance()
    {return conObject
            ;
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        DBConnection connObject = DBConnection.getInstance();
        DBConnection a = DBConnection.getInstance();
        DBConnection b = DBConnection.getInstance();
        System.out.println(a == b); //
        System.out.println("Got instance: " + connObject);
    }
}
