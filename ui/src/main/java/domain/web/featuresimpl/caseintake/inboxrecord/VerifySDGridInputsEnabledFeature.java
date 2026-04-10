package domain.web.featuresimpl.caseintake.inboxrecord;

import com.google.common.collect.ImmutableMap;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SDGridInput;
import domain.web.featuresimpl.Feature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.List;
import java.util.function.Consumer;

import static data.enums.caseintake.SDGridCheckbox.*;
import static data.enums.caseintake.SDGridToggle.ADD_TO_ALL_GROUPS;
import static data.enums.caseintake.SDGridToggle.PROTECTED;
import static utils.JavaScriptFunction.waitForHTML;


public class VerifySDGridInputsEnabledFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SDTableFeature tableFeature;
    private final List<SDGridInput> sdGridInputs;
    private final boolean isEnabled;
    private final ImmutableMap<SDGridInput, Consumer<Boolean>> sdGridInputVerifierMap;

    public VerifySDGridInputsEnabledFeature(InboxComponentModel model, SDDto sdDto, List<SDGridInput> sdGridInputs, boolean isEnabled) {
        this.model = model;
        this.tableFeature = new SDTableFeature(sdDto);
        this.sdGridInputs = sdGridInputs;
        this.isEnabled = isEnabled;
        this.sdGridInputVerifierMap = getSDGridInputVerifierMap();
    }

    @Override
    public void init() {
        openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        sdGridInputs.forEach(sdGridInput -> sdGridInputVerifierMap.get(sdGridInput).accept(isEnabled));
    }

    private ImmutableMap<SDGridInput, Consumer<Boolean>> getSDGridInputVerifierMap() {
        return ImmutableMap.<SDGridInput, Consumer<Boolean>>builder()
                .put(SELECT_FOR_PREVIEWING, tableFeature::verifySelectForPreviewingCheckboxEnabled)
                .put(PROTECTED, tableFeature::verifyProtectedToggleEnabled)
                .put(ADD_TO_ALL_GROUPS, tableFeature::verifyAddToAllGroupsToggleEnabled)
                .put(SEND_FOR_PROCESSING, tableFeature::verifySendForProcessingEnabled)
                .put(IS_REDACTED, tableFeature::verifyIsRedactedCheckboxEnabled)
                .put(IS_TRANSLATION_REQUIRED, tableFeature::verifyIsTranslationRequiredCheckboxEnabled)
                .build();
    }
}
