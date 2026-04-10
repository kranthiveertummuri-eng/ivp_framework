package web.caseintake.intakeitems.ELEM_111258;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeCaseOverviewFieldsFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseOverviewFieldsFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;


public class VerifyOtherSeriousCheckboxUncheckedForE2BR3Test extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-111591")})
    @Description("Verify if the value of \"E.i.3.2f - Other Medically Important Condition\" is false then \"Other Serious\" checkbox should not be checked")
    @Test(groups = {"Regression"})
    public void verifyOtherSeriousCheckboxForE2BR3Test() {
        UserModel cpSupervisor = new ConsumerUserDataRepo().getCPSupervisorUser();
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_EMA_MED_UNIMPORTANT);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel(inboxItemModel)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(inboxItemModel), expectedE2BData()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);

        InboxComponentModel intakeModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);

        add(new ChangeOwnerFromIntakeRecordFeature(intakeModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(intakeModel, expectedCaseModel()))
                .add(new CreateNewCaseFromIntakeFeature(intakeModel))
                .triggerWithoutLogin();

        String caseNumber = SOQLHelpers.getSafetyCaseIdByIntake(intakeModel.getId(), UserType.EU_STANDARD_USER);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByCaseNumber(caseNumber, UserType.CP_USER);
        add(new VerifyCaseOverviewFieldsFeature(caseModel, expectedCaseModel()))
                .triggerCP(cpSupervisor);
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private Map<String, String> expectedE2BData() {
        return Map.of("E.i.3.2f", "false");
    }

    private CaseComponentModel expectedCaseModel() {
        return CaseComponentModel.builder()
                .otherSerious(false)
                .build();
    }
}
