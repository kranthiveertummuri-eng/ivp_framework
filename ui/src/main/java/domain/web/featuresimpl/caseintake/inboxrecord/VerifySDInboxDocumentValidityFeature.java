package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.Arrays;
import java.util.List;


public class VerifySDInboxDocumentValidityFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final List<SDDto> sdDtos;


    public VerifySDInboxDocumentValidityFeature(InboxComponentModel model, SDDto... sdDtos) {
        this.model = model;
        this.sdDtos = Arrays.asList(sdDtos);
    }

    @Override
    public void init() {
        openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        sdDtos.forEach(sdModel ->
                new SDTableFeature(sdModel).verifyValidityDocumentStatus(Boolean.valueOf(sdModel.getDocumentValidity())));
    }
}
