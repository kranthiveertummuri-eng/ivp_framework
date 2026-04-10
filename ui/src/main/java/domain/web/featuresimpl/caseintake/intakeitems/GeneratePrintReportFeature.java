package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IPrintOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import helpers.SOQLHelpers;

import java.util.Objects;

public class GeneratePrintReportFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private boolean isPIISelect;
    private String intakeNumber;

    public GeneratePrintReportFeature(InboxComponentModel model, boolean isPIISelect) {
        this.isPIISelect = isPIISelect;
        this.model = model;
        this.intakeNumber = model.getIntakeItem();
    }

    public GeneratePrintReportFeature(String intakeNumber, boolean isPIISelect) {
        this.isPIISelect = isPIISelect;
        this.intakeNumber = intakeNumber;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
        page = UnifiedPageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public void execute() {
        IPrintOverlay printComponent = page.recordPageHeader()
                .print()
                .verifyPopupOpen(true);

        int reportIdBaseCount = SOQLHelpers.gePrintReportIdCount(intakeNumber, true);

        if (!isPIISelect)
            printComponent.selectPIICheckbox();
        printComponent.generate();
        page.verifyToasterTitle("Success!");
        page.verifyToasterMessage(String.format("Print Job for Intake Item - %s is Successfully Submitted", intakeNumber));


        int count = 0;
        while ((SOQLHelpers.gePrintReportIdCount(intakeNumber, true) <= reportIdBaseCount) & count < 10) {
            count++;
            Selenide.sleep(2000);
        }
    }
}