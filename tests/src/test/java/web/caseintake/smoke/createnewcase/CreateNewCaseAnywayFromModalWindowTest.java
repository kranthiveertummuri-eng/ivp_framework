package web.caseintake.smoke.createnewcase;

import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CountrySnowflake.US;

public class CreateNewCaseAnywayFromModalWindowTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink(value = "ELEM-41681")})
    @Description("User tries to create new case from Intake record where data missing in Events, Products, Study sections and 'Seriousness Criteria' checkbox is unchecked-> " +
            "modal window with warning is displayed-> 'Create anyway' button clicked-> New Case is created.")
    @Test(groups = {"ELEM-41681", "Email","Intake","Regression","Smoke", "SmokeV7"})
    public void createNewCaseAnywayFromModalWindowTest() {
        add(new CreateIntakeManuallyFeature(getCaseModel())).trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();
        //TODO add document uploading using attachments section
        add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(US)
                .build();
    }
}