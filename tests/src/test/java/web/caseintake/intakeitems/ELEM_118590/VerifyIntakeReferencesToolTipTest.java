package web.caseintake.intakeitems.ELEM_118590;

import com.codeborne.selenide.Selenide;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeReferenceComponentToolTipFeature;
import domain.web.featuresimpl.caseprocessing.ChangeOwnerFromCaseRecordFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseReferenceComponentToolTipFeature;
import helpers.IntakeItemsHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ItemsCategory.ALL_CASES;
import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ItemsCategory.AUTOMATION;


public class VerifyIntakeReferencesToolTipTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-118966"), @TmsLink("ELEM-118986")})
    @Description("CI&CP | Manual Intake | Attachments/References | Remove Tool Tip for \"Reference ID\" and \"Notes\"")
    @Test(groups= {"ELEM-118966", "ELEM-118986", "Smoke", "Sanity", "Regression", "Formal", "SanityV7"})
    public void verifyIntakeReferencesToolTipTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new VerifyIntakeReferenceComponentToolTipFeature(intakeItemModel))
                .add(new CreateNewCaseFromIntakeFeature(intakeItemModel))
                .trigger();
        Selenide.sleep(10000);
        InboxComponentModel intake = getUpdatedIntakeModel();
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        UserModel userCP = new ConsumerUserDataRepo().getCPSupervisorUser();
        add(new ChangeOwnerFromCaseRecordFeature(caseModel, userCP.getUserFullName(), ALL_CASES))
                .add(new VerifyCaseReferenceComponentToolTipFeature(caseModel))
                .triggerCP(userCP);
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .countryOfIncidence(US)
                .build();
    }
}