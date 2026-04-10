package web.caseintake.intakeitems.ELEM_43643;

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

import static data.picklists.CountrySnowflake.UA;

public class VerifyCountryOfIncidencePopulatedTest extends CIBaseWebTest {
    private InboxComponentModel intakeItemModel;

    @TmsLinks(@TmsLink("ELEM-44856"))
    @Description("Create Intake record manually - > keep \"Country of Incidence\" field blank - > " +
            "Select country in Reporter section -> check \"Primary Reporter\" checkbox and save - > \"Country of Incidence\"" +
            " shall be populated with data from primary reporter country")
    @Test
    public void verifyCountryOfIncidencePopulatedTest() {
        intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillReportersFeature(intakeItemModel, getReportersModel()))
                .add(new VerifyIntakeCaseOverviewFieldsFeature(intakeItemModel, getCOModel()))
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
}