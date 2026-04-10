package utils;

import java.io.File;

import static data.SystemProperties.DOWNLOAD_FOLDER_PATH;
import static data.SystemProperties.REMOTE_DRIVER_STATUS;


public class FileUtils {
    /*public static void main(String[] args) {
        getLastModifiedFileForReport();
    }*/

    public static File getLastModifiedFileForReport() {
        File lastModifiedFile = null;
        FileDownloader objDownload = new FileDownloader();
        if(!REMOTE_DRIVER_STATUS.equals("ENABLED")) {
            String fileName= getLastModifiedFileName();
            System.out.println("File Name-->"+ fileName);
            String outFile = DOWNLOAD_FOLDER_PATH + fileName;
            lastModifiedFile = new File(outFile);

            return lastModifiedFile;
        }
        else {
            File downloadedFile = objDownload.downloadFile();
            System.out.println("Got the downloaded file as : " + downloadedFile.getName());
            return downloadedFile;
        }

    }

    public static String getLastModifiedFileName() {
        File lastModifiedFile = null;

            File dir = new File(DOWNLOAD_FOLDER_PATH);
            File[] files = dir.listFiles();
            lastModifiedFile = files[0];
            if (!(files == null || files.length == 0)) {
                for (int i = 1; i < files.length; i++) {
                    if (lastModifiedFile.lastModified() < files[i].lastModified()) {
                        lastModifiedFile = files[i];
                    }
                }
            }


        return lastModifiedFile.getName();
    }
}
