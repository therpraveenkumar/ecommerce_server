package com.ecommerce.util;

import com.adventnet.persistence.DataAccessException;
import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Row;
import com.manageengine.meagent.logging.MELoggerHandler;
import com.me.as.framework.server.factory.ASApiFactoryProvider;
import com.me.as.framework.server.fileaccess.ASFileAccessUtil;
import com.me.as.framework.server.util.ASSystemPropertiesHandler;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Utility to process files and json
 */
public class ECUtil {


    private static ECUtil ecUtil = null;
    private static final Logger LOGGER = MELoggerHandler.getServerLogger();

    /**
     * Returns an object for MEApplicationUtil.
     * @return the instance of this MEApplicationUtil object
     */
    public static ECUtil getInstance(){
        if(ecUtil == null){
            ecUtil = new ECUtil();
        }
        return ecUtil;
    }


    /**
     * Merge two JSONObject into one
     * @param obj1 JSONObject
     * @param obj2 JSONObject
     * @return JSONObject
     */
    public JSONObject mergeJson(JSONObject obj1, JSONObject obj2){
        JSONObject merged = new JSONObject();
        JSONObject[] objs = new JSONObject[] { obj1, obj2 };
        for (JSONObject obj : objs) {
            Iterator it = obj.keys();
            while (it.hasNext()) {
                String key = (String)it.next();
                merged.put(key, obj.get(key));
            }
        }
        return merged;
    }

    public JSONArray mergeMultiJsonArray(JSONArray... objs) {
        JSONArray outArray = new JSONArray();
        for(JSONArray array : objs){
            for (int i = 0; array != null && i < array.length(); i++) {
                outArray.put(array.optJSONObject(i));
            }
        }
        return outArray;
    }

    /**
     * Fetch JSONArray from the input stream
     * @param ism {@code InputStream} content for the file to be processed
     * @return {@code JSONArray}
     * @throws IOException IOException
     */
    public JSONArray readJSONArray(InputStream ism) throws IOException {
        JSONArray props = null;
        try {
            BufferedReader bR = new BufferedReader(new InputStreamReader(ism));
            String line = "";

            StringBuilder responseStrBuilder = new StringBuilder();
            while ((line = bR.readLine()) != null) {

                responseStrBuilder.append(line);
            }
            ism.close();
            props = new JSONArray(responseStrBuilder.toString());
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Caught exception while reading properties from InputStream: ", e); //No I18N
            throw e;
        } finally {
            try {
                if (ism != null) {
                    ism.close();
                }
            } catch (Exception ex) {
                LOGGER.log(Level.WARNING, "Caught exception while reading properties from InputStream: ", ex); //No I18N
            }
        }
        return props;
    }

    /**
     * Read the JSON array from the file path
     * @param confFileName {@code String} relative file path for server home
     * @return {@code JSONArray}
     * @throws Exception Exception
     */
    public JSONArray readJSONArray(String confFileName) throws Exception {
        confFileName = confFileName.replace("\\\\",File.separator);
        confFileName = ASSystemPropertiesHandler.getServerHome()+confFileName;

        LOGGER.log(Level.FINE, "Config Name: " + confFileName); //No I18N

        JSONArray props = null;
        InputStream ism = null;

        try {
            if (new File(confFileName).exists()) {
                ism = ASFileAccessUtil.readFileFromServer(confFileName);
                BufferedReader bR = new BufferedReader(  new InputStreamReader(ism));
                String line = "";

                StringBuilder responseStrBuilder = new StringBuilder();
                while((line =  bR.readLine()) != null){

                    responseStrBuilder.append(line);
                }
                ism.close();

                props= new JSONArray(responseStrBuilder.toString());
            }
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Caught exception while reading properties from file: " + confFileName, ex); //No I18N
            throw ex;
        } finally {
            try {
                if (ism != null) {
                    ism.close();
                }
            } catch (Exception ex) {
                LOGGER.log(Level.WARNING, "Caught exception while reading properties from file: " + confFileName, ex); //No I18N
            }
        }
        return props;
    }

    /**
     * Read the configure file name from the file system
     * @param confFileName {@linkplain String}
     * @return {@code Properties}
     * @throws Exception Exception
     */
    public Properties readProperties(String confFileName) throws Exception {

        Properties props = new Properties();
        InputStream ism = null;


        try {
            if (new File(confFileName).exists()) {
                ism = ASFileAccessUtil.readFileFromServer(confFileName);
                props.load(ism);
            }
            else{
                LOGGER.log(Level.WARNING, "File NOT FOUND: " + confFileName); //No I18N
            }
        } catch (Exception ex) {
            LOGGER.log(Level.WARNING, "Caught exception while reading properties from file: " + confFileName, ex); //No I18N
            throw ex;
        } finally {
            try {
                if (ism != null) {
                    ism.close();
                }
            } catch (Exception ex) {
                LOGGER.log(Level.WARNING, "Caught exception while reading properties from file: " + confFileName, ex); //No I18N
            }
        }
        return props;
    }

    /**
     *
     * Generate SHA256 checksum
     * @param filePath - File path/url for the application agent zip
     * @return String - Checksum of the file
     */
    public String getSHA256CheckSum(String filePath) throws Exception {
        String Checksum = null;
        InputStream fis = null;

        try {
            StringBuilder sb = new StringBuilder();

            MessageDigest md = MessageDigest.getInstance("SHA-256");// SHA256

            fis = ASFileAccessUtil.readFileFromServer(filePath);

            byte[] dataBytes = new byte[1024];
            int nread = 0;

            while ((nread = fis.read(dataBytes)) != -1) {
                md.update(dataBytes, 0, nread);
            }
            byte[] mdbytes = md.digest();

            for (int i = 0; i < mdbytes.length; i++) {
                sb.append(Integer.toString((mdbytes[i] & 0xff) + 0x100, 16).substring(1));
            }
            Checksum = sb.toString();

            LOGGER.log(Level.INFO,"Generate SHA 256 Checksum for file {0}", filePath);


        } catch (Exception ex) {
            Checksum = null;
            LOGGER.log(Level.SEVERE, "Exception in getSHA256CheckSum for filePath: {0} {1}",new Object[]{filePath, ex});
            throw ex;
        } finally {
            try {
                if (fis != null) {
                    fis.close();
                }
            } catch (Exception ex) {
                LOGGER.log(Level.SEVERE, "Exception in getSHA256CheckSum closing for filePath: {0} {1}",new Object[]{filePath, ex});
            }
        }


        return Checksum;
    }


    /**
     * Convert Long millisecond time to formatted date.
     * <p>
     *     The date is the following format
     *     MMM dd, yyyy hh:mm:ss a
     *     Sep 16, 2015 10:34:23 AM
     * </p>
     * @param time {@code long}
     * @return {@code String}
     */
    public String getDate(long time){
        SimpleDateFormat dateFormatter = new SimpleDateFormat("MMM dd, yyyy hh:mm:ss a");//NO I18N
        return  dateFormatter.format(time);
    }


    /**
     * Convert the given string to {@linkplain JSONObject}
     * @param str {@linkplain String} String in the Json Object structure
     * @return {@linkplain JSONObject}
     * @throws JSONException JSONException
     */
    public JSONObject convertStringToJSONObject(String str) throws JSONException {
        JSONObject jsonData = null;
        if(str!=null){
            jsonData = new JSONObject(str);
        }
        return jsonData;
    }

    /**
     * Convert a Table in the DataObject to JSONArray
     * @param dataObject {@linkplain DataObject}
     * @param tableName {@code String} Table Name
     * @return {@linkplain JSONArray}
     * @throws DataAccessException DataAccessException
     */
    public JSONArray convertDOtoJSONArray(DataObject dataObject, String tableName) throws DataAccessException {
        JSONArray res = new JSONArray();
        JSONObject jsonRow;
        Iterator rowItr = dataObject.getRows(tableName);
        while(rowItr.hasNext()){
            jsonRow = new JSONObject();
            Row row = (Row) rowItr.next();
            for (Object columnName: row.getColumns()) {
                String column = String.valueOf(columnName);
                jsonRow.put(column,row.get(column));
            }
            res.put(jsonRow);
        }
        return res;
    }
    /**
     * Get Column Values as a List of Object
     * @param itr {@linkplain Iterator} Row Iterator
     * @param columnName {@code String} Column name to iterator
     * @return List of Object
     */
    public static List getColumnValuesAsList(Iterator itr, String columnName) {
        ArrayList list = new ArrayList();
        while (itr.hasNext()) {
            Row row = (Row) itr.next();
            Object key = row.get(columnName);
            list.add(key);
        }
        return list;
    }

    /**
     * Function to check if the String passed in null or empty value.
     * Value is also checked for empty space and "--"
     * @param msg {@code String} Message to be checked
     * @return {@code boolean} return true if the msg is empty or else false.
     */
    public static boolean isEmptyString(String msg){
        if(msg != null && !msg.isEmpty()){
            if(!msg.equals("--") && !msg.equals(" ")){
                return false;
            }
        }
        return true;
    }

    /**
     * Copy the file from one destination to another
     * @param localFileUrl String: file path to copy file from
     * @param targetFile String: File path to copy file to
     * @return {@code boolean}
     * @throws Exception Exception
     */
    public static boolean copyFileToMeAgentRootDir(String localFileUrl,String targetFile) throws Exception {
        localFileUrl = ASSystemPropertiesHandler.getServerHome() + localFileUrl;
        if(new File(localFileUrl).exists() && targetFile != null && !targetFile.isEmpty()) {
            LOGGER.log(Level.INFO, "copy file from {0} to {1}" ,new Object[]{localFileUrl,targetFile});
            ASApiFactoryProvider.getFileAccessAPI().copyFile(localFileUrl, targetFile);
        }
        else{
            LOGGER.log(Level.INFO, "copy File To Me Agent Root Directory: " + localFileUrl + " not found or target file path is empty.");
            return false;
        }
        return true;
    }

    /**
     * Returns current time in seconds
     * @return {@linkplain Long}
     */
    public static Long getCurrentTime(){
        return System.currentTimeMillis()/1000L;
    }

    public static StringBuilder readRequestBody(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = request.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        return sb;
    }

}
