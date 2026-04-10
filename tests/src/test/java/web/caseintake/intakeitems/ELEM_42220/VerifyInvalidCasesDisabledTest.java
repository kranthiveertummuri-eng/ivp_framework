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

public class VerifyInvalidCasesDisabledTest extends CIBaseWebTest {
    private InboxComponentModel intakeItemModel;

    @TmsLinks({@TmsLink("ELEM-19386"), @TmsLink("ELEM-19388")})
    @Description("Intake/CSR form: Invalid Justification field is enabled and Invalid Case Description" +
            " field is disabled if Case Validity = Invalid Case and disabled if != Invalid Case")
    @Test
    public void verifyInvalidCasesDisabledTest() {
        intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getValidCaseModel()))
                .add(new VerifyCaseOverviewEnabledFeature(intakeItemModel, getVerifiedModel(), false, false))
                .add(new FillCaseOverviewComponentFeature(intakeItemModel, getNonCaseModel()))
                .add(new VerifyCaseOverviewEnabledFeature(intakeItemModel, getVerifiedModel(), false, false))
                .add(new FillCaseOverviewComponentFeature(intakeItemModel, getPassCaseModel()))
                .add(new VerifyCaseOverviewEnabledFeature(intakeItemModel, getVerifiedModel(), false, false))
                .add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new VerifyCaseOverviewEnabledFeature(intakeItemModel, getVerifiedModel(), true, false))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.INVALID_CASE)
                .build();
    }

    private CaseComponentModel getVerifiedModel() {
        return CaseComponentModel.builder()
                .invalidJustification(InvalidJustificationSnowflake.OTHER)
                .invalidCaseDescription("")
                .build();
    }

    private CaseComponentModel getValidCaseModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.VALID_CASE)
                .build();
    }

    private CaseComponentModel getNonCaseModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.NON_CASE)
                .build();
    }

    private CaseComponentModel getPassCaseModel() {
        return CaseComponentModel.builder()
                .caseValidity(CaseValidity.PASS_THROUGH_CASE)
                .build();
    }
}