package web.caseintake.intakeitems.ELEM_158589;

import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.EventComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.event.EditEvent_Impl;
import domain.web.featuresimpl.caseintake.event.EncodeEventAndSaveFeature;
import domain.web.featuresimpl.caseintake.intakeitems.DeleteEventFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseAllFieldsFeature_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventAllFieldsFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

@Listeners(utils.TestListener.class)
public class ELEM_152816_CP extends NoLoginWebTest {
    private final String eventName_AlwaysSerious = "Hepatic actinomycosis";
    private final String eventName_NonSerious = "Fever";
    private CaseComponentModel caseModel;
    private EventComponentModel eventModel_AlwaysSerious, eventModel_NonSerious, eventSeriousnessModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_152816_CI() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        eventModel_AlwaysSerious = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.HEPATIC_ACTINOMYCOSIS)
                .alwaysSerious(true)
                .medicallySignificantBoolean(true)
                .build();

        eventModel_NonSerious = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.FEVER)
                .alwaysSerious(false)
                .medicallySignificantBoolean(false)
                .build();

        eventSeriousnessModel = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.HEPATIC_ACTINOMYCOSIS)
                .alwaysSerious(false)
                .medicallySignificantBoolean(false)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-152816")})
    @Test(groups = {"ELEM-152816", "Actinium_Sanity","English", "V8"},
            description = "v8 | CP| Data Entry | Changes to CSR form when event present in \"Always serious\" list is encoded")
    public void ELEM_152816_CI_Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        caseModel.setCaseId(TestContext.getCaseId());

        //Go to event section and encode an event which present in configured Always serious list in the system.
        add(new EncodeEventAndSaveFeature(eventName_AlwaysSerious)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_AlwaysSerious))).trigger();

        //If an event is automatically marked as serious at the event level, it will need to roll-up to the case level.
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(true).build())).trigger();

        //Encode another event which is not a present in Auto seriousness list
        add(new EncodeEventAndSaveFeature(eventName_NonSerious)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_NonSerious))).trigger();

        //Delete the first encoded product which was part of Auto Serious list
        add(new DeleteEventFeature(eventName_AlwaysSerious)).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(false).build())).trigger();

        //Re-encode event with one which is present in Auto seriousness list.
        add(new EncodeEventAndSaveFeature(eventName_AlwaysSerious)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_AlwaysSerious))).trigger();

        //Verify the Case level seriousness is also updated under Case overview section
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(true).build())).trigger();

        //Now try to uncheck Medically Significant and Always Serious checkbox manually for the event and save
        add(new EditEvent_Impl(eventName_AlwaysSerious, eventSeriousnessModel, false)).trigger();

        //Case Seriousness should be updated at case level seriousness
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseSerious(false).build())).trigger();
    }

}

