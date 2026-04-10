package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.models.csrinfo.EssExpBody;
import data.models.csrinfo.EssExpData;
import data.models.csrinfo.EssExpRequestModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.Assert;
import retrofit.RetrofitCallAdapter;
import updatecsr.EssExpClient;
import utils.LocalizationUtils;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Random;

import static data.enums.caseintake.ItemStatus.ERROR_CASE_NOT_CREATED;
import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;
import static helpers.EnvironmentHelper.ENV;
import static utils.JavaScriptFunction.waitForHTML;

public class CreateAndUpdateCaseStatusForIntakeCreatedLaterFeature extends IntakeRecordBaseFeature implements Feature {

    private IIntakeItemRecordPage page;
    private final InboxComponentModel inboxItemModel;
    private final ItemStatus status;
    private String originalTransactionId = RandomString.make(32);
    private String formattedNumber = String.format("%07d", new Random().nextInt(10000000));

    public CreateAndUpdateCaseStatusForIntakeCreatedLaterFeature(InboxComponentModel inboxItemModel, ItemStatus status) {
        this.inboxItemModel = inboxItemModel;
        this.status = status;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, inboxItemModel);
    }

    @Override
    public void execute() {
        waitForHTML();
        String responseMessage = RetrofitCallAdapter.execute(EssExpClient.getSession()
                .essExpInbound(ENV.getEnv(), getcsrInfoRequestModel())).body().getMessage();
        Assert.assertEquals(responseMessage,
                "External Safety - External Safety System CaseId update In-progress",
                "Case creation api successful");

        if (getcsrInfoRequestModel().body.getStatus().equals(NEW_CASE_CREATED.getApiName())) {
            verifyToasterMessage(LocalizationUtils.translate("System successfully submitted request for new case creation"));
        } else if (getcsrInfoRequestModel().body.getStatus().equals(ERROR_CASE_NOT_CREATED.getApiName())) {
            verifyNoToasterWindow();
        }
        waitForHTML();
        // Commenting the below line because case fill up is taken by promethium as per new BR change
       // page.recordPageHeader().verifyCaseNumberFilled();
        page.recordPageHeader().verifyIntakeStatus(status);
    }

    private EssExpRequestModel getcsrInfoRequestModel() {
        String intakeNumber = new IntakeRecordBaseFeature().getIntakeByInbox(inboxItemModel).getIntakeItem();
        //String intakeNumber = new ConsumerIntakeRecordDataRepo().getIntakeByInboxId(inboxItemModel.getInboxItem()).getIntakeId();
        return EssExpRequestModel.builder()
                .body(EssExpBody.builder()
                        .actionTaken("New Case")
                        .safetySystemCaseId(Calendar.getInstance().get(Calendar.YEAR) + "IVP" + formattedNumber)
                        .status(status.getApiName())
                        .build())
                .data(EssExpData.builder()
                        .createdDate(LocalDate.now() + "T17:14:46.716+05:30")
                        .application("intake")
                        .identifierType("Intake Number")
                        .identifierValue(intakeNumber)
                        .payloadType("caseData")
                        .originalTransactionId(originalTransactionId)
                        .source("ESS")
                        .build())
                .build();
    }
}