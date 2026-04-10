package web.caseintake.intakeitems.ELEM_111258;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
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

import static utils.E2bFormUtil.getUniqueE2bR2PlusForm;


public class VerifyOtherSeriousCheckboxCheckedForE2BR2Test extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-111596")})
    @Description("Verify if that when value is 1 in A.1.5.2 seriousnessother, then \"Other Serious\" checkbox should be checked on case overview section")
    @Test(groups = {"ELEM-111596", "SanityV7"})
    public void verifyOtherSeriousCheckboxForE2BR2Test() {
        UserModel cpSupervisor = new ConsumerUserDataRepo().getCPSupervisorUser();
        File file = getUniqueE2bR2PlusForm();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(inboxItemModel), expectedE2BData()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger();

        InboxComponentModel intakeModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);

        add(new ChangeOwnerFromIntakeRecordFeature(intakeModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(intakeModel, expectedCaseModel()))
                .add(new CreateNewCaseFromIntakeFeature(intakeModel))
                .triggerWithoutLogin();
        String caseNumber = SOQLHelpers.getSafetyCaseIdByIntake(intakeModel.getId(), UserType.STANDARD_USER);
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
        return Map.of("Other Medically Important Condition", "Yes");
    }

    private CaseComponentModel expectedCaseModel() {
        return CaseComponentModel.builder()
                .otherSerious(true)
                .build();
    }
}
