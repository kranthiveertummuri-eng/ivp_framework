package web.caseintake.intakeitems.ELEM_43643;

import domain.web.featuresimpl.caseintake.intakeitems.EditReporterSectionFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeCaseOverviewFieldsFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CountrySnowflake.*;

public class VerifyCountryOfIncidenceUpdatedTest extends CIBaseWebTest {
    private InboxComponentModel intakeItemModel;

    @TmsLinks({@TmsLink("ELEM-44883"), @TmsLink("ELEM-44863"), @TmsLink("ELEM-44873")})
    @Description("Verify that user is able to update and not update Country of Incidence field value.")
    @Test
    public void verifyCountryOfIncidenceUpdatedTest() {
        intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillReportersFeature(intakeItemModel, getReportersModel()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(intakeItemModel, getCOModel()))
                .add(new FillCaseOverviewComponentFeature(intakeItemModel, getCountryModel()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(intakeItemModel, getCountryModel()))
                .add(new EditReporterSectionFeature(intakeItemModel, getNewReporterCountryModel()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(intakeItemModel, getCountryModel()))
                .add(new FillReportersFeature(intakeItemModel, getNewReporterModel()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(intakeItemModel, getCountryModel()))
                .trigger();
    }

    private ReportersComponentModel getReportersModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .country(UA)
                .build();
    }

    private CaseComponentModel getCOModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(UA)
                .build();
    }

    private CaseComponentModel getCountryModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(BE)
                .build();
    }

    private ReportersComponentModel getNewReporterCountryModel() {
        return ReportersComponentModel.builder()
                .country(AL)
                .build();
    }

    private ReportersComponentModel getNewReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(false)
                .country(GR)
                .build();
    }
}