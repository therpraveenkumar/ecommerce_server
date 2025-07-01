package com.ecommerce.util;

import java.io.File;

public class FileUtil {
    private FileUtil() {
        // Prevent instantiation
    }

    public static FileUtil getInstance() {
        return new FileUtil();
    }

}
