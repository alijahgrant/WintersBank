import java.io.*;
import java.util.*;

public class WintersBank {
    public static void main(String[] args) {


    }

    public String Security(String username, String password) throws IllegalArgumentException {
        if (password.length() < 10) {
            throw new IllegalArgumentException("Password not long enough.");
        }
        return "";

    }

    public String startUp() {
        return ("Welcome to winters bank");


    }


}
