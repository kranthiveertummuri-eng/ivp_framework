package web.actinium.v8;

import data.constans.UIStrings;
import data.dto.LocalProductVaccineBooleanDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseprocessing.LocalProductVaccineModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseprocessing.ClickLocalManagementInNavigationMenuFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.localmanagement.ClickCaseInGridThatContainsCellOnLocalManagementPage;
import domain.web.featuresimpl.caseprocessing.localmanagement.VerifyLocalProductVaccineAllFields;
import domain.web.featuresimpl.caseprocessing.localmanagement.VerifyLocalProductVaccineFieldsEnabledFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

@Listeners(utils.TestListener.class)
public class ELEM_158109_CP_VerifyAddingUpdatingLocalFieldsWithPiiFlagOnOff extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private final String productNameAsReportedVaccine = ProductEncodingTerms.COVISHIELD;
    private final String productNameVaccine = ProductEncodingTerms.VAXZEVRIA;
    private LocalProductVaccineBooleanDto localProductVaccineBooleanDtoPIIAllowed;
    private LocalProductVaccineBooleanDto localProductVaccineBooleanDtoPIIProtected;
    private LocalProductVaccineModel localProductVaccineModelPIIAllowed;
    private LocalProductVaccineModel localProductVaccineModelPIIProtected;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158109_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)

                .build();

        localProductVaccineBooleanDtoPIIAllowed = LocalProductVaccineBooleanDto.builder()
                .vaccineAdminsteredBy(true)
                .title(true)
                .firstName(true)
                .middleName(true)
                .lastName(true)
                .build();

        localProductVaccineBooleanDtoPIIProtected = LocalProductVaccineBooleanDto.builder()
                .vaccineAdminsteredBy(false)
                .title(false)
                .firstName(false)
                .middleName(false)
                .lastName(false)
                .build();

        localProductVaccineModelPIIAllowed = LocalProductVaccineModel.builder()
                .title(UIStrings.EMPTY_STRING)
                .firstName(UIStrings.EMPTY_STRING)
                .middleName(UIStrings.EMPTY_STRING)
                .lastName(UIStrings.EMPTY_STRING)
                .build();

        localProductVaccineModelPIIProtected = LocalProductVaccineModel.builder()
                .title(UIStrings.PROTECTED)
                .firstName(UIStrings.PROTECTED)
                .middleName(UIStrings.PROTECTED)
                .lastName(UIStrings.PROTECTED)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-158109")})
    @Test(groups = {"ELEM-158109", "Actinium_Sanity", "Sanity", "Actinium_Formal", "Actinium_v8"},
            alwaysRun = true, description = "CP | Verify Adding/updating local fields with PII flag ON & OFF")
    public void ELEM_158109_CP_VerifyAddingUpdatingLocalFieldsWithPiiFlagOnOff() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new EncodeProductViaEnter_Impl(productNameAsReportedVaccine)).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.COUNTRY_OF_INCIDENCE__LOWERCASE_OF, CountrySnowflake.US.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyLocalProductVaccineAllFields(productNameAsReportedVaccine, productNameVaccine, localProductVaccineModelPIIAllowed)).trigger();
        add(new VerifyLocalProductVaccineFieldsEnabledFeature(productNameAsReportedVaccine, productNameVaccine, localProductVaccineBooleanDtoPIIAllowed)).trigger();

        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_2, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(caseModel.getCaseId(), false)).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.COUNTRY_OF_INCIDENCE__LOWERCASE_OF, CountrySnowflake.US.getLabelLocalized())).trigger();
        add(new VerifyLocalProductVaccineAllFields(productNameAsReportedVaccine, productNameVaccine, localProductVaccineModelPIIProtected)).trigger();

    }
}
