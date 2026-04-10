package utils;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.net.URL;
import java.util.Arrays;
import java.util.Comparator;

import static com.codeborne.selenide.Selenide.$$x;
import static data.SystemProperties.*;

@lombok.extern.java.Log

public class FileDownloader {
    public static final String DOWNLOAD_PATH = System.getProperty("user.dir") + FILE_SEPERATOR + "Artifacts" + FILE_SEPERATOR;

    public File getLastModifiedFileForReport() {
        if (!DRIVER_TYPE.equals("REMOTE")) {
            File dir = new File(DOWNLOAD_PATH);
            System.out.println("File Download Path --> " + DOWNLOAD_PATH);

            File[] files = dir.listFiles();

            if (!(files == null || files.length == 0)) {
                return Arrays.stream(files)
                        .filter(file -> file.getName().contains(".pdf"))
                        .max(Comparator.comparing(File::lastModified))
                        .orElseThrow();
            } else {
                throw new AssertionError("There are not files in the folder.");
            }

        } else {
            File downloadedFile = downloadFile();
            System.out.println("Got the downloaded file as : " + downloadedFile.getName());
            return downloadedFile;
        }

    }

    public File downloadFile() {
        File downloadedFile = null;
        Selenide.sleep(5000);
        if (DRIVER_TYPE.equals("REMOTE")) {
            String session_id = String.valueOf(Selenide.sessionId());
            log.info("Browser session id: " + session_id);
            downloadedFile = FileDownloader.executeFileDownload(session_id);
            return downloadedFile;
        }
        return null;
    }

/*    public boolean isFileDownloaded(String fileNameToBeSaved) {
        boolean ifFileDownloaded = false;
        Selenide.sleep(5000);
        if (DRIVER_TYPE.equals("REMOTE")) {
            String session_id = String.valueOf(Selenide.sessionId());
            log.info("Browser session id: " + session_id);
            ifFileDownloaded = FileDownloader.executeFileDownload(fileNameToBeSaved, session_id);
            if (ifFileDownloaded) {
                return isFilePresent(fileNameToBeSaved);
            }
        } else {
            return isFilePresent(fileNameToBeSaved);
        }
        return ifFileDownloaded;
    }*/


    public static File executeFileDownload(String sessionID) {
        String fileName = FileDownloader.getFileName();
        String url = SELENOID_HOST + "/download/" + sessionID + "/" + fileName;
        System.out.println("URL-->" + url);
        String outFile = DOWNLOAD_PATH + fileName;
        System.out.println("Output Folder artifact-->" + outFile);
        File file = null;
        try {
            file = new File(outFile);
            URL downloadURL = new URL(url);
            FileUtils.copyURLToFile(downloadURL, file);
        } catch (Exception e) {
            e.getMessage();

        }

        return file;
    }

    public boolean isFilePresent(String fileName) {
        File dir = new File(DOWNLOAD_PATH);
        File[] dirContents = dir.listFiles();

        for (int i = 0; i < dirContents.length; i++) {
            String file = dirContents[i].getName();
            System.out.println("File Name -->" + file);
            if (file.contains(fileName)) {
                //System.out.println("File Name -->" + file);

                if (dirContents[i].length() > 0) {
                    log.info(file + ": having size of bytes --> " + String.valueOf(dirContents[i].length()));
                    return true;
                } else
                    return false;
            }
        }
        return false;
    }

    public static String getFileName() {
        Selenide.executeJavaScript("window.open()");
        String file= null;
        int windowCount = WebDriverRunner.getWebDriver().getWindowHandles().size();
        if (REMOTE_DRIVER_TYPE.equalsIgnoreCase("chrome")) {
            Selenide.switchTo().window(windowCount-1).navigate().to("chrome://downloads");
            file = (String) Selenide.executeJavaScript("return document.querySelector('downloads-manager').shadowRoot.querySelector('#downloadsList downloads-item').shadowRoot.querySelector('div#content #file-link').text");
            SeleniumUtils.createScreenshot("Screenshot from Downloads ");
        } else {
            Selenide.switchTo().window(windowCount-1).navigate().to("edge://downloads");
            Selenide.sleep(2000);
            file = $$x(".//button[contains(@id,'open_file')]").first().getText();
        }
        Selenide.sleep(2000);

        log.info("Name of the downloaded file = " + file);
         SeleniumUtils.closeCurrentTab();
        return file;
    }
}
