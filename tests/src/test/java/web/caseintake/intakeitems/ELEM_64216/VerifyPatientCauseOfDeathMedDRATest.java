package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.picklists.EventOutcomeSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static domain.web.pageobjects.overlays.caseintake.itemoverlay.CaseEventOverlay.CaseEventOverlayFields.RESULTS_IN_DEATH;

public class VerifyPatientCauseOfDeathMedDRATest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-65296"), @TmsLink("ELEM-65297")})
    @Description("MedDRA | 'Patient' -> 'Cause of Death / Autopsy' sub-section -> 'Description As Reported' field " +
            "populated by selected LLT term after MedDRA manual coding")
    @Test
    public void verifyPatientCauseOfDeathMedDRATest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillPatientComponentFeature(intake, PatientComponentModel.builder().build()))
                .add(new FillEventWithCheckboxesFeature(intake, List.of(RESULTS_IN_DEATH)))
                .add(new FillEventsComponentFeature(intake, getEventModel()))
                .add(new EditPatientComponentFeature(intake, getPatientModel()))
                .add(new OpenPatientRelatedListFeature(intake))
                .add(new VerifyCauseOfDeathAutopsyFeature(intake, true, getDescriptionAsReportedModel()))
                .add(new VerifyCauseOfDeathAutopsyFeature(intake, false, getDescriptionAsReportedModel()))
                .trigger();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .wasAnAutopsyPerformed("Yes")
                .build();
    }

    private EventComponentModel getEventModel() {
        return EventComponentModel.builder()
                .outcome(EventOutcomeSnowflake.FATAL)
                .build();
    }


    private ProductComponentModel getDescriptionAsReportedModel() {
        return ProductComponentModel.builder()
                .descriptionAsReported(EventEncodingTerms.FEVER)
                .build();
    }
}