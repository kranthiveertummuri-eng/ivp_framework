package web.caseintake.intakeitems.ELEM_142941;


import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.Button;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.StudyComponentModel;
import data.picklists.CountrySnowflake;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.Button.DUPLICATE_SEARCH;
import static data.enums.caseintake.Button.EDIT;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;


public class EmailValidAndInvalidIntakeUserPermissionsTest extends CIBaseWebTest {
    SDDto sdDto;

    @TmsLinks({@TmsLink("ELEM-145517")})
    @Description("[U] Case Intake | Full IVP - True | Email Intake | Verify valid and invalid intake User permissions into Case intake app")
    @Test(groups = {"ELEM-145517", "Formal", "Regression", "V7.2"})
    public void emailValidAndInvalidIntakeUserPermissionsTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .trigger();

        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inbox, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyIntakeButtonsEnabledFeature(intake, getEnabledButtons(), true))
                .add(new MarkIntakeInvalidFeature(intake, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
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