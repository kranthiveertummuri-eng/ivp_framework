package web.caseintake.inboxitems.ELEM_89305;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.SourceGroup.GROUP2;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static data.enums.caseintake.StorageFileName.TAKEDA;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyInboxEmailSDColumnsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-89565"), @TmsLink("ELEM-89548")})
    @Description("CI - Global BU US -> Inbox status = In Progress / Accepted -> Email -> Source Documents -> Column Order")
    @Test(groups = {"ELEM-89565", "ELEM-89548", "SanityV7", "SDTable", "Email"})
    public void verifyInboxEmailSDColumnsTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        SDDto CIOMSModel = getSdModelByFileName(CIOMS);
        SDDto takedaModel = getSdModelByFileName(TAKEDA);

        add(new VerifySDTableColumnsFeature(inbox, CIOMSModel, getEmailColumnsStatusNew()))
                .add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifySDTableColumnsFeature(inbox, CIOMSModel, getEmailColumnsStatusInProgress()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, CIOMSModel.getFileName()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new VerifySDTableColumnsFeature(inbox, CIOMSModel, getEmailColumnsIntakeCreated()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP2, takedaModel.getFileName()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP2))
                .add(new VerifySDTableColumnsFeature(inbox, takedaModel, getEmailColumnsAcceptedStatus()))
                .trigger();
    }

    private List<String> getEmailColumnsStatusNew() {
        return List.of("Preview",
                "Protected",
                "Add to All Groups",
                "Send for Processing",
                "Translate?",
                "Storage File Type",
                "File Name",
                "Created Date",
                "Document Status",
                "Status Description",
                "Document Extraction: Form Type",
                "Is Redacted",
                "Document Validity",
                "Invalid Justification");
    }

    private List<String> getEmailColumnsStatusInProgress() {
        return List.of("Preview",
                "Protected",
                "Add to All Groups",
                "Send for Processing",
                "Translate?",
                "Storage File Type",
                "File Name",
                "Created Date",
                "Document Status",
                "Status Description",
                "Document Extraction: Form Type",
                "Is Redacted",
                "Document Validity",
                "Invalid Justification",
                "Group Name");
    }

    private List<String> getEmailColumnsIntakeCreated() {
        return List.of("Preview",
                "Protected",
                "Add to All Groups",
                "Send for Processing",
                "Translate?",
                "Storage File Type",
                "File Name",
                "Created Date",
                "Document Status",
                "Status Description",
                "Document Extraction: Form Type",
                "Is Redacted",
                "Document Validity",
                "Invalid Justification",
                "Group Name",
                "Intake item#");
    }

    private List<String> getEmailColumnsAcceptedStatus() {
        return List.of("Preview",
                "Protected",
                "Add to All Groups",
                "Send for Processing",
                "Translate?",
                "Storage File Type",
                "File Name",
                "Created Date",
                "Document Status",
                "Status Description",
                "Document Extraction: Form Type",
                "Is Redacted",
                "Document Validity",
                "Invalid Justification",
                "Intake item#");
    }
}
