package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.List;

public class VerifyIsTranslateAndSendProcessingCheckboxesCheckedFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<SDDto> sdDtos;
    private final boolean isTranslateChecked;
    private final boolean isProcessingChecked;

    public VerifyIsTranslateAndSendProcessingCheckboxesCheckedFeature(InboxComponentModel model, List<SDDto> sdDtos, boolean isTranslateChecked, boolean isProcessingChecked) {
        this.model = model;
        this.sdDtos = sdDtos;
        this.isTranslateChecked = isTranslateChecked;
        this.isProcessingChecked = isProcessingChecked;
    }

    @Override
    public void init() {
        openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        sdDtos.forEach(sdModel -> {
            SDTableFeature sDTable = new SDTableFeature(sdModel);
            sDTable.verifyTranslateChecked(isTranslateChecked);
            sDTable.verifySendForProcessingChecked(isProcessingChecked);
        });
    }
}
