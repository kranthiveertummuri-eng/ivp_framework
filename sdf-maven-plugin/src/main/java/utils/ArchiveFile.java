package utils;

import lombok.extern.java.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import static data.Constants.ARTIFACT_FOLDER_PATH;


@Log
public class ArchiveFile {



        public static String zip(String fileName){

            File file= new File(ARTIFACT_FOLDER_PATH+fileName);
            String zipfileName= fileName.replace(".html",".zip");

            try (ZipOutputStream zipOut = new ZipOutputStream(new FileOutputStream(ARTIFACT_FOLDER_PATH + zipfileName))) {
               // File fileToZip = new File(file);
                zipOut.putNextEntry(new ZipEntry(file.getName()));
                Files.copy(file.toPath(), zipOut);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return zipfileName;
        }


}
