package web.caseintake.intakeitems.ELEM_68633;

import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyReporterSectionContactForCorrespondenceFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyContactForCorrespondenceYesValueTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-75127")})
    @Description("Intake page layout -> Intake form -> \"Reporters\" section -> \"Contact for Correspondence\" " +
            "field = \"Yes\" when the first related record was created with 'Yes' value")
    @Test
    public void verifyContactForCorrespondenceYesValueTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillReportersFeature(intake, getYesReporterModel()))
                .add(new VerifyReporterSectionContactForCorrespondenceFeature(intake, getYesReporterModel()))
                .trigger();
    }

    private ReportersComponentModel getYesReporterModel() {
        return ReportersComponentModel.builder()
                .contactCorrespondence("Yes")
                .build();
    }
}