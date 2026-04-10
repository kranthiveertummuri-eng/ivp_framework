package web.actinium.nullflavor.v8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCPFeature;
import domain.web.featuresimpl.caseintake.event.AddEventDetailsAndSaveFeature;
import domain.web.featuresimpl.caseintake.event.EncodeEventAndSaveFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.nullflavor.VerifyFieldsForNFAutomation_Impl;
import domain.web.featuresimpl.caseintake.patient.AddPatientRecordWithEmptyDetailsWithAPIInCP_Impl;
import domain.web.featuresimpl.caseintake.patient.*;
import domain.web.featuresimpl.caseintake.product.*;
import domain.web.featuresimpl.caseintake.product.dosageinformation.ClickOnDosageInformationInDosageInformationGridFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.CreateDosageInformationFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation.CreateBatchInformationFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDataEntryToReview;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM158372_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

import static data.constans.UIStrings.CLICK_TO_VIEW;
import static data.enums.caseintake.EventEncodingTerms.FEVER;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH;

public class ELEM_158681_Auto_NF_CP_Trigger_point_when_NF_Field_values_are_Blank extends NoLoginWebTest {



    private CaseComponentModel caseModel;
    private DosageComponentModel dosageModel;
    private final String productNameAsReported = WONDER_DRUG_US_WITH_DASH;
    private final String eventAsReported = FEVER;
    private EventComponentModel eventModel;
    private BatchInformationComponentModel batchInformationModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass() {

        dosageModel = DosageComponentModel.builder()
                .build();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        eventModel = EventComponentModel.builder()
                .eventAsReported(eventAsReported)
                .outcome(EventOutcomeSnowflake.FATAL)
                .resultsInDeath(true)
                .build();


        batchInformationModel = BatchInformationComponentModel.builder().build();
    }

    @TmsLinks({@TmsLink("ELEM-158681")})
    @Test(description = "Null flavor automation | Case Processing - Trigger point when NF Field values are Blank",
            groups = {"ELEM-158681", "Actinium_Formal", "Actinium_v8","Formal","V8"})

    public void ELEM_158681_Auto_NF_CP_Trigger_point_when_NF_Field_values_are_Blank() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();

        add(new AddPatientRecordWithEmptyDetailsWithAPIInCP_Impl()).trigger();
        add(new AddEventDetailsAndSaveFeature(eventModel)).trigger();
        add(new EncodeProductViaSave_Impl(productNameAsReported)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productNameAsReported)).trigger();
        add(new SaveProductIndicationWithEmptyDetails_Impl()).trigger();
        add(new CreateDosageInformationFeature(dosageModel)).trigger();
        add(new ClickOnDosageInformationInDosageInformationGridFeature(CLICK_TO_VIEW)).trigger();
        add(new CreateBatchInformationFeature(batchInformationModel)).trigger();
        add(new CloseActiveSubtabInCPFeature()).trigger();
        add(new CloseActiveSubtabInCPFeature()).trigger();
        add(new RouteCaseFromDataEntryToReview()).trigger();
        add(new VerifyFieldsForNFAutomation_Impl(NF.ASKU.getText(),eventAsReported,productNameAsReported )).trigger();


    }
}
