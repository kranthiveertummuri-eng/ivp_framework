package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import repository.intake.ConsumerIntakeRecordDataRepo;

import static com.codeborne.selenide.Selenide.refresh;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class UpdateIntakeStatusViaApiFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel intakeModel;
    private final ItemStatus status;
    private IIntakeItemRecordPage page;

    public UpdateIntakeStatusViaApiFeature(InboxComponentModel intakeModel, ItemStatus status) {
        this.intakeModel = intakeModel;
        this.status = status;
    }


    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, intakeModel);
    }

    @Override
    public void execute() {
        new ConsumerIntakeRecordDataRepo().updateIntakeStatus(intakeModel.getId(), status);
        waitForHTML();
        refresh();
        waitForHTML();
        page.recordPageHeader().verifyIntakeStatus(status);
    }
}
