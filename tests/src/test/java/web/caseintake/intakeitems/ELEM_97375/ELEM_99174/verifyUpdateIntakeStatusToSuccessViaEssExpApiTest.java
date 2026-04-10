package web.caseintake.intakeitems.ELEM_97375.ELEM_99174;

import data.enums.caseintake.ItemStatus;
import data.models.csrinfo.EssExpBody;
import data.models.csrinfo.EssExpData;
import data.models.csrinfo.EssExpRequestModel;
import domain.web.featuresimpl.caseintake.intakeitems.CreateAndUpdateCaseStatusFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateCaseManuallyFromIntakeInCIOnlyModeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseCreatedNotificationFeature;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Random;

import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;

public class verifyUpdateIntakeStatusToSuccessViaEssExpApiTest extends CIBaseWebTest {
    private ItemStatus status;
    private InboxComponentModel intake;
    private String originalTransactionId = RandomString.make(32);
    private String formattedNumber = String.format("%07d", new Random().nextInt(10000000));

    @TmsLinks({@TmsLink("ELEM-99174"), @TmsLink("ELEM-97493")})
    @Description("Intake Only Mode || Case Creation || Validate Case Status")
    @Test
    public void verifyCaseCreationSuccessViaEssEXPAPI() {
        status = NEW_CASE_CREATED;
        add(new CreateIntakeManuallyFeature(getCaseOverviewModel())).trigger();
        intake = getUpdatedIntakeModel();

        add(new CreateCaseManuallyFromIntakeInCIOnlyModeFeature(intake))
                .add(new CreateAndUpdateCaseStatusFeature(intake, status, getcsrInfoRequestModel()))
                .add(new VerifyCaseCreatedNotificationFeature(intake, getcsrInfoRequestModel()))
                .triggerWithoutLogin();
    }

    private EssExpRequestModel getcsrInfoRequestModel() {
        return EssExpRequestModel.builder()
                .body(EssExpBody.builder()
                        .actionTaken("New Case")
                        .safetySystemCaseId(GregorianCalendar.getInstance().get(Calendar.YEAR) + "IVP" + formattedNumber)
                        .status(status.getApiName())
                        .build())
                .data(EssExpData.builder()
                        .createdDate(LocalDate.now() + "T17:14:46.716+05:30")
                        .application("intake")
                        .identifierType("Intake Number")
                        .identifierValue(intake.getIntakeItem())
                        .payloadType("caseData")
                        .originalTransactionId(originalTransactionId)
                        .source("ESS")
                        .build())
                .build();
    }

    private InitialFollowUpComponentModel getCaseOverviewModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(US)
                .build();
    }

}
