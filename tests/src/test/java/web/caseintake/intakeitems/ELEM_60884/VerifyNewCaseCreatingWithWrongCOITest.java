package web.caseintake.intakeitems.ELEM_60884;

import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCountryOfIncidenceRuleFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyModalWindowErrorFromIntakeFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.dto.CaseErrorWarningDto;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import utils.RandomUtil;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.CaseErrors.COUNTRY_OF_INCIDENCE_IS_MISSING;
import static data.picklists.CountrySnowflake.US;

public class VerifyNewCaseCreatingWithWrongCOITest extends CIBaseWebTest {


    @TmsLinks({@TmsLink("ELEM-61694")})
    @Description("Verify error message after creating new Case with wrong COI rule")
    @Test
    public void verifyNewCaseCreatingWithWrongCOITest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillReportersFeature(intake, getReporterWithoutCountryModel()))
                .add(new VerifyCountryOfIncidenceRuleFeature(intake, getCaseErrorModel(), getCaseOverviewModel(), true))
                .add(new VerifyModalWindowErrorFromIntakeFeature(intake, "Please fix all business errors before creating a new case"))
                .trigger();
    }

    private ReportersComponentModel getReporterWithoutCountryModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .firstName(RandomUtil.getRandomString(5))
                .lastName(RandomUtil.getRandomString(5))
                .phoneNumberNFValue("1")
                .build();
    }

    private CaseComponentModel getCaseOverviewModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(US)
                .build();
    }

    private CaseErrorWarningDto getCaseErrorModel() {
        return CaseErrorWarningDto.builder()
                .section("Case")
                .message(COUNTRY_OF_INCIDENCE_IS_MISSING.getName())
                .build();
    }
}