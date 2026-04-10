package web.caseintake.intakeitems.ELEM_75305;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyAttachmentTypeFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.E2bFormUtil.getUniqueE2bR2PlusForm;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyDocumentTypeOfAS2ChannelTest extends CIBaseWebTest {

    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-77119"), @TmsLink("ELEM-77123"), @TmsLink("ELEM-77124")})
    @Description("Inbox item -> Create Intake item from Inbox (AS2 -> R2+) -> Created Intake should have additional " +
            "Attachments from extracted ICSR XML -> Review the Type in the Attachments section")
    @Test
    public void verifyDocumentTypeOfAS2ChannelTest() {
        File inputFile = getUniqueE2bR2PlusForm();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UploadUniqueFileFeature(inboxItemModel, List.of(FileUtil.getFileFromEmailAttachmentsByName(CIOMS))))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getDecodedSDModel()))
                .add(new AddDocumentToSourceGroupFeature(inboxItemModel, GROUP1, getCIOMSModel().getFileName()))
                .add(new AddDocumentToSourceGroupFeature(inboxItemModel, GROUP1, getOriginModel().getFileName()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .trigger();
        Selenide.refresh();
        Selenide.switchTo().alert().accept();

        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel);
        add(new VerifyAttachmentTypeFeature(intake, getHashSDModel()))
                .triggerWithoutLogin();
    }

    private SDDto getCIOMSModel() {
        return getSdModelByFileName(CIOMS);
    }

    private SDDto getOriginModel() {
        return SDDto.builder()
                .fileName(inboxItemModel.getFileName())
                .storageFileType("XML")
                .build();
    }

    private SDDto getE2BViewerModel() {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .storageFileType("XML")
                .build();
    }

    private SDDto getAdditionalSDModel() {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_00100.doc")
                .storageFileType("DOC")
                .build();
    }

    private SDDto getDecodedSDModel() {
        return SDDto.builder()
                .fileName("E2B_Decoded_" + StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + ".pdf")
                .storageFileType("PDF")
                .documentStatus("Extracted")
                .build();
    }

    private HashMap<SDDto, String> getHashSDModel() {
        HashMap<SDDto, String> map = new HashMap<>();
        map.put(getCIOMSModel(), "Other");
        map.put(getE2BViewerModel(), "Source ICSR XML");
        map.put(getAdditionalSDModel(), "E2B Additional Documents");
        map.put(getDecodedSDModel(), "E2B Decoded File");
        map.put(getOriginModel(), "Source ICSR XML");
        return map;
    }
}
