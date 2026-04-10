package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.models.csrinfo.EssExpRequestModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import org.testng.Assert;
import retrofit.RetrofitCallAdapter;
import updatecsr.EssExpClient;

import static data.enums.caseintake.ItemStatus.ERROR_CASE_NOT_CREATED;
import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;
import static helpers.EnvironmentHelper.ENV;
import static utils.JavaScriptFunction.waitForHTML;

public class CreateAndUpdateCaseStatusFeature extends IntakeRecordBaseFeature implements Feature {

    private IIntakeItemRecordPage page;
    private final InboxComponentModel intakeModel;
    private final ItemStatus status;
    private EssExpRequestModel essExpRequestModel;

    public CreateAndUpdateCaseStatusFeature(InboxComponentModel intakeModel, ItemStatus status, EssExpRequestModel essExpRequestModel) {
        this.intakeModel = intakeModel;
        this.status = status;
        this.essExpRequestModel = essExpRequestModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, intakeModel);
    }

    @Override
    public void execute() {
        waitForHTML();
        String responseMessage = RetrofitCallAdapter.execute(EssExpClient.getSession()
                .essExpInbound(ENV.getEnv(), essExpRequestModel)).body().getMessage();
        Assert.assertEquals(responseMessage,
                "External Safety - External Safety System CaseId update In-progress",
                "Case creation api successful");
        if (essExpRequestModel.body.getStatus().equals(NEW_CASE_CREATED.getApiName())) {
            verifyToasterMessage("System successfully submitted request for new case creation");
        } else if (essExpRequestModel.body.getStatus().equals(ERROR_CASE_NOT_CREATED.getApiName())) {
            verifyNoToasterWindow();
        }
        waitForHTML();
        // Commenting the below line because case fill up is taken by promethium as per new BR change
       // page.recordPageHeader().verifyCaseNumberFilled();
        page.recordPageHeader().verifyIntakeStatus(status);
    }
}