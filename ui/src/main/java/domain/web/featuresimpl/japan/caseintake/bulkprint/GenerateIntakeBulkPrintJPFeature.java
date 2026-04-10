package domain.web.featuresimpl.japan.caseintake.bulkprint;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.featuresimpl.japan.TableJPFeature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IBulkPrintOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

import static utils.JavaScriptFunction.waitForHTML;

public class GenerateIntakeBulkPrintJPFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private boolean isPCSelected;
    private final List<InboxComponentModel> intakeList;

    public GenerateIntakeBulkPrintJPFeature(List<InboxComponentModel> intakeList, boolean isPCSelected) {
        this.isPCSelected = isPCSelected;
        this.intakeList = intakeList;
    }

    @Override
    public void init() {
        page = openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        Selenide.refresh();
        waitForHTML();
        page.pageHeader().sortIntakeItemColumnInDescOrder();
        for (InboxComponentModel intakeItem : intakeList) {
            new TableJPFeature(intakeItem).selectRow();
        }

        page.pageHeader().verifyBulkPrintBtnDisplayed(true)
                .clickBulkPrint();
        IBulkPrintOverlay bulkPrintJPOverlay = CaseIntakePageFactory.getWrappedBulkPrintJPOverlay();
        bulkPrintJPOverlay.verifyPopupOpen(true)
                .isPIICheckboxEnabled(true)
                .isPIICheckboxSelected(true);
        waitForHTML();
        if (!isPCSelected)
            bulkPrintJPOverlay.clickPCCheckbox();
        bulkPrintJPOverlay.generate();
    }
}