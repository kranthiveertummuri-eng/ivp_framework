package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import helpers.EnvironmentHelper;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.List;

public class VerifyIsTranslationRequiredCheckboxEnabledFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<SDDto> sdDtos;
    private final boolean isEnabled;

    public VerifyIsTranslationRequiredCheckboxEnabledFeature(InboxComponentModel model, List<SDDto> sdDtos, boolean isEnabled) {
        this.model = model;
        this.sdDtos = sdDtos;
        this.isEnabled = isEnabled;
    }

    @Override
    public void init() {
        openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        if (EnvironmentHelper.ENV.getRelease().equalsIgnoreCase("2020R3")) {
            sdDtos.forEach(sdModel -> new SDTableFeature(sdModel).verifyIsTranslationRequiredCheckboxEnabled(isEnabled));
        }
    }
}
