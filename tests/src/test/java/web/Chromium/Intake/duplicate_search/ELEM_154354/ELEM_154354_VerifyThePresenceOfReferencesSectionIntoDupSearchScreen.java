package web.Chromium.Intake.duplicate_search.ELEM_154354;

import data.dto.DuplicateSearchScreenDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.duplicatesearch.CheckIncludeAllReferencesAndVerifyDisplayedMessageFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.UncheckIncludeAllReferencesAndVerifyDisplayedMessageFeature;
import domain.web.featuresimpl.caseintake.intakeitems.LaunchDuplicateSearch;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyDuplicateSearchCheckboxesFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyDuplicateSearchFieldsDisplayedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import static data.constans.UIStrings.*;
import static helpers.EnvironmentHelper.ENV;


public class ELEM_154354_VerifyThePresenceOfReferencesSectionIntoDupSearchScreen extends NoLoginWebTest {

    private String intakeId;
    private DuplicateSearchScreenDto duplicateSearchScreenDtoFieldLabels;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_154354() {
        intakeId = String.valueOf(TestData.csvMap.get("ELEM-154354-INTAKE01").getINTAKE_ID().get(0));

        duplicateSearchScreenDtoFieldLabels = DuplicateSearchScreenDto.builder()
                .referenceType(TYPE)
                .referenceID(REFERENCE_ID)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-154354")})
    @Description("[U] Dup search | Include All References | Verify the presence of References section into Dup search screen")
    @Test(groups = {"ELEM-154354", "Smoke", "V8", "English", "Duplicate Search"})
    public void ELEM_154354_VerifyThePresenceOfReferencesSectionIntoDupSearchScreen() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new VerifyDuplicateSearchCheckboxesFeature()).trigger();
        add(new VerifyDuplicateSearchFieldsDisplayedFeature(duplicateSearchScreenDtoFieldLabels)).trigger();
        add(new CheckIncludeAllReferencesAndVerifyDisplayedMessageFeature()).trigger();
        add(new UncheckIncludeAllReferencesAndVerifyDisplayedMessageFeature()).trigger();
        add(new VerifyDuplicateSearchFieldsDisplayedFeature(duplicateSearchScreenDtoFieldLabels)).trigger();
    }
}