package web.actinium.v8;

import com.github.javafaker.Faker;
import data.enums.AppUser;
import data.enums.caseintake.PatientProductHistorySubstanceInformationTooltips;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.*;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.Map;

@Listeners(utils.TestListener.class)
public class ELEM_153264_VerifySubstanceInformationSectionUnderPatientProductHistory extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private ProductComponentModel productModelDrug;
    private SubstanceComponentModel substanceComponentModel;
    private SubstanceComponentModel substanceComponentModelEdit;
    private ParentComponentModel parentComponentModel;
    private Map<String, String> substanceTooltipMap;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153264_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        VwRefWhodrugMpDetailsModel product = WhoDrugSnowflake.ONE_DAY_2868578.getProduct();

        productModelDrug = ProductComponentModel.builder()
                .mpid(product.getMedicinalProdId())
                .productNameAsReported(product.getProductName())
                .productNameAsReported(product.getProductName())
                .build();

        substanceComponentModel = SubstanceComponentModel.builder()
                .substanceName(Faker.instance().medical().medicineName())
                .strength(RandomStringUtils.randomNumeric(5))
                .strengthUnit(StrengthUnitSnowflake.MG.getLabelLocalized())
                .substanceTermID("substanceTermID")
                .substanceTermIDVersion("substance")
                .build();

        substanceComponentModelEdit = SubstanceComponentModel.builder()
                .substanceName(Faker.instance().medical().medicineName())
                .strength(RandomStringUtils.randomNumeric(5))
                .strengthUnit(StrengthUnitSnowflake.MG.getLabelLocalized())
                .substanceTermID("substanceTermID")
                .substanceTermIDVersion("substanceTermID version")
                .build();

        substanceTooltipMap = Map.of(
                PatientProductHistorySubstanceInformationTooltips.SUBSTANCE_NAME.getLabel(), PatientProductHistorySubstanceInformationTooltips.SUBSTANCE_NAME.getTootTip(),
                PatientProductHistorySubstanceInformationTooltips.STRENGTH.getLabel(), PatientProductHistorySubstanceInformationTooltips.STRENGTH.getTootTip(),
                PatientProductHistorySubstanceInformationTooltips.STRENGTH_UNIT.getLabel(), PatientProductHistorySubstanceInformationTooltips.STRENGTH_UNIT.getTootTip(),
                PatientProductHistorySubstanceInformationTooltips.SUBSTANCE_TERM_ID_VERSION.getLabel(), PatientProductHistorySubstanceInformationTooltips.SUBSTANCE_TERM_ID_VERSION.getTootTip(),
                PatientProductHistorySubstanceInformationTooltips.SUBSTANCE_TERM_ID.getLabel(), PatientProductHistorySubstanceInformationTooltips.SUBSTANCE_TERM_ID.getTootTip()
        );

        parentComponentModel = ParentComponentModel.builder()
                .substanceName(substanceComponentModel.getSubstanceName())
                .strength(substanceComponentModel.getStrength())
                .strengthUnit(substanceComponentModel.getStrengthUnit())
                .substanceTermID(substanceComponentModel.getSubstanceTermID())
                .substanceTermIDVersion(substanceComponentModel.getSubstanceTermIDVersion())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-153264")})
    @Test(description = "V8 | CI | Verify Substance Information sub-section under Patient Product History",
            groups = {"ELEM-153264", "Actinium_Sanity", "Actinium_Formal", "Actinium_v8"})
    public void ELEM_153264_VerifySubstanceInformationSectionUnderPatientProductHistory() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new FillPatientComponentFeature(PatientComponentModel.builder().build())).trigger();
        add(new OpenPatientRelatedListFeature()).trigger();
        add(new FillPatientProductHistoryUsingSystemCodingFeature(productModelDrug)).trigger();
        add(new OpenPatientProductHistoryRelatedListFeature(productModelDrug)).trigger();
        add(new FillSubstanceInfoFeature(parentComponentModel)).trigger();
        add(new VerifySubstanceInGridFeature(substanceComponentModel)).trigger();
        add(new VerifySubstanceSectionEditFunctionalityFeature(substanceComponentModel.getSubstanceName(), substanceComponentModelEdit)).trigger();
        add(new VerifySubstanceSectionTooltipsFeature(substanceComponentModelEdit.getSubstanceName(), substanceTooltipMap)).trigger();
    }
}
