package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.List;

public class VerifySwitchOnProtectedFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private List<SDDto> sdDtos;

    public VerifySwitchOnProtectedFeature(InboxComponentModel model, SDDto... sdDtos) {
        this.model = model;
        this.sdDtos = List.of(sdDtos);
    }

    @Override
    public void init() {
        openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        sdDtos.forEach(sdModel -> {
            SDTableFeature sdTableFeature = new SDTableFeature(sdModel);
            sdTableFeature.verifyProtectedToggleSwitchedOn(sdModel.isProtected());
            sdTableFeature.verifyProtectedToggleEnabled(sdModel.isEnabled());
        });

    }
}
