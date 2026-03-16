import java.util.*;
import beldex.address;


public class main{

    public static void main(String[] args) {

        //String addr = "bxcNz3AzvUmeL5S5D9GDey66zo2f1LvVXdYouGCoR5m5E7e5EN4AUNUUX6YFnhyKhbPK3FVFcuUTp3VZC33FdEyJ38RwFY93k";
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter address: ");
        String addr = scanner.nextLine();
        
        address address = new address();
        boolean valid = address.validateAddress(addr);
        String network = valid ? address.getNetworkType(addr) : "Unknown";

        System.out.println("Address: " + addr);
        System.out.println("Valid: " + valid);
        System.out.println("Network: " + network);
    }
    }
