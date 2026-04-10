package web.caseintake.smokeconfluence;

import data.models.caseintake.*;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillParentComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.pii.FillNarrativeAndCaseCommentFeature;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CountrySnowflake.US;

public class CreateCSRRecordTest extends CIBaseWebTest {

    private String FIRST_NAME = RandomString.make(5);
    @TmsLink("5")
    @Description("Verify Reporter, Patient, Parent and Narrative and Comment sections")
    @Test
    public void createCSRRecordTest() {
        add(new CreateIntakeManuallyFeature(getCaseModel())).trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillPatientComponentFeature(intake, getPatientModel()))
                .add(new FillReportersFeature(intake, getReporterModel()))
                .add(new FillNarrativeAndCaseCommentFeature(intake, RandomString.make(5)))
                .add(new FillParentComponentFeature(intake, getParentModel()))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .build();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName(FIRST_NAME)
                .build();
    }

    private ParentComponentModel getParentModel() {
        return ParentComponentModel.builder()
                .build();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .country(US)
                .build();
    }
}
