package web.caseintake.intakeitems.ELEM_50459;

import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeCaseOverviewFieldsFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyCaseTypePopulatedTest extends CIBaseWebTest {
    private InboxComponentModel intakeItemModel;

    @TmsLinks(@TmsLink("ELEM-7692"))
    @Description("Field Case Type auto-populated on the page layout of the manually" +
            " created Intake record when the field \"Case Category\" was filled by the user")
    @Test
    public void verifyCaseTypePopulatedTest() {
        intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(intakeItemModel, getVerifiedModel()))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(CaseCategorySnowflake.SOLICITED_LITERATURE)
                .build();
    }

    private CaseComponentModel getVerifiedModel() {
        return CaseComponentModel.builder()
                .caseType(CaseTypeSnowflake.SOLICITED)
                .build();
    }
}