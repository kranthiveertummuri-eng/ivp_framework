package web.polonium.CI.inbox.email.V8;

import data.dto.EmailDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.util.Collections;
import java.util.NoSuchElementException;

import static data.enums.caseintake.SourceGroup.*;
import static data.enums.caseintake.StorageFileName.CIOMS;

public class ELEM_166042_VerifyDocumentsUploadedUnderSourceGroupSection extends NoLoginWebTest {

    private InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-166042")})
    @Description("CI | Inbox Source Group | Verify original unprocessed documents or processed are uploaded successfully under Source group created manually (E2B/Emaill)")
    @Test(groups = {"ELEM-166042", "SanityV9", "V8.0.1", "English", "FormalV9"})
    public void verifyEmailE2BInboxPageLayoutTest() {
        inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        //Not Started document status
        add(new AddNewSourceGroupFeature(inbox)).trigger();
        add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, StorageFileName.TAKEDA.getName())).trigger();
        add(new AcceptSourceGroupFeature(inbox, GROUP1)).trigger();
        add(new VerifyIntakeCreatedFeature(GROUP1, 1)).trigger();
        add(new AddNewSourceGroupFeature(inbox)).trigger();
        SDDto sdDto = SDDto.builder().fileName(CIOMS.getName()).build();
        add(new SendDocumentForProcessingFeature(inbox, sdDto)).trigger();
        //In Progress document status
        add(new VerifyDocNotPresentInSourceGroupDropdownFeature(inbox, GROUP2, StorageFileName.CIOMS.getName())).trigger();
        add(new RecognizeDocumentInEphesoftFrameFeature()).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        SDDto extracted = SOQLHelpers.getSourceDocumentsByInboxId(inbox.getId(), UserType.STANDARD_USER)
                .stream()
                .filter(sd -> sd.getDocumentStatus().equals("Extracted"))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("No extracted document found"));
        //Extracted document status
        add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP3, Collections.singletonList(extracted.getFileName()), true)).trigger();
        add(new UngroupSDFeature(inbox, GROUP3, extracted.getFileName())).trigger();
        add(new AddDocumentToSourceGroupFeature(inbox, GROUP3, extracted.getFileName())).trigger();
        //Completed document status
        add(new AddDocumentToSourceGroupFeature(inbox, GROUP2, StorageFileName.CIOMS.getName())).trigger();
        add(new AcceptSourceGroupFeature(inbox, GROUP2)).trigger();
        add(new VerifyIntakeCreatedFeature(GROUP2, 2)).trigger();
    }
}