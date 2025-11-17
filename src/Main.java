import java.util.Scanner;

public class Main {
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         String str = scanner.nextLine();
         String[] strings = str.split(" ");
         System.out.print(login(strings[0], strings[1], strings[2]));
     }
    public static boolean login(String username, String password, String confirmPassword) {
        validCheck(username, "username");
        validCheck(password, "password");
        if (!confirmPassword.equals(password)) {throw new WrongPasswordException("Passwords do not match");}
        return true;
    }

    public static void validCheck(String checked, String type) {
        char[] charArray = checked.toCharArray();
        if (charArray.length >=20){
            if (type=="password") throw new WrongPasswordException("Wrong password");
            else throw new WrongLoginException("Wrong login");
        }
        for(char c : charArray) {
            if (!((c>='A' && c<='Z') || (c>='a' && c<='z') || (c>='0' && c<='9') || c=='_')) {
                if (type=="password") throw new WrongPasswordException("Wrong password");
                else throw new WrongLoginException("Wrong login");
            }
        }
    }


    static class WrongPasswordException extends RuntimeException {
        public WrongPasswordException() {}

        public WrongPasswordException(String message) {
            super(message);
        }
    }

    static class WrongLoginException extends RuntimeException {
        public WrongLoginException() {}
        public WrongLoginException(String message) {
            super(message);
        }
    }

}
