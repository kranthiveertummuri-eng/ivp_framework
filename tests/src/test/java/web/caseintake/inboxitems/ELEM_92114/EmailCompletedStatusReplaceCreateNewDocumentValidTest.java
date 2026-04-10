package web.caseintake.inboxitems.ELEM_92114;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUniqueFileInboxToasterMessageFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static utils.E2bFormUtil.getUniqueE2bR2Form;
import static utils.FileUtil.getFileByName;

public class EmailCompletedStatusReplaceCreateNewDocumentValidTest extends CIBaseWebTest {

    private InboxComponentModel inbox;
    private final static String WARNING = "SD with such name has been already processed by the system. Please try uploading a document with a different name.";

    @TmsLinks({@TmsLink("ELEM-92695"), @TmsLink("ELEM-92696")})
    @Description("CI | Inbox | Channel -> Email OR E2B | SD Grid | Document Status -> Completed | Document Validity -> Valid")
    @Test(groups = {"V6"}, enabled = false)
    public void emailCompletedStatusReplaceCreateNewDocumentValidTest() {
        File inputfile = getUniqueE2bR2Form();
        inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        createNewFile();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedSDModel()))
                .add(new UploadUniqueFileInboxToasterMessageFeature(inbox, WARNING, List.of(getFileByName(getCompleteSDModel().getFileName()))))
                .add(new UploadUniqueFileInboxToasterMessageFeature(inbox, WARNING, List.of(getFileByName(getExtractedSDModel().getFileName()))))
                .trigger();

        assertEquals(SOQLHelpers.getDocumentCountByInboxID(inbox.getId()), 3, "Count of documents is wrong!");
    }

    @SneakyThrows
    private void createNewFile() {
        Files.createFile(Paths.get("target/" + inbox.getFileName()));
        Files.createFile(Paths.get("target/" + StringUtils.replace(inbox.getFileName(), ".xml", "_001.xml")));

    }

    private SDDto getCompleteSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Complete")
                .fileName(inbox.getFileName())
                .build();
    }

    private SDDto getExtractedSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace(inbox.getFileName(), ".xml", "_001.xml"))
                .build();
    }
}
