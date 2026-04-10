package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import repository.intake.ConsumerIntakeRecordDataRepo;

import java.util.List;

import static data.enums.caseintake.ItemStatus.*;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class VerifyUserNotAbleToUnarchiveIntakeFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public VerifyUserNotAbleToUnarchiveIntakeFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        ConsumerIntakeRecordDataRepo repo = new ConsumerIntakeRecordDataRepo();
        getNotUnarchivedStatuses().forEach(status -> {
            repo.updateIntakeStatus(model.getId(), status);
            Selenide.refresh();
            waitForHTML();
            page.recordPageHeader()
                    .verifyIntakeStatus(status)
                    .verifyUnarchiveBtnDisplayed(false);
        });
    }

    private List<ItemStatus> getNotUnarchivedStatuses() {
        return List.of(INVALID, ERROR_CASE_NOT_CREATED, NEW_CASE_CREATED, MARKED_AS_DUPLICATE, FOLLOWUP_CREATED);
    }
}
