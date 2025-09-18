package com.example.demo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class FileMover {
    public static void main(String[] args) {
        // Source and destination folders
        String sourceFolder = "C:\\source";       // Change this path
        String destinationFolder = "C:\\destination"; // Change this path

        File srcDir = new File(sourceFolder);
        File destDir = new File(destinationFolder);

        // Check if source exists
        if (!srcDir.exists() || !srcDir.isDirectory()) {
            System.out.println("Source folder does not exist or is not a directory!");
            return;
        }

        // Create destination folder if it doesn't exist
        if (!destDir.exists()) {
            destDir.mkdirs();
        }

        // List all files in the source folder
        File[] files = srcDir.listFiles();

        if (files == null || files.length == 0) {
            System.out.println("No files found in the source folder.");
            return;
        }

        // Move each file to the destination folder
        for (File file : files) {
            if (file.isFile()) { // only move files
                Path sourcePath = file.toPath();
                Path destinationPath = new File(destDir, file.getName()).toPath();

                try {
                    Files.move(sourcePath, destinationPath, StandardCopyOption.REPLACE_EXISTING);
                    System.out.println("Moved: " + file.getName());
                } catch (IOException e) {
                    System.out.println("Failed to move: " + file.getName());
                    e.printStackTrace();
                }
            }
        }

        System.out.println("All files moved successfully!");
    }
}
