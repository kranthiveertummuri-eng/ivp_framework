package web.Technetium.CI.E2B.V_8_1;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InitialFollowUp;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInitialFollowUpFieldsFullViewFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import utils.DateUtil;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR2EmaNewForm;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class ELEM_167205_CI_E2B_R2_VerifyLRD_MRD_CRDInIntake extends NoLoginWebTest {

    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-167205")})
    @Description("E2B | R2 | Verify LRD, MRD, CRD displayed in intake as per \"Inbox creation Date\" configuration for sender PTY-242")
    @Test(groups = {"ELEM-167205", "Formal", "V8", "Regression"})
    public void ELEM_167205_CI_E2B_R2_VerifyLRD_MRD_CRDInIntake() {
        File file = getUniqueE2bR2Form(StorageFileName.E2B_ELEM_167205, "CDE_TEST_VAL2", "IQVIA_E2B_VAL2");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER)).trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new VerifyInitialFollowUpFieldsFullViewFeature(getInitialFollowUpModel())).trigger();
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .build();
    }


    private InitialFollowUpComponentModel getInitialFollowUpModel(){
        return InitialFollowUpComponentModel.builder()
                .initialFollowUp(InitialFollowUp.INITIAL)
                .localReceiptDate(DateUtil.getTodayDateInGivenFormatAndTimeZone("dd-MMM-yyy", "UTC").toUpperCase())
                .centralReceiptDate(DateUtil.getTodayDateInGivenFormatAndTimeZone("dd-MMM-yyy", "UTC").toUpperCase())
                .manufacturerReceiptDate(DateUtil.getTodayDateInGivenFormatAndTimeZone("dd-MMM-yyy", "UTC").toUpperCase())
                .build();
    }
}
