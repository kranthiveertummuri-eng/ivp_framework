package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.EventEncodingTerms;
import data.models.caseintake.ParentComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.FillParentComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenParentRelatedListFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyParentMedicalHistoryFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyParentMedicalHistoryMedDRATest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-64937"), @TmsLink("ELEM-65130")})
    @Description("MedDRA | 'Parent -> 'Parent's Medical History' sub-section -> 'Condition as Reported' field value " +
            "entered by User is not overwritten after MedDRA manual coding")
    @Test
    public void verifyParentMedicalHistoryMedDRAFieldTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillParentComponentFeature(intake, getParentModel()))
                .add(new OpenParentRelatedListFeature(intake))
                .add(new VerifyParentMedicalHistoryFeature(intake, true, getConditionAsReportedModel()))
                .add(new VerifyParentMedicalHistoryFeature(intake, false, getConditionAsReportedModel()))
                .trigger();
    }

    private ParentComponentModel getParentModel() {
        return ParentComponentModel.builder()
                .build();
    }

    private ProductComponentModel getConditionAsReportedModel() {
        return ProductComponentModel.builder()
                .conditionAsReported(EventEncodingTerms.FEVER)
                .build();
    }
}