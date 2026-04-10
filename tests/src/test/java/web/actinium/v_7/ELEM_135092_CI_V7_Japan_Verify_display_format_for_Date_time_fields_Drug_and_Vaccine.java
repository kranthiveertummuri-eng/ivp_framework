package web.actinium.v_7;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.*;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.*;
import domain.web.featuresimpl.caseintake.product.dosageinformation.ClickOnDosageInformationInDosageInformationGridFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.CreateDosageInformationFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.EditDosageInformationFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.VerifyDosageInformationOnDosageInformationDetailsPageFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation.CreateBatchInformationFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation.EditBatchInformationFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation.VerifyBatchInformationOnBatchInformationDetailsPageFeature;
import domain.web.featuresimpl.caseintake.product.qainvestigations.CreateQAInvestigationFeature;
import domain.web.featuresimpl.caseintake.product.qainvestigations.VerifyQAInvestigationOnQAInvestigationDetailsPageFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

@Listeners(utils.TestListener.class)
public class ELEM_135092_CI_V7_Japan_Verify_display_format_for_Date_time_fields_Drug_and_Vaccine extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private String productDrug = ProductEncodingTerms.ANESTHETIC_ETHER_JP;
    private String productVaccine = ProductEncodingTerms.COVISHIELD;
    private String fullDateTime = "2023-05-31 22:00";
    private String fullDate = "2023-05-31";
    private String partialDateMonthYearInput = "2023-05-##";
    private String partialDateMonthYearExpected = "2023-05";
    private String partialDateYearInput = "2022-##-##";
    private String partialDateYearExpected = "2022";
    private ProductComponentModel drugProductComponentModelFullDateTime;
    private ProductComponentModel drugProductComponentModelPartialDateMonthYearInput;
    private ProductComponentModel drugProductComponentModelPartialDateMonthYearExpected;
    private ProductComponentModel drugProductComponentModelPartialDateYearInput;
    private ProductComponentModel drugProductComponentModelPartialDateYearExpected;

    private ProductComponentModel vaccineProductComponentModelFullDateTime;
    private QAInvestigationComponentModel qaInvestigationModelFullDate;
    private DosageComponentModel dosageModelFullDateTime;
    private DosageComponentModel dosageModelPartialDateMonthYearInput;
    private DosageComponentModel dosageModelPartialDateMonthYearExpected;
    private DosageComponentModel dosageModelPartialDateYearInput;
    private DosageComponentModel dosageModelPartialDateYearExpected;
    private BatchInformationComponentModel batchInformationModelFullDate;
    private BatchInformationComponentModel batchInformationModelPartialDateMonthYearInput;
    private BatchInformationComponentModel batchInformationModelPartialDateMonthYearExpected;
    private BatchInformationComponentModel batchInformationModelPartialDateYearInput;
    private BatchInformationComponentModel batchInformationModelPartialDateYearExpected;

    private List<String> invalidDates;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_135092_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        drugProductComponentModelFullDateTime = ProductComponentModel.builder()
                .productNameAsReported(productDrug)
                .firstDose(fullDateTime)
                .lastDose(fullDateTime)
                .build();
        drugProductComponentModelPartialDateMonthYearInput = ProductComponentModel.builder()
                .productNameAsReported(productDrug)
                .firstDose(partialDateMonthYearInput)
                .lastDose(partialDateMonthYearInput)
                .build();
        drugProductComponentModelPartialDateMonthYearExpected = ProductComponentModel.builder()
                .productNameAsReported(productDrug)
                .firstDose(partialDateMonthYearExpected)
                .lastDose(partialDateMonthYearExpected)
                .build();
        drugProductComponentModelPartialDateYearInput = ProductComponentModel.builder()
                .productNameAsReported(productDrug)
                .firstDose(partialDateYearInput)
                .lastDose(partialDateYearInput)
                .build();
        drugProductComponentModelPartialDateYearExpected = ProductComponentModel.builder()
                .productNameAsReported(productDrug)
                .firstDose(partialDateYearExpected)
                .lastDose(partialDateYearExpected)
                .build();

        qaInvestigationModelFullDate = QAInvestigationComponentModel.builder()
                .qaReceivedDate(fullDate)
                .batchLotTested(true)
                .qaInvestigationResultDate(fullDate)
                .build();

        dosageModelFullDateTime = DosageComponentModel.builder()
                .startDate(fullDateTime)
                .endDate(fullDateTime)
                .build();
        dosageModelPartialDateMonthYearInput = DosageComponentModel.builder()
                .startDate(partialDateMonthYearInput)
                .endDate(partialDateMonthYearInput)
                .build();
        dosageModelPartialDateMonthYearExpected = DosageComponentModel.builder()
                .startDate(partialDateMonthYearExpected)
                .endDate(partialDateMonthYearExpected)
                .build();
        dosageModelPartialDateYearInput = DosageComponentModel.builder()
                .startDate(partialDateYearInput)
                .endDate(partialDateYearInput)
                .build();
        dosageModelPartialDateYearExpected = DosageComponentModel.builder()
                .startDate(partialDateYearExpected)
                .endDate(partialDateYearExpected)
                .build();

        batchInformationModelFullDate = BatchInformationComponentModel.builder()
                .expirationDate(fullDate)
                .build();
        batchInformationModelPartialDateMonthYearInput = BatchInformationComponentModel.builder()
                .expirationDate(partialDateMonthYearInput)
                .build();
        ;
        batchInformationModelPartialDateMonthYearExpected = BatchInformationComponentModel.builder()
                .expirationDate(partialDateMonthYearExpected)
                .build();
        ;
        batchInformationModelPartialDateYearInput = BatchInformationComponentModel.builder()
                .expirationDate(partialDateYearInput)
                .build();
        ;
        batchInformationModelPartialDateYearExpected = BatchInformationComponentModel.builder()
                .expirationDate(partialDateYearExpected)
                .build();
        ;

        vaccineProductComponentModelFullDateTime = ProductComponentModel.builder()
                .productNameAsReported(productVaccine)
                .firstDose(fullDateTime)
                .build();

        invalidDates = List.of(
                "203 05311100",
                "2021 5111000",//"2021-5-11 10:00",
                "2020052 0700",//"2020-05-2 07:00",//
                "20230531 100",//"2023-05-31 1:00",//
                "20201131210 ");//"2020-11-31 21:0");//
    }

    @TmsLinks({@TmsLink("ELEM-135092")})
    @Test(description = "V7 - Japan| Verify display format for Date/time fields- Drug and Vaccine",
            groups = {"ELEM-135092", "Sanity", "Formal", "Japan"})
    public void ELEM_135092_V7_Japan_Verify_isplay_format_for_Date_time_fields_Drug_and_Vaccine() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();

        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnterAndVerifyEncoding_Impl(ProductTypeSnowflake.COMPANY_SUSPECT, productDrug)).trigger();
        add(new EditProductFillFieldsAndSaveFeature(drugProductComponentModelFullDateTime)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(drugProductComponentModelFullDateTime)).trigger();
        add(new EditProductFillFieldsAndSaveFeature(drugProductComponentModelPartialDateMonthYearInput)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(drugProductComponentModelPartialDateMonthYearExpected)).trigger();
        add(new EditProductFillFieldsAndSaveFeature(drugProductComponentModelPartialDateYearInput)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(drugProductComponentModelPartialDateYearExpected)).trigger();

        add(new ClickOnProductInProductsGrid_Impl(productDrug)).trigger();

        add(new CreateQAInvestigationFeature(qaInvestigationModelFullDate)).trigger();
        add(new VerifyQAInvestigationOnQAInvestigationDetailsPageFeature(qaInvestigationModelFullDate)).trigger();

        add(new CreateDosageInformationFeature(dosageModelFullDateTime)).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(dosageModelFullDateTime)).trigger();
        add(new EditDosageInformationFeature(dosageModelPartialDateMonthYearInput)).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(dosageModelPartialDateMonthYearExpected)).trigger();
        add(new EditDosageInformationFeature(dosageModelPartialDateYearInput)).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(dosageModelPartialDateYearExpected)).trigger();

        add(new ClickOnDosageInformationInDosageInformationGridFeature(dosageModelPartialDateYearExpected.getStartDate())).trigger();

        add(new CreateBatchInformationFeature(batchInformationModelFullDate)).trigger();
        add(new VerifyBatchInformationOnBatchInformationDetailsPageFeature(batchInformationModelFullDate)).trigger();

        add(new EditBatchInformationFeature(batchInformationModelPartialDateMonthYearInput)).trigger();
        add(new VerifyBatchInformationOnBatchInformationDetailsPageFeature(batchInformationModelPartialDateMonthYearExpected)).trigger();

        add(new EditBatchInformationFeature(batchInformationModelPartialDateYearInput)).trigger();
        add(new VerifyBatchInformationOnBatchInformationDetailsPageFeature(batchInformationModelPartialDateYearExpected)).trigger();

        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnterAndVerifyEncoding_Impl(ProductTypeSnowflake.COMPANY_SUSPECT, productVaccine)).trigger();
        add(new EditProductFillFieldsAndSaveFeature(vaccineProductComponentModelFullDateTime)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(vaccineProductComponentModelFullDateTime)).trigger();

        add(new FillVaccineDateFieldsAndVerifyErrorMessageFeature(productVaccine, invalidDates, LocalizationUtils.translate(UIStrings.YOUR_ENTRY_DOES_NOT_MATCH_ALLOWED_FORMAT_DD_MMM_YYYY_00_00_AM_PM))).trigger();
    }

}
