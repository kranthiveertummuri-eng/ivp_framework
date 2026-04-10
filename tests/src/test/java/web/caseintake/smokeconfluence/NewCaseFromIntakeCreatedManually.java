package web.caseintake.smokeconfluence;

import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CountrySnowflake.US;

public class NewCaseFromIntakeCreatedManually extends CIBaseWebTest {

    @TmsLink("16")
    @Description("Create new Case from manual Intake")
    @Test
    public void newCaseFromIntakeCreatedManually() {
        add(new CreateIntakeManuallyFeature(getCaseOverviewModel())).trigger();

        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getCaseOverviewModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(US)
                .build();
    }
}
