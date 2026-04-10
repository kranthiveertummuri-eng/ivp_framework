package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import domain.web.featuresimpl.caseintake.intakeitems.FillNarrativeAndCaseCommentsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenNarrativeCaseCommentsCFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCompanyDiagnosisMedDRAFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.NarrativeCaseCommentsModel;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyCompanyDiagnosisMedDRATest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-65156"), @TmsLink("ELEM-65157")})
    @Description("MedDRA | 'Narrative and Case Comments' -> 'Company Diagnosis' sub-section -> 'Company Diagnosis' " +
            "field value entered by User is not overwritten after MedDRA manual coding")
    @Test
    public void verifyCompanyDiagnosisMedDRATest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillNarrativeAndCaseCommentsFeature(intake, NarrativeCaseCommentsModel.builder().build()))
                .add(new OpenNarrativeCaseCommentsCFeature(intake))
                .add(new VerifyCompanyDiagnosisMedDRAFeature(intake, true, getCompanyDiagnosisModel()))
                .add(new VerifyCompanyDiagnosisMedDRAFeature(intake, false, getCompanyDiagnosisModel()))
                .trigger();
    }

    private ProductComponentModel getCompanyDiagnosisModel() {
        return ProductComponentModel.builder()
                .companyDiagnosis(EventEncodingTerms.FEVER)
                .build();
    }
}