package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.List;

public class VerifyRedactBtnEnabledFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final List<SDDto> sdDtos;
    private final boolean isEnabled;
    private IInboxItemRecordPage page;


    public VerifyRedactBtnEnabledFeature(InboxComponentModel model, List<SDDto> sdDtos, boolean isEnabled) {
        this.model = model;
        this.sdDtos = sdDtos;
        this.isEnabled = isEnabled;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        sdDtos.forEach(sdModel -> {
            SDTableFeature sdTableFeature = new SDTableFeature(sdModel);
            sdTableFeature.selectSDForPreviewing();
            sdTableFeature.verifySelectForPreviewingChecked(true);
            page.getSourceDocumentsComponent()
                    .verifyRedactButtonEnabled(isEnabled);
        });
    }
}
