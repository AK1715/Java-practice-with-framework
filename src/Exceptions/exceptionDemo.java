package Exceptions;


public class exceptionDemo {

    public static void main(String[] args) {

        Library library = new Library();
        try {
            library.BorrowBook(-2, "");
        }catch (BookUnavailableException e){
//            e.printStackTrace();
            System.out.println("Error Occured "+ e.getMessage());
        }catch (memberAvailable e){
            System.out.println("Error For Member :- " + e.getMessage());
        }catch (Exception e){
            e.printStackTrace();
//            System.out.println("Error Occured "+ e.getMessage());
        }
        finally {
            System.out.println("Hurry Program End Ho Gya Hai");
        }

    }
}
