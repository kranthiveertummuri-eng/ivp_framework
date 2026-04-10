package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.MarkAsValidWarningOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.dto.MarkAsValidDto;
import utils.JavaScriptFunction;

import static data.enums.caseintake.ItemsCategory.RECENTLY_VIEWED;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifyMarkAsValidErrorFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private MarkAsValidDto markAsValidDto;

    public VerifyMarkAsValidErrorFeature(MarkAsValidDto markAsValidDto) {
        this.markAsValidDto = markAsValidDto;
    }

    @Override
    public void init() {
        page = openIntakeListView(markAsValidDto.getCategory());
    }

    @Override
    public void execute() {
        waitForHTML();
        page.pageHeader().sortIntakeItemColumnInDescOrder();
        JavaScriptFunction.scrollDown(500);
        if(markAsValidDto.getUser()!=null) {
            page.selectItem(markAsValidDto.getUser(), markAsValidDto.getNumberOfRecordToSelect());
        }
        else{
            page.clickMultipleIntakeItem(markAsValidDto.getNumberOfRecordToSelect());
        }
        if(markAsValidDto.isMarkAsValid()) {
            page.pageHeader().clickMarkAsValid();
            waitForHTML();
            new MarkAsValidWarningOverlay().verifyPopupOpen(true)
                    .verifyWarningMessage(markAsValidDto.getErrorMessage())
                    .okButton();
            page.pageHeader().verifySelectedListView(RECENTLY_VIEWED.getCategory(), true);
        }
    }
}