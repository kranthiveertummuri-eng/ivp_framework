package web.caseintake.intakeitems.ELEM_118590;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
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
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.picklists.CountrySnowflake.US;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyE2BIntakeReferencesToolTipTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-118984"), @TmsLink("ELEM-119009")})
    @Description("CI&CP | E2B Intake | Attachments/References | Remove Tool Tip for \"Reference ID\" and \"Notes\"")
    @Test(groups= {"Regression", "Formal"})
    public void verifyE2BIntakeReferencesToolTipTest() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel intakeItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new ChangeOwnerFromRecordFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(intakeItemModel, getSDModel()))
                .add(new AcceptAllGroupsFeature(intakeItemModel))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyIntakeReferenceComponentToolTipFeature(intakeItemModel))
                .add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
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

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(US)
                .build();
    }
}