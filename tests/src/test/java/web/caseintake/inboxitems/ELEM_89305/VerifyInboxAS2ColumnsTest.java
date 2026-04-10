package web.caseintake.inboxitems.ELEM_89305;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySDTableColumnsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.E2bFormUtil.getUniqueE2bPviForm;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyInboxAS2ColumnsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-89557")})
    @Description("CI - US Global BU -> Inbox item -> AS2 -> Source Documents -> Column Order")
    @Test(groups = {"ELEM-89557","SDTable", "SanityV7"})
    public void verifyInboxAS2ColumnsTest() {
        File file = getUniqueE2bPviForm();
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);

        add(new VerifySDTableColumnsFeature(inbox, sdDto, getEmailColumnsStatusNew()))
                .add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifySDTableColumnsFeature(inbox, sdDto, getEmailColumnsStatusInProgress()))
                .add(new WaitUntilInboxProcessedFeature(inbox, getSDModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new VerifySDTableColumnsFeature(inbox, sdDto, getEmailColumnsAcceptedStatus()))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private List<String> getEmailColumnsStatusNew() {
        return List.of("Preview",
                "Protected",
                "Add to All Groups",
                "Storage File Type",
                "File Name",
                "Created Date",
                "Document Status",
                "Status Description",
                "E2B File Type",
                "Reason",
                "Is Redacted",
                "Document Validity",
                "Invalid Justification");
    }

    private List<String> getEmailColumnsStatusInProgress() {
        return List.of("Preview",
                "Protected",
                "Add to All Groups",
                "Storage File Type",
                "File Name",
                "Created Date",
                "Document Status",
                "Status Description",
                "E2B File Type",
                "Reason",
                "Is Redacted",
                "Document Validity",
                "Invalid Justification",
                "Group Name");
    }

    private List<String> getEmailColumnsAcceptedStatus() {
        return List.of("Preview",
                "Protected",
                "Add to All Groups",
                "Storage File Type",
                "File Name",
                "Created Date",
                "Document Status",
                "Status Description",
                "E2B File Type",
                "Reason",
                "Is Redacted",
                "Document Validity",
                "Invalid Justification",
                "Intake item#");
    }
}
