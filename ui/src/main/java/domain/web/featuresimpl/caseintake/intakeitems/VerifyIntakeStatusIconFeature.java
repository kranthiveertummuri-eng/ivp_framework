package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.time.Duration;
import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyIntakeStatusIconFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private final ItemStatus status;

    public VerifyIntakeStatusIconFeature(InboxComponentModel model, ItemStatus status) {
        this.model = model;
        this.status = status;
    }

    public VerifyIntakeStatusIconFeature(ItemStatus status) {
        this.status = status;
    }

    @Override
    public void init() {
        page = UnifiedPageFactory.getWrappedIntakeItemRecord();
        if (Objects.nonNull(model)) {
            openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
            waitForHTML();
        }
    }

    @Override
    public void execute() {
        page.recordPageHeader().waitForStatusChanged(status.getLabel(), Duration.ofMinutes(1));
        page.recordPageHeader().verifyIconStatus(status.getIcon());
    }
}