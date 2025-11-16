public class DatabaseConnection {
    private static DatabaseConnection instance;
    private DatabaseConnection(){

    }
    public static DatabaseConnection getConnection(){
        if(instance==null){
            return instance=new DatabaseConnection();
        }
        return instance;
    }
    public static void main (String [] args){
        DatabaseConnection instance1=DatabaseConnection.getConnection();
        DatabaseConnection instance2=DatabaseConnection.getConnection();
        if(instance1==instance2){
            System.out.println("Same Instance");
        }else{
            System.out.println("Different Instance");
        }
    }
}
