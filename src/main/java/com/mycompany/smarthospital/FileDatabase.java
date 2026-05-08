package com.mycompany.smarthospital;

import java.io.*;

public class FileDatabase {

    static final String FILE = "users.txt";
    public static boolean register(String username, String password, 
                                    String fullName, String email) {
        if (userExists(username)) {
            return false;
        }
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(username + "," + password + "," + fullName + "," + email + "\n");
            return true;
        } catch (IOException e) {
            return false;
        }
    }
    public static boolean login(String username, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(username) && parts[1].equals(password)) {
                    return true;
                }
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }
    public static boolean resetPassword(String email, String newPassword) {
        File file = new File(FILE);
        StringBuilder sb = new StringBuilder();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[3].equals(email)) {
                    sb.append(parts[0]).append(",")
                      .append(newPassword).append(",")
                      .append(parts[2]).append(",")
                      .append(parts[3]).append("\n");
                    found = true;
                } else {
                    sb.append(line).append("\n");
                }
            }
        } catch (IOException e) {
            return false;
        }

        if (found) {
            try (FileWriter fw = new FileWriter(file, false)) {
                fw.write(sb.toString());
                return true;
            } catch (IOException e) {
                return false;
            }
        }
        return false;
    }
    public static boolean userExists(String username) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(username)) {
                    return true;
                }
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }
}