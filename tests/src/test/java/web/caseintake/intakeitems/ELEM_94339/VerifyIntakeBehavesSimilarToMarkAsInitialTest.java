package web.caseintake.intakeitems.ELEM_94339;

import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseintake.search.GlobalSearchFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.US;

public class VerifyIntakeBehavesSimilarToMarkAsInitialTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-99711")})
    @Description("Intake Only Mode || Pending As Initial || The Intakes should behave to similar to Marked As Initial")
    @Test(enabled = false)
    public void verifyIntakeBehavesSimilarToMarkAsInitialTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new CreateCaseManuallyFromIntakeInCIOnlyModeFeature(intakeItemModel))
                .add(new SearchForIntakeFeature(intakeItemModel))
                .add(new GlobalSearchFeature(intakeItemModel.getIntakeItem()))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .isOverrideSeriousnessChecked(true)
                .isMedicallySignificant(true)
                .countryOfIncidence(US)
                .build();
    }
}
