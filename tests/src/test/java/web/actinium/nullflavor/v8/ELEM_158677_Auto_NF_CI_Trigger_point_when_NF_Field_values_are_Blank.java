package web.actinium.nullflavor.v8;

import data.constans.UIErrors;
import data.constans.UIStrings;
import data.dto.ToasterPopupDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCPFeature;
import domain.web.featuresimpl.caseintake.SelectPopulateNullFlavorsOptionFromActionButton;
import domain.web.featuresimpl.caseintake.event.AddEventDetailsAndSaveFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.nullflavor.VerifyFieldsForNFAutomation_Impl;
import domain.web.featuresimpl.caseintake.patient.AddPatientRecordWithEmptyDetailsWithAPIInCP_Impl;
import domain.web.featuresimpl.caseintake.patient.*;
import domain.web.featuresimpl.caseintake.patient.AddPatientRecordWithEmptyDetails_Impl;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.SaveProductIndicationWithEmptyDetails_Impl;
import domain.web.featuresimpl.caseintake.product.dosageinformation.ClickOnDosageInformationInDosageInformationGridFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.CreateDosageInformationFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation.CreateBatchInformationFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDataEntryToReview;
import domain.web.featuresimpl.caseprocessing.patient.*;
import domain.web.featuresimpl.globalheader.VerifyToasterPopupDisplayedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

import static data.constans.UIStrings.CLICK_TO_VIEW;
import static data.enums.caseintake.EventEncodingTerms.FEVER;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH;

public class ELEM_158677_Auto_NF_CI_Trigger_point_when_NF_Field_values_are_Blank extends NoLoginWebTest {


    private IntakeComponentModel intakeModel;
    private DosageComponentModel dosageModel;
    private final String productNameAsReported = WONDER_DRUG_US_WITH_DASH;
    private final String eventAsReported = FEVER;
    private EventComponentModel eventModel;
    private BatchInformationComponentModel batchInformationModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass() {

        dosageModel = DosageComponentModel.builder()
                .build();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();


        eventModel = EventComponentModel.builder()
                .eventAsReported(eventAsReported)
                .outcome(EventOutcomeSnowflake.FATAL)
                .resultsInDeath(true)
                .build();


        batchInformationModel = BatchInformationComponentModel.builder().build();
    }

    @TmsLinks({@TmsLink("ELEM-158677")})
    @Test(description = "Null flavor automation | Case Intake - Trigger point when NF Field values are Blank",
            groups = {"ELEM-158677", "Actinium_Formal", "Actinium_v8","Formal","V8"})

    public void ELEM_158677_Auto_NF_CI_Trigger_point_when_NF_Field_values_are_Blank() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new SelectPopulateNullFlavorsOptionFromActionButton()).trigger();
        add(new VerifyToasterPopupDisplayedFeature(ToasterPopupDto.builder().title((LocalizationUtils.translate("Error")))
                .message(LocalizationUtils.translate(UIErrors.THERE_ARE_NO_FIELDS_AVAILABLE_TO_AUTO_POPULATE_NULL_FLAVORS))
                .build())).trigger();

        add(new AddPatientRecordWithEmptyDetails_Impl()).trigger();
        add(new AddEventDetailsAndSaveFeature(eventModel)).trigger();
        add(new EncodeProductViaEnter_Impl(productNameAsReported)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productNameAsReported)).trigger();
        add(new SaveProductIndicationWithEmptyDetails_Impl()).trigger();
        add(new CreateDosageInformationFeature(dosageModel)).trigger();
        add(new ClickOnDosageInformationInDosageInformationGridFeature(CLICK_TO_VIEW)).trigger();
        add(new CreateBatchInformationFeature(batchInformationModel)).trigger();
        add(new CloseActiveSubtabInCPFeature()).trigger();
        add(new CloseActiveSubtabInCPFeature()).trigger();
        add(new SelectPopulateNullFlavorsOptionFromActionButton()).trigger();
        add(new VerifyFieldsForNFAutomation_Impl(NF.ASKU.getText(), eventAsReported, productNameAsReported)).trigger();


    }
}
