package testCases;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.io.*;
import java.util.*;

public class TerribleTestCase {

    public static String GLOBAL_TOKEN = "HARDCODED_SECRET_TOKEN_ABC123"; // hardcoded secret

    public static String BASE_URL = "http://insecure-website.com/api"; // insecure HTTP

    public static void main(String[] args) {
        // bad practice: no error handling
        RestAssured.baseURI = BASE_URL;

        // sending GET request with token in URL (VERY insecure)
        Response response = RestAssured.get("/employee?id=1&token=" + GLOBAL_TOKEN);

        // printing full response (data leak)
        System.out.println("Full Response: " + response.getBody().asString());

        // ignoring status code completely
        int code = response.getStatusCode();
        System.out.println("Status: " + code);

        // doing pointless file read (no validation)
        try {
            File file = new File("C:\\sensitive.txt"); // OS-dependent path
            FileInputStream fis = new FileInputStream(file);
            byte[] data = fis.readAllBytes();
            System.out.println("Read file data: " + new String(data)); // possible leak
        } catch (Exception e) {
            e.printStackTrace(); // prints stacktrace to console (bad)
        }

        // Using outdated Java method
        Vector<String> list = new Vector<>(); // legacy collection
        list.add("test");

        // terrible null pointer risk
        String x = null;
        if (x.equals("hello")) { // NPE
            System.out.println("Match!");
        }

        // useless infinite loop (resource waste)
        while (true) {
            System.out.println("Running pointlessly...");
            break; // pointless loop
        }

        // executing system command (unsafe)
        try {
            Runtime.getRuntime().exec("cmd.exe /c dir"); // command injection risk
        } catch (Exception ignored) {}
    }
}
