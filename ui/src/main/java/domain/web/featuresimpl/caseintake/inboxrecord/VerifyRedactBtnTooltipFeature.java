package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.List;

public class VerifyRedactBtnTooltipFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final List<SDDto> sdDtos;
    private final boolean isDisplayed;
    private IInboxItemRecordPage page;

    public VerifyRedactBtnTooltipFeature(InboxComponentModel model, List<SDDto> sdDtos, boolean isDisplayed) {
        this.model = model;
        this.sdDtos = sdDtos;
        this.isDisplayed = isDisplayed;
    }


    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        sdDtos.forEach(sdModel -> {
            SDTableFeature tableFeature = new SDTableFeature(sdModel);
            tableFeature.selectSDForPreviewing();
            page.getSourceDocumentsComponent()
                    .verifyRedactBtnTooltipDisplayed(isDisplayed);
            if (isDisplayed) {
                page.getSourceDocumentsComponent()
                        .verifyRedactBtnTooltipText();
            }
        });
    }
}
