package web.caseintake.intakeitems.ELEM_118590;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeReferenceComponentToolTipFeature;
import domain.web.featuresimpl.caseprocessing.ChangeOwnerFromCaseRecordFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseReferenceComponentToolTipFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.picklists.CountrySnowflake.US;
import static data.picklists.DocumentExtractionStatusCIIB.COMPLETE;
import static java.time.Duration.ofMinutes;
import static web.caseintake.helpers.InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem;

public class VerifyEmailIntakeReferencesToolTipTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-118981"), @TmsLink("ELEM-119011")})
    @Description("CI&CP | Email Intake | Attachments/References | Remove Tool Tip for \"Reference ID\" and \"Notes\"")
    @Test(groups= {"Regression", "Formal"})
    public void verifyEmailIntakeReferencesToolTipTest() {
        InboxComponentModel intakeItemModel = createRealGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(intakeItemModel, getSDModel1()))
                .add(new ValidateDocumentInEphesoftFrameFeature(intakeItemModel, getSDModel1()))
                .add(new WaitForDesiredTimeToGetInboxProcessedFeature(intakeItemModel, getSDModel1(), ofMinutes(15)))
                .add(new AddMultipleDocumentsToSourceGroupFeature(intakeItemModel, GROUP1, 1))
                .add(new AcceptSourceGroupFeature(intakeItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new VerifyIntakeReferenceComponentToolTipFeature(intakeItemModel))
                .add(new CreateNewCaseFromIntakeFeature(intakeItemModel))
                .trigger();
        Selenide.sleep(10000);
        InboxComponentModel intake = getUpdatedIntakeModel();
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        UserModel userCP = new ConsumerUserDataRepo().getCPSupervisorUser();
        add(new ChangeOwnerFromCaseRecordFeature(caseModel, userCP.getUserFullName()))
                .add(new VerifyCaseReferenceComponentToolTipFeature(caseModel))
                .triggerCP(userCP);
    }

    private SDDto getSDModel1() {
        return SDDto.builder()
                .fileName(StorageFileName.CIOMS.getName())
                .documentStatus(COMPLETE.getName())
                .build();
    }
    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(US)
                .build();
    }
}