package com.ecommerce.service.asset;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.util.ApiClassFactoryProvider;
import com.ecommerce.util.FileAccessAPI;
import com.ecommerce.util.SystemPropertyHandler;
import com.ecommerce.util.loadproperty.PropertyLoader;
import com.ecommerce.util.loadproperty.SettingsConstant;

import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

public class AssetHandler {
    private static final Logger LOGGER = LoggerHandler.getECommerceLogger();

    public static String uploadProfilePicture(Part part){
        try {
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date());
            String fileName =timeStamp + part.getSubmittedFileName();

            String relativePath = PropertyLoader.getProperty(SettingsConstant.PROFILE_IMAGE_FOLDER).replace('.', File.separatorChar) + File.separator + fileName;
            String filePath =  SystemPropertyHandler.getServerHome() + File.separator + "webapps" + File.separator + "ECServer" + File.separator + relativePath; // Example path

            InputStream inputStream = part.getInputStream();
            uploadImage(inputStream, filePath);
            return relativePath;
        } catch (IOException e) {
            LOGGER.severe("Failed to upload image: " + e.getMessage());
        }
        return null;
    }

    public static boolean deleteProfilePicture(String filePath) {
        try {
            filePath = SystemPropertyHandler.getServerHome() + File.separator + "webapps" + File.separator + "ECServer" + File.separator + filePath.replace("\\\\",File.separator); // Example path
            LOGGER.info("Deleting profile picture at path: " + filePath);
            FileAccessAPI fileAccessAPI = ApiClassFactoryProvider.getFileAccessAPI();
            fileAccessAPI.deleteFile(filePath);
        } catch (Exception e) {
            LOGGER.severe("Error while deleting profile picture: " + e.getMessage());
        }
        return false;
    }

    public static List<String> uploadProductImages(Collection<Part> parts){
        try {
            List<String> uploadedFilePaths = new ArrayList<>();
            for(Part part:parts){
                String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date());
                String fileName =timeStamp + part.getSubmittedFileName();

                String relativePath = PropertyLoader.getProperty(SettingsConstant.PRODUCT_IMAGE_FOLDER).replace('.', File.separatorChar) + File.separator + fileName;
                String filePath =  SystemPropertyHandler.getServerHome() + File.separator + "webapps" + File.separator + "ECServer" + File.separator + relativePath; // Example path

                InputStream inputStream = part.getInputStream();

                String uploadedPath = uploadImage(inputStream, filePath);
                if(uploadedPath != null) {
                    uploadedFilePaths.add(uploadedPath);
                } else {
                    LOGGER.warning("Failed to upload image: " + fileName);
                }
            }
            return uploadedFilePaths;

        } catch (IOException e) {
            LOGGER.severe("Failed to upload image: " + e.getMessage());
        }
        return null;
    }

    public static String uploadImage(InputStream inputStream, String filePath) {
        FileAccessAPI fileAccessAPI = ApiClassFactoryProvider.getFileAccessAPI();
        long written = fileAccessAPI.writeFile(inputStream, filePath);
        return written>0? filePath : null;
    }

}
