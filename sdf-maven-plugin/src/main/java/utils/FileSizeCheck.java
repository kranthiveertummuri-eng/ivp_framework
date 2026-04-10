package utils;

import lombok.extern.java.Log;

import java.io.File;

@Log
public class FileSizeCheck {

    int fileSize = 9900000;

    public boolean fileUploadFlag(File file) {

        if (file.exists()) {
            if (filesize_in_Bytes(file) > fileSize) {
                log.info("File with path --> \"" + file.getName() + "\" having size greater than 10MB hence can't be uploaded on JIRA");
                return false;
            }
            else
            return true;

        } else {
            log.info("File \"" + file.getName() + "\" doesn't exist");
            return false;
        }


    }

    private static int filesize_in_megaBytes(File file) {
        return (int) file.length() / (1024 * 1024);
    }

    private static int filesize_in_kiloBytes(File file) {
        return (int) file.length() / 1024;
    }

    private static int filesize_in_Bytes(File file) {
        return (int) file.length();
    }
}
