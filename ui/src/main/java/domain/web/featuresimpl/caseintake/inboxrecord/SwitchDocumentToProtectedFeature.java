package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.Arrays;
import java.util.List;

import static utils.JavaScriptFunction.waitForHTML;

@Deprecated
public class SwitchDocumentToProtectedFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    List<SDDto> sdDtos;

    public SwitchDocumentToProtectedFeature(InboxComponentModel model, SDDto... sdDtos) {
        this.model = model;
        this.sdDtos = Arrays.asList(sdDtos);
    }

    @Override
    public void init() {
        openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        sdDtos.forEach(sdModel -> {
            SDTableFeature sdTableFeature = new SDTableFeature(sdModel);
            sdTableFeature.clickOnProtectedToggle(sdModel.getFileName());
        });
    }
}
