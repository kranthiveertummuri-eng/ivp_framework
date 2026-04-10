package web.caseintake.intakeitems.ELEM_68633;

import domain.web.featuresimpl.caseintake.intakeitems.EditReporterSectionFeature;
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

public class VerifyEditingContactForCorrespondenceTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-68883"), @TmsLink("ELEM-68884")})
    @Description("Intake page layout -> Intake form -> \"Reporters\" section -> \"Contact for Correspondence\" " +
            "field = \"No\" by default when the first related record was created")
    @Test
    public void verifyEditingContactForCorrespondenceTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillReportersFeature(intake, getNoneReporterModel()))
                .add(new VerifyReporterSectionContactForCorrespondenceFeature(intake, getNoReporterModel()))
                .add(new EditReporterSectionFeature(intake, getYesReporterModel()))
                .add(new VerifyReporterSectionContactForCorrespondenceFeature(intake, getYesReporterModel()))
                .add(new EditReporterSectionFeature(intake, getDoNotContactReporterModel()))
                .add(new VerifyReporterSectionContactForCorrespondenceFeature(intake, getDoNotContactReporterModel()))
                .trigger();
    }

    private ReportersComponentModel getYesReporterModel() {
        return ReportersComponentModel.builder()
                .contactCorrespondence("Yes")
                .build();
    }

    private ReportersComponentModel getNoneReporterModel() {
        return ReportersComponentModel.builder()
                .build();
    }

    private ReportersComponentModel getDoNotContactReporterModel() {
        return ReportersComponentModel.builder()
                .contactCorrespondence("Do not contact")
                .build();
    }

    private ReportersComponentModel getNoReporterModel() {
        return ReportersComponentModel.builder()
                .contactCorrespondence("No")
                .build();
    }
}