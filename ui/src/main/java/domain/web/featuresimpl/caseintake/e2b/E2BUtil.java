package domain.web.featuresimpl.caseintake.e2b;

import compute.ComputeAPI;
import data.dto.ModifyXmlModelDto;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static data.SystemProperties.*;

public class E2BUtil {

    public static synchronized String sendE2BAttachmentR2ToCompute(String attachmentName) {
        String xmlFilePath = E2B_ATTACHMENTS_FOLDER_PATH + attachmentName + ".xml";
        ModifyXmlModelDto modifyXmlModelDto = ModifyXmlModelDto.builder().XmlFileName(attachmentName).build();
        UnifiedPageFactory.getWrappedModifyXml(modifyXmlModelDto).modifyR2(xmlFilePath);
        new ComputeAPI().createInbox(modifyXmlModelDto.getModifiedXmlPath());
        return attachmentName + "_" + modifyXmlModelDto.getReplacedString();
    }
    public static synchronized String sendE2BAttachmentR3ToCompute(String attachmentName) {
        String xmlFilePath = E2B_ATTACHMENTS_FOLDER_PATH + attachmentName + ".xml";
        ModifyXmlModelDto modifyXmlModelDto = ModifyXmlModelDto.builder().XmlFileName(attachmentName).build();
        UnifiedPageFactory.getWrappedModifyXml(modifyXmlModelDto).modifyR3(xmlFilePath);
        new ComputeAPI().createInbox(modifyXmlModelDto.getModifiedXmlPath());
        return attachmentName + "_" + modifyXmlModelDto.getReplacedString();
    }

    public static synchronized String sendE2BAttachmentR2PVIToCompute(String attachmentName) {
        String xmlFilePath = E2B_ATTACHMENTS_FOLDER_PATH + attachmentName + ".xml";
        ModifyXmlModelDto modifyXmlModelDto = ModifyXmlModelDto.builder().XmlFileName(attachmentName).build();
        UnifiedPageFactory.getWrappedModifyXml(modifyXmlModelDto).modifyR2PVI(xmlFilePath);
        new ComputeAPI().createInbox(modifyXmlModelDto.getModifiedXmlPath());
        return attachmentName + "_" + modifyXmlModelDto.getReplacedString();
    }
}
