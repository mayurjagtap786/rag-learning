/* Singleton class is a creational design pattern that guarantees a class has only one instance & provides a global point of access to it  */
/* How to create it
   define the class having private constructor, so other class can't be create its object using new operator
   declare the private static field : holds the single, cached instance of the class.
   define public static  method : act as a gateway that creerate the object on the first call, or returns the existing instance on subsequent call
* */

class Database{

    private static Database databaseInstance;
    public synchronized static Database getDatabaseInstance(){
        if(databaseInstance!=null){
            System.out.println("For "+Thread.currentThread().getName()+" Database object is not null");
            return databaseInstance;
        }else {
            System.out.println("For "+Thread.currentThread().getName()+" Database object is null");
            databaseInstance = new Database();
        }
        return databaseInstance;
    }

}
class User {
    String name ;
    User(String name){
        this.name = name;
    }
    public Runnable task() {
        return () -> {
            Database dbConnection = Database.getDatabaseInstance();
            System.out.println(name + " got dbConnection " + dbConnection.hashCode());

        };
    }
}

public class SingletonDesignTest {

    public static void main(String[] args) {

        User user1 = new User("Mayur");
        User user2 = new User("Sara");
        User user3 = new User("Mack");
        User user4 = new User("Jhon");
        new Thread(user1.task()).start();
        new Thread(user2.task()).start();
        new Thread(user3.task()).start();
        new Thread(user4.task()).start();


    }
}
