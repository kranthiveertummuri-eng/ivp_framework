package web.caseintake.intakeitems.ELEM_111258;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeCaseOverviewFieldsFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseOverviewFieldsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;


public class VerifyOtherSeriousCheckboxCheckedForE2BR3Test extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-111558")})
    @Description("Verify if the value of \"E.i.3.2f - Other Medically Important Condition\" is true then \"Other Serious\" checkbox should be checked")
    @Test(groups = {"ELEM-111558", "SanityV7"})
    public void verifyOtherSeriousCheckboxForE2BR3Test() {
 File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_EMA_MED_IMPORTANT);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(inboxItemModel), expectedE2BData()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);

        InboxComponentModel intakeModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);

        add(new ChangeOwnerFromIntakeRecordFeature(intakeModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(intakeModel, expectedCaseModel()))
                .add(new CreateNewCaseFromIntakeFeature(intakeModel))
                .triggerWithoutLogin();
        String caseNumber = SOQLHelpers.getSafetyCaseIdByIntake(intakeModel.getId(), UserType.EU_STANDARD_USER);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByCaseNumber(caseNumber, UserType.CI_CP_EU_GLOBAL);
        add(new Logout_Impl())
                .add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_GBL_USER, SfAppName.CASE_PROCESSING))
                .add(new VerifyCaseOverviewFieldsFeature(caseModel, expectedCaseModel()))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private Map<String, String> expectedE2BData() {
        return Map.of("E.i.3.2f", "true");
    }

    private CaseComponentModel expectedCaseModel() {
        return CaseComponentModel.builder()
                .otherSerious(false)
                .medicallySignificant(true)
                .build();
    }
}
