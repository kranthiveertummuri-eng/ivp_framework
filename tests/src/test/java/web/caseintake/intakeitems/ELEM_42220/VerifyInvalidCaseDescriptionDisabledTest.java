package web.caseintake.intakeitems.ELEM_42220;

import data.picklists.CaseValidity;
import data.picklists.InvalidJustificationSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseOverviewEnabledFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyInvalidCaseDescriptionDisabledTest extends CIBaseWebTest {
    private InboxComponentModel intakeItemModel;

    @TmsLinks(@TmsLink("ELEM-43433"))
    @Description("Intake/CSR form: \"Case Validity\" = 'Invalid Case', \"Invalid Justification\" " +
            "field has value != 'Other' -> \"Invalid Case Description\" field is disabled")
    @Test
    public void verifyInvalidCaseDescriptionDisabledTest() {
        intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new VerifyCaseOverviewEnabledFeature(intakeItemModel, getVerifiedModel(), true, false))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.INVALID_CASE)
                .invalidJustification(InvalidJustificationSnowflake.EVENT_INFORMATION_MISSING)
                .build();
    }

    private CaseComponentModel getVerifiedModel() {
        return CaseComponentModel.builder()
                .invalidCaseDescription("")
                .build();
    }
}