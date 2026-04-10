package domain.web.featuresimpl.caseintake.inboxrecord;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.LocalizationUtils;
import utils.wsc.APIDelete;

public class ELEM_169873_VerifyRandomInboxSummaryJapaneseTranslationFeature extends InboxRecordBaseFeature implements Feature {

    private final AppUser appUser;

    public ELEM_169873_VerifyRandomInboxSummaryJapaneseTranslationFeature(AppUser appUser) {
        this.appUser = appUser;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToInboxById(APIPageFactory.getInboxQuery().getRandomInboxId(appUser))
                .verifyThatTextIsPresentInThePageHeader(LocalizationUtils.translate(UIStrings.INBOX_ITEM));
    }
}
