package web.caseintake.intakeitems.ELEM_60884;

import data.dto.CaseErrorWarningDto;
import data.enums.AppUser;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewIntakeAndVerifyCOIFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.CaseErrors.COUNTRY_OF_INCIDENCE_IS_MISSING;

public class VerifyCOIRuleAfterIntakeCreationTest extends CIBaseWebTest {


    @TmsLinks({@TmsLink("ELEM-61701"), @TmsLink("ELEM-61696")})
    @Description("Rules for COI as mandatory field before Case creation")
    @Test
    public void createIntakeAndVerifyCOIRuleTest() {
        add(new CreateNewIntakeAndVerifyCOIFeature(getCaseErrorModel(), AppUser.US_GLOBAL_INTAKE_USER_1))
                .trigger();
    }


    private CaseErrorWarningDto getCaseErrorModel() {
        return CaseErrorWarningDto.builder()
                .section("Case")
                .message(COUNTRY_OF_INCIDENCE_IS_MISSING.getName())
                .build();
    }
}