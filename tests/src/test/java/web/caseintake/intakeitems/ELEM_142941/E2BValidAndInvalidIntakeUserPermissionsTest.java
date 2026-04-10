package web.caseintake.intakeitems.ELEM_142941;


import data.enums.AppUser;
import data.enums.caseintake.Button;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.StudyComponentModel;
import data.picklists.CountrySnowflake;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.Button.DUPLICATE_SEARCH;
import static data.enums.caseintake.Button.EDIT;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG;
import static data.enums.caseintake.StorageFileName.R2_FDA_WITHOUT_STUDY;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class E2BValidAndInvalidIntakeUserPermissionsTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    @TmsLinks({@TmsLink("ELEM-145516")})
    @Description("[U] Case Intake | Full IVP - True | E2B Intake | Verify valid and invalid intake User permissions into Case intake app")
    @Test(groups = {"ELEM-145516","Formal", "SanityV7", "V7.2"})
    public void e2BValidAndInvalidIntakeUserPermissionsTest() {
        File file = getUniqueE2bR2Form(R2_FDA_WITHOUT_STUDY);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new VerifyIntakeButtonsEnabledFeature(intake, getEnabledButtons(), true))
                .add(new MarkIntakeInvalidFeature(InboxInvalidReason.NOT_VALID_AE_INFORMATION, false))
                .add(new MarkIntakeValidFeature(intake))
                .add(new VerifyIntakeButtonsEnabledFeature(intake, getEnabledButtons(), true))
                .add(new FillStudyComponentUsingBrowserFeature(intake,getStudyModel(),1))
                .add(new FillProductUsingManualBrowserFeature(intake, getProductCPDCoded(), true))
                .triggerWithoutLogin();
    }

    private List<Button> getEnabledButtons() {
        return List.of(DUPLICATE_SEARCH, EDIT);
    }

    private StudyComponentModel getStudyModel() {
        return StudyComponentModel.builder()
                .protocolId("WNDG002")
                .build();
    }
    private ProductComponentModel getProductCPDCoded() {
        return ProductComponentModel.builder()
                .productNameAsReported(WONDER_DRUG)
                .country(CountrySnowflake.US)
                .build();
    }
}