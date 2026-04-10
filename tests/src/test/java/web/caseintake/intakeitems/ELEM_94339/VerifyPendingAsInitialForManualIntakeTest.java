package web.caseintake.intakeitems.ELEM_94339;

import data.models.caseintake.*;
import data.models.csrinfo.EssExpBody;
import data.models.csrinfo.EssExpData;
import data.models.csrinfo.EssExpRequestModel;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;

import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Random;

import static data.enums.caseintake.EventEncodingTerms.FEVER;
import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.CA;
import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_CA;
import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;
import static data.enums.caseintake.ItemStatus.PENDING_AS_INITIAL;
import static data.picklists.ProductTypeSnowflake.COMPANY_SUSPECT;

public class VerifyPendingAsInitialForManualIntakeTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-94339")})
    @Description("Intake Only Mode || Pending As Initial Status || Manual Intake")
    @Test(groups = {"Regression", "Formal", "CIOnlyMode"})
    public void verifyPendingAsInitialForManualIntakeTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new FillEventsComponentFeature(intakeItemModel, getInitialEventModel()))
                .add(new FillReportersFeature(intakeItemModel, getReporterModel()))
                .add(new FillProductsComponentFeature(intakeItemModel, getInitialProductModel()))
                .add(new CreateCaseManuallyFromIntakeInCIOnlyModeFeature(intakeItemModel))
                .add(new VerifyIntakeStatusIconFeature(intakeItemModel, PENDING_AS_INITIAL))
                .add(new CreateAndUpdateCaseStatusFeature(intakeItemModel, NEW_CASE_CREATED, getcsrInfoRequestModel(intakeItemModel)))
                .add(new VerifyIntakeStatusIconFeature(intakeItemModel, NEW_CASE_CREATED))
                .trigger();
    }


    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .isOverrideSeriousnessChecked(true)
                .isMedicallySignificant(true)
                .countryOfIncidence(US)
                .build();
    }

    private EventComponentModel getInitialEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(FEVER)
                .build();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .country(CA)
                .firstName("Test")
                .build();
    }

    private ProductComponentModel getInitialProductModel() {
        return ProductComponentModel.builder()
                .productType(COMPANY_SUSPECT)
                .productNameAsReported(WONDER_DRUG_CA)
                .build();
    }

    private EssExpRequestModel getcsrInfoRequestModel(InboxComponentModel intake) {
        return EssExpRequestModel.builder()
                .body(EssExpBody.builder()
                        .actionTaken("New Case")
                        .safetySystemCaseId(Calendar.getInstance().get(Calendar.YEAR) + "IVP" + String.format("%07d", new Random().nextInt(10000000)))
                        .status(NEW_CASE_CREATED.getApiName())
                        .build())
                .data(EssExpData.builder()
                        .createdDate(LocalDate.now() + "T17:00:00.716+05:30")
                        .application("intake")
                        .identifierType("Intake Number")
                        .identifierValue(intake.getIntakeItem())
                        .payloadType("caseData")
                        .originalTransactionId(RandomString.make(32))
                        .source("ESS")
                        .build())
                .build();
    }
}
