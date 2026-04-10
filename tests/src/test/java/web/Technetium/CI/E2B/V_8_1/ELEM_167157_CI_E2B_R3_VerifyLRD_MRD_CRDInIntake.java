package web.Technetium.CI.E2B.V_8_1;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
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
import utils.FileUtil;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR2Form;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class ELEM_167157_CI_E2B_R3_VerifyLRD_MRD_CRDInIntake extends NoLoginWebTest {

    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-167157")})
    @Description("E2B | R3 | Verify LRD, MRD, CRD displayed in intake as per \"Inbox creation Date, Batch Transmission Date and Message Creation Date\" configuration for sender PTY-305")
    @Test(groups = {"ELEM-167157", "Formal", "V8", "Regression"})
    public void ELEM_167157_CI_E2B_R3_VerifyLRD_MRD_CRDInIntake() {
        File file = getUniqueE2bR3NewForm(StorageFileName.E2B_ELEM_167157, "PTY-EU-R3-EMAIL", "IQVIA_E2B_DEV");
        inboxItemModel = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER)).trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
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
                .centralReceiptDate("14-DEC-2010")
                .manufacturerReceiptDate("14-JUL-2014")
                .build();
    }
}
