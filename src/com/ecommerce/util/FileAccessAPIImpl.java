package com.ecommerce.util;

import com.as.ecommerce.logging.LoggerHandler;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.logging.Logger;

public class FileAccessAPIImpl implements FileAccessAPI {
    private static final Logger LOGGER = LoggerHandler.getECommerceLogger();

    @Override
    public InputStream readFile(String filePath) {
        File file = new File(filePath);
        if (file.exists() && file.isFile()) {
            try {
                return Files.newInputStream(file.toPath());
            } catch (Exception e) {
                LOGGER.severe("Failed to read file: " + filePath + " due to " + e.getMessage());
            }
        }
        return null;
    }

    @Override
    public long writeFile(String filePath, String content) {
        File file = new File(filePath);
        try {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
            }
            Files.write(file.toPath(), content.getBytes()); // Write content to the file
            return content.length(); // Return the number of bytes written
        } catch (Exception e) {
            LOGGER.severe("Failed to write to file: " + filePath + " due to " + e.getMessage());
        }
        return -1;
    }

    @Override
    public long writeFile(InputStream inputStream, String filePath) {
        try {
            File file = new File(filePath);
            if(!file.exists()) {
                file.getParentFile().mkdirs();
            }
            Files.copy(inputStream, new File(filePath).toPath(), StandardCopyOption.REPLACE_EXISTING);
            return 1;
        } catch (IOException e) {
            LOGGER.severe("Failed to write InputStream to file: " + filePath + " due to " + e.getMessage());
        } finally {
            try {
                inputStream.close(); // Close the InputStream
            } catch (IOException e) {
                LOGGER.warning("Failed to close InputStream: " + e.getMessage());
            }
        }
        return -1;
    }

    @Override
    public boolean deleteFile(String filePath) {
        File file = new File(filePath);
        if (file.exists() && file.isFile()) {
            try {
                return file.delete(); // Attempt to delete the file
            } catch (Exception e) {
                LOGGER.severe("Failed to delete file: " + filePath + " due to " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean copyFile(String sourcePath, String destinationPath) {
        File sourceFile = new File(sourcePath);
        File destinationFile = new File(destinationPath);
        if (sourceFile.exists() && sourceFile.isFile()) {
            try {
                Files.copy(sourceFile.toPath(), destinationFile.toPath());
                return true; // Return true if the copy was successful
            } catch (Exception e) {
                LOGGER.severe("Failed to copy file from " + sourcePath + " to " + destinationPath + " due to " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean moveFile(String sourcePath, String destinationPath) {
        File sourceFile = new File(sourcePath);
        File destinationFile = new File(destinationPath);
        if (sourceFile.exists() && sourceFile.isFile()) {
            try {
                Files.move(sourceFile.toPath(), destinationFile.toPath());
                return true; // Return true if the move was successful
            } catch (Exception e) {
                LOGGER.severe("Failed to move file from " + sourcePath + " to " + destinationPath + " due to " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean fileExists(String filePath) {
        File file = new File(filePath);
        return file.exists() && file.isFile();
    }
}
