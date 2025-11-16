public class Logger {
    private static Logger instance;
    private Logger(){

    }
    public static Logger getInstance(){
        if(instance==null){
            return instance= new Logger();
        }
        return instance;
    }
    public static void main(String [] args){
        Logger log1=Logger.getInstance();
        Logger log2= Logger.getInstance();
        if(log1==log2){
            System.out.println("Same Instance");
    }else
    {
        System.out.println("Different Instance");
    }
    }
    
}
