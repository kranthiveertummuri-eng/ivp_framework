package web.caseintake.intakeitems.ELEM_42220;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyManualIntakeCaseValidityDisabledFeature;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.CaseOverviewModelProvider;
import data.models.caseintake.InitialFollowUpComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

public class VerifyManualIntakeInvalidCasesDisabledTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-25721"), @TmsLink("ELEM-25716")})
    @Description("Intake record manual creation -> 'Case Overview' section -> \"Invalid Justification\" and " +
            "\"Invalid Case Description\" fields are disabled if \"Case Validity\" != 'Invalid Case'")
    @Test
    public void verifyOnManualIntakeInvalidCasesDisabledTest() {
        add(new VerifyManualIntakeCaseValidityDisabledFeature(getMandatoryModel(), getModels()))
                .trigger();
    }

    private InitialFollowUpComponentModel getMandatoryModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getCurrentDate())
                .centralReceiptDate(DateHelper.getCurrentDate())
                .build();
    }

    private List<CaseComponentModel> getModels() {
        return CaseOverviewModelProvider.getEnabledList();
    }


}