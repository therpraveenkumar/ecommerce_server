package com.ecommerce.util;

import java.io.InputStream;

public interface FileAccessAPI {
    /**
     * Reads the content of a file.
     *
     * @param filePath the path to the file
     * @return an <code>InputStream</code> to read the file content
     */
    InputStream readFile(String filePath);

    /**
     * Writes content to a file.
     *
     * @param filePath the path to the file
     * @param content  the content to write to the file
     * @return the number of bytes written, or -1 if an error occurred
     */
    long writeFile(String filePath, String content);

    /**
     * Writes an InputStream to a file.
     *
     * @param inputStream the InputStream to write
     * @param filePath    the path to the file
     * @return <code>long</code> - 1 if written, or -1 if an error occurred
     */
    long writeFile(InputStream inputStream, String filePath);

    /**
     * Deletes a file.
     *
     * @param filePath the path to the file
     * @return <code>true</code> if the file was successfully deleted, <code>false</code> otherwise
     */
    boolean deleteFile(String filePath);

    /**
     * Copies a file from one location to another.
     *
     * @param sourcePath      the path to the source file
     * @param destinationPath the path to the destination file
     * @return <code>true</code> if the file was successfully copied, <code>false</code> otherwise
     */
    boolean copyFile(String sourcePath, String destinationPath);

    /**
     * Moves a file from one location to another.
     *
     * @param sourcePath      the path to the source file
     * @param destinationPath the path to the destination file
     * @return <code>true</code> if the file was successfully moved, <code>false</code> otherwise
     */
    boolean moveFile(String sourcePath, String destinationPath);

    /**
     * Checks if a file exists at the specified path.
     *
     * @param filePath the path to the file
     * @return <code>true</code> if the file exists, <code>false</code> otherwise
     */
    boolean fileExists(String filePath);



}
