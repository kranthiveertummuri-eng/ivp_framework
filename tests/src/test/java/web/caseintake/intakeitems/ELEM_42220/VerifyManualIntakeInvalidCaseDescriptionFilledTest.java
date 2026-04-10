package web.caseintake.intakeitems.ELEM_42220;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyManualIntakeInvalidCaseDescriptionFilledFeature;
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

public class VerifyManualIntakeInvalidCaseDescriptionFilledTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-43447"), @TmsLink("ELEM-43442"), @TmsLink("ELEM-43440")})
    @Description("Intake manual creation -> \"Case Validity\"='Invalid Case', \"Invalid Justification\"='Other' -> \"Invalid Case Description\" field is populated" +
            " -> 'Save' button Clicked -> \"Invalid Case Description\" field has corresponding value on Intake page layout")
    @Test
    public void verifyOnManualIntakeInvalidCaseDescriptionFilledTest() {
        add(new VerifyManualIntakeInvalidCaseDescriptionFilledFeature(getMandatoryModel(), getModelsList()))
                .trigger();
    }

    private InitialFollowUpComponentModel getMandatoryModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getCurrentDate())
                .centralReceiptDate(DateHelper.getCurrentDate())
                .build();
    }

    private List<CaseComponentModel> getModelsList() {
        return CaseOverviewModelProvider.getFilledOverviewList();
    }

}