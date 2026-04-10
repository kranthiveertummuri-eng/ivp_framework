package web.caseintake.intakeitems.ELEM_60884;

import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCountryOfIncidenceRuleFeature;
import helpers.IntakeItemsHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.dto.CaseErrorWarningDto;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.RandomUtil;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CountrySnowflake.US;

public class VerifyCountryOfIncidenceFromNewCaseTest extends CIBaseWebTest {


    @TmsLinks({@TmsLink("ELEM-61699")})
    @Description("COI pulled from primary reporter and updated later")
    @Test
    public void verifyCountryFromNewCaseTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillReportersFeature(intake, getPrimaryReporterWithCountryModel()))
                .add(new VerifyCountryOfIncidenceRuleFeature(intake, getCaseErrorModel(), getCaseOverviewModel(), false))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .trigger();

        Assert.assertEquals(SOQLHelpers.getCountryOfIncidenceByIntakeId(intake.getId()),
                getPrimaryReporterWithCountryModel().getCountry().getLabelLocalized(), "Country of incidence is wrong!");
    }

    private ReportersComponentModel getPrimaryReporterWithCountryModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .country(US)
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
                .build();
    }
}