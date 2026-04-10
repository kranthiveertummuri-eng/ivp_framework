package utils;

import data.SystemProperties;
import data.enums.caseintake.StorageFileName;
import data.dto.SDDto;

import java.io.File;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static data.SystemProperties.DIFFERENT_EXTENSION_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER;
import static data.SystemProperties.E2B_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER;

public class FileUtil {

    public static File getE2BFileByName(StorageFileName fileName) {
        File file = null;
        try {
            file = new File(Objects.requireNonNull(Thread.currentThread().getContextClassLoader().getResource(E2B_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER + fileName.getName())).toURI());
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        return file;
    }
    public static File getDifferentExtensionFileByName(StorageFileName fileName) {
        File file = null;
        try {
            file = new File(Objects.requireNonNull(Thread.currentThread().getContextClassLoader().getResource(DIFFERENT_EXTENSION_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER + fileName.getName())).toURI());
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        return file;
    }

    public static File getFileFromEmailAttachmentsByName(String fileName) {
        File file = null;
        try {
            file = new File(Objects.requireNonNull(Thread.currentThread().getContextClassLoader().getResource(SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER + fileName)).toURI());
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        return file;
    }
    public static File getFileFromEmailAttachmentsByName(StorageFileName fileName) {
        File file = null;
        try {
            file = new File(Objects.requireNonNull(Thread.currentThread().getContextClassLoader().getResource(SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER + fileName.getName())).toURI());
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        return file;
    }
    public static File getFileByName(String fileName) {
        return new File("target" + File.separator + fileName);
    }

    public static String getFileType(String fileName) {
        return fileName.substring(fileName.indexOf(".") + 1).toUpperCase();
    }

    public static List<File> getDifferentExtensionFilesByName(List<StorageFileName> fileNames) {
        return fileNames.stream().map(FileUtil::getDifferentExtensionFileByName).collect(Collectors.toList());
    }

    public static SDDto getSdModelByFileName(StorageFileName fileName) {
        return SDDto.builder()
                .fileName(fileName.getName())
                .storageFileType(getFileType(fileName.getName()))
                .build();
    }

    public static SDDto getSdModelByFileName(String fileName) {
        return SDDto.builder()
                .fileName(fileName)
                .storageFileType(getFileType(fileName))
                .build();
    }
}
