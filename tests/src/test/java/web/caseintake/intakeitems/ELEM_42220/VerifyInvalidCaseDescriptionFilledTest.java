package web.caseintake.intakeitems.ELEM_42220;

import data.picklists.CaseValidity;
import data.picklists.InvalidJustificationSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseOverviewEnabledFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeCaseOverviewFieldsFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyInvalidCaseDescriptionFilledTest extends CIBaseWebTest {
    private InboxComponentModel intakeItemModel;

    @TmsLinks({@TmsLink("ELEM-43437"), @TmsLink("ELEM-43438")})
    @Description("Intake/CSR form: Case Validity = 'Invalid Case', Invalid Justification" +
            "field has value = 'Other' -> User populated Invalid Case Description field and clicked 'Save' button ->" +
            " Invalid Case Description field has corresponding value in View mode")
    @Test
    public void verifyInvalidCaseDescriptionFilledTest() {
        intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new VerifyCaseOverviewEnabledFeature(intakeItemModel, getVerifiedModel(), false, true))
                .add(new FillCaseOverviewComponentFeature(intakeItemModel, getNewModel()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(intakeItemModel, getNewModel()))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.INVALID_CASE)
                .invalidJustification(InvalidJustificationSnowflake.OTHER)
                .build();
    }

    private CaseComponentModel getVerifiedModel() {
        return CaseComponentModel.builder()
                .invalidCaseDescription("")
                .build();
    }

    private CaseComponentModel getNewModel() {
        return CaseComponentModel.builder()
                .invalidCaseDescription("description of Justification")
                .build();
    }
}