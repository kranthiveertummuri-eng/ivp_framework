package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IBulkPrintOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

import static utils.JavaScriptFunction.waitForHTML;

public class verifyGenerateIntakeBulkPrintFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private final boolean isPCSelected;
    private final List<InboxComponentModel> intakeList;

    public verifyGenerateIntakeBulkPrintFeature(List<InboxComponentModel> intakeList, boolean isPCSelected) {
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
            new TableFeature(intakeItem).selectIntakeRow();
        }
        IBulkPrintOverlay printComponent = page.pageHeader().verifyBulkPrintBtnDisplayed(true)
                .clickBulkPrint()
                .verifyPopupOpen(true)
                .isPIICheckboxSelected(true);
        waitForHTML();
        if (!isPCSelected)
            printComponent.clickPCCheckbox();
        printComponent.generate();
    }
}