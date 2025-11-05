package org.carousell;

import org.carousell.service.UserService;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
        UserService userService = new UserService();
       Scanner sc = new Scanner(System.in);
       while (true) {
           System.out.print("# ");
           if (!sc.hasNextLine()) break;
           String line = sc.nextLine().trim();
           if (line.isEmpty()) continue;
           String[] tokens = line.split(" ");

           String command = tokens[0].toUpperCase();
           switch (command) {
               case "REGISTER":
                   System.out.println(userService.register(tokens[1]));
                   break;
               case "CREATE_LISTING":
                   System.out.println("CREATE_LISTING");
                   break;
               case "DELETE_LISTING":
                   System.out.println("DELETE_LISTING");
                   break;
               case "GET_LISTING":
                   System.out.println("GET_LISTING");
                   break;
               case "GET_CATEGORY":
                   System.out.println("GET_CATEGORY");
                   break;
               case "GET_TOP_CATEGORY":
                   System.out.println("GET_TOP_CATEGORY");
                   break;
           }

       }
     }
}
