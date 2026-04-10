package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface IAffiliateCompleteOverlay {
    IAffiliateCompleteOverlay verifyPopupDisplayed();

    IAffiliateCompleteOverlay verifyMessage(String message);

    IAffiliateCompleteOverlay verifySaveButtonDisplayed();

    IAffiliateCompleteOverlay verifyCancelButtonDisplayed();

    IInboxItemRecordPage save();

    IInboxItemRecordPage close();
}
