package xml.modifyXml;

import lombok.Getter;
import lombok.Setter;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import static data.SystemProperties.*;

public class CreateZipFolder {
    @Getter
    @Setter
    String zipFileName;

    @Getter
    @Setter
    String zipFolderPath;

    public String ZipFiles(String zipFolderName,String... filePaths) {
        setZipFileName(zipFolderName);
        setZipFolderPath(RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "E2BAttachments" + FILE_SEPERATOR + environmentName + FILE_SEPERATOR +
                "ModifiedE2BFiles" + FILE_SEPERATOR + getZipFileName()+".zip");
        try{
           FileOutputStream fos = new FileOutputStream(getZipFolderPath());
            ZipOutputStream zos = new ZipOutputStream(fos);
            for (String aFile : filePaths) {
                zos.putNextEntry(new ZipEntry(new File(aFile).getName()));
                byte[] bytes = Files.readAllBytes(Paths.get(aFile));
                zos.write(bytes, 0, bytes.length);
                zos.closeEntry();
            }
            zos.close();
        } catch(FileNotFoundException ex){
            System.err.println("A file does not exist: " + ex);
        } catch(IOException ex){
            System.err.println("I/O error: " + ex);
        }
        return getZipFolderPath();
    }
}