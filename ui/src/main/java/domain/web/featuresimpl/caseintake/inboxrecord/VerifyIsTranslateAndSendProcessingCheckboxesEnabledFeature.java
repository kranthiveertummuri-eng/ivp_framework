package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.List;

public class VerifyIsTranslateAndSendProcessingCheckboxesEnabledFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<SDDto> sdDtos;
    private final boolean isEnabled;
    private final boolean  isProcessingEnabled;

    public VerifyIsTranslateAndSendProcessingCheckboxesEnabledFeature(InboxComponentModel model, List<SDDto> sdDtos, boolean isTranslateEnabled, boolean isProcessingEnabled) {
        this.model = model;
        this.sdDtos = sdDtos;
        this.isEnabled = isTranslateEnabled;
        this. isProcessingEnabled = isProcessingEnabled;
    }

    @Override
    public void init() {
        openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        sdDtos.forEach(sdModel -> {
            SDTableFeature sDTable = new SDTableFeature(sdModel);
            sDTable.verifyIsTranslationRequiredCheckboxEnabled(isEnabled);
            sDTable.verifySendForProcessingEnabled(isProcessingEnabled);
        });
    }
}
