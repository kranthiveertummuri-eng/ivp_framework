package web.caseintake.smoke.studysecurity;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyNotAvailabilityToStudyGroupFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.StudyComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class AvailabilityToUser1StudyTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("")})
    @Test
    public void verifyAvailabilityStudyToUser1Test() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new VerifyNotAvailabilityToStudyGroupFeature(intake, getStudyModel()))
                .trigger();
    }

    private StudyComponentModel getStudyModel() {
        return StudyComponentModel.builder()
                .protocolId("WNDG003")
                .build();
    }
}
