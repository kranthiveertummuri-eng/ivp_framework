package domain.web.featuresimpl.caseintake.inboxrecord;

import com.google.common.collect.ImmutableMap;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SDGridInput;
import domain.web.featuresimpl.Feature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.List;
import java.util.function.Consumer;

import static data.enums.caseintake.SDGridToggle.ADD_TO_ALL_GROUPS;
import static data.enums.caseintake.SDGridToggle.PROTECTED;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifySDGridCheckboxesCheckedFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SDTableFeature tableFeature;
    private final List<SDGridInput> sdGridInputs;
    private final boolean isChecked;

    public VerifySDGridCheckboxesCheckedFeature(InboxComponentModel model, SDDto sdDto, List<SDGridInput> sdGridInputs, boolean isChecked) {
        this.model = model;
        this.tableFeature = new SDTableFeature(sdDto);
        this.sdGridInputs = sdGridInputs;
        this.isChecked = isChecked;
    }

    @Override
    public void init() {
        openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        ImmutableMap<SDGridInput, Consumer<Boolean>> sdGridCheckboxVerifierMap = getSDGridCheckboxVerifierMap();
        sdGridInputs.forEach(sdGridInput -> sdGridCheckboxVerifierMap.get(sdGridInput).accept(isChecked));
    }

    private ImmutableMap<SDGridInput, Consumer<Boolean>> getSDGridCheckboxVerifierMap() {
        waitForHTML();
        return ImmutableMap.<SDGridInput, Consumer<Boolean>>builder()
                .put(PROTECTED, tableFeature::verifyProtectedToggleSwitchedOn)
                .put(ADD_TO_ALL_GROUPS, tableFeature::verifyAddToAllGroupsToggleSwitchedOn)
                .build();
    }
}
