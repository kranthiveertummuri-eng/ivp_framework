package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.InboxValidReason;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IMarkAsValidOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.MarkAsValidWarningOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.dto.MarkAsValidDto;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.Arrays;
import java.util.List;

import static data.enums.caseintake.ItemsCategory.RECENTLY_VIEWED;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifyBulkMarkAsValidFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private MarkAsValidDto markAsValidDto;

    public VerifyBulkMarkAsValidFeature(MarkAsValidDto markAsValidDto) {
        this.markAsValidDto = markAsValidDto;
    }

    @Override
    public void init() {
        page = openIntakeListView(markAsValidDto.getCategory());
    }

    @Override
    public void execute() {
        IMarkAsValidOverlay markAsValidOverlay = CaseIntakePageFactory.getWrappedMarkAsValidOverlay();
        String validOtherReason= RandomStringUtils.randomAlphabetic(10);
        waitForHTML();
        page.pageHeader().sortIntakeItemColumnInDescOrder();
        page.pageHeader().sortInvalidatedByColumn(markAsValidDto.getUser());
        page.selectItem(markAsValidDto.getUser(), markAsValidDto.getNumberOfRecordToSelect());
        if(markAsValidDto.isMarkAsValid()) {
            clickOnMarkAsValid();
            new MarkAsValidWarningOverlay().clickYesButton();
            if(markAsValidDto.getValidReason().equals(InboxValidReason.OTHER)){
                if(markAsValidDto.isClickCancel()) {
                    markAsValidOverlay.verifyValidReasons(getValidReasons())
                            .selectReason(markAsValidDto.getValidReason())
                            .save();
                    markAsValidOverlay.verifyEmptyCommentErrorMessage().fillValidReasonCommentAndVerify(validOtherReason)
                            .cancel();
                    page.pageHeader().verifySelectedListView(RECENTLY_VIEWED.getCategory(), true);
                }
                else {
                    markAsValidOverlay.verifyValidReasons(getValidReasons())
                            .selectReason(markAsValidDto.getValidReason())
                            .save();
                    markAsValidOverlay.verifyEmptyCommentErrorMessage().fillValidReasonCommentAndVerify(validOtherReason)
                            .save();
                    page.verifyToasterMessage("The record has been updated successfully");
                }
            }
            else{
                  if(markAsValidDto.isClickCancel()){
                      markAsValidOverlay.verifyValidReasons(getValidReasons())
                              .selectReason(markAsValidDto.getValidReason())
                              .cancel();
                      page.pageHeader().verifySelectedListView(RECENTLY_VIEWED.getCategory(), true);
                  }else {
                      markAsValidOverlay.verifyValidReasons(getValidReasons())
                              .selectReason(markAsValidDto.getValidReason())
                              .save();
                      page.verifyToasterMessage("The record has been updated successfully");
                  }
            }
        }
        else{
            clickOnMarkAsValid();
            new MarkAsValidWarningOverlay().clickNoButton();
            page.pageHeader().verifySelectedListView(RECENTLY_VIEWED.getCategory(), true);
        }
    }
    public void clickOnMarkAsValid(){
        page.pageHeader().clickMarkAsValid();
        waitForHTML();
        new MarkAsValidWarningOverlay().verifyPopupOpen(true)
                .verifyWarningMessage(markAsValidDto.getErrorMessage());
    }
    private List<InboxValidReason> getValidReasons() {
        return Arrays.asList(InboxValidReason.values());
    }
}