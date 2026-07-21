package utility;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class FileManager {

    private FileManager() {
    }

    public static List<String> readAllLines(String filePath) {

        List<String> lines = new ArrayList<>();

        File file = new File(filePath);

        if (!file.exists()) {
            return lines;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }

        } catch (IOException e) {

            System.out.println("Error reading file : " + filePath);
            System.out.println(e.getMessage());
        }

        return lines;
    }

    public static void writeAllLines(String filePath, List<String> lines) {

        try {

            File file = new File(filePath);

            File parent = file.getParentFile();

            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            try (BufferedWriter writer =
                         new BufferedWriter(new FileWriter(file))) {

                for (String line : lines) {
                    writer.write(line);
                    writer.newLine();
                }
            }

        } catch (IOException e) {

            System.out.println("Error writing file : " + filePath);
            System.out.println(e.getMessage());
        }
    }

    public static void appendLine(String filePath, String line) {

        try {

            File file = new File(filePath);

            File parent = file.getParentFile();

            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            try (BufferedWriter writer =
                         new BufferedWriter(new FileWriter(file, true))) {

                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println("Error appending file : " + filePath);
            System.out.println(e.getMessage());
        }
    }

    public static boolean fileExists(String filePath) {

        return new File(filePath).exists();
    }

    public static void clearFile(String filePath) {

        try {

            File file = new File(filePath);

            File parent = file.getParentFile();

            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            new FileWriter(file, false).close();

        } catch (IOException e) {

            System.out.println("Error clearing file : " + filePath);
            System.out.println(e.getMessage());
        }
    }

    public static boolean deleteFile(String filePath) {

        File file = new File(filePath);

        return file.exists() && file.delete();
    }
}