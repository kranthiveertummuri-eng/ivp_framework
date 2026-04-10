package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.caseintake.ICPOverlayTemplate;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.EnumUtil;

import static com.codeborne.selenide.Selenide.$$;
import static data.enums.caseintake.Elements.COMBOBOX;
import static data.enums.caseintake.Elements.INPUT;

public class CaseReferenceOverlay implements ICaseReferenceOverlay {

    private final SelenideElement parent = $$("h2").find(Condition.exactText("New Case Reference")).closest(".modal-container");
    private final ICPOverlayTemplate caseReferenceOverlay = CaseIntakePageFactory.getIntakePageOverlay(parent);
    private SelenideElement cancelButton = parent.$$("button").find(Condition.exactText("Cancel"));

    @Override
    public ICaseReferenceOverlay verifyInputFieldsDisabled() {
        EnumUtil.getEnumString(CaseReferenceOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> caseReferenceOverlay.verifyInputFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getCaseReferenceOverlay();
    }

    @Override
    public ICaseReferenceOverlay verifyComboboxFieldsDisabled() {
        EnumUtil.getEnumString(CaseReferenceOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> caseReferenceOverlay.verifyComboboxFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getCaseReferenceOverlay();
    }

    @Override
    public ICaseReferenceOverlay verifyInputFieldsEnabled() {
        EnumUtil.getEnumString(CaseReferenceOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> caseReferenceOverlay.verifyInputFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getCaseReferenceOverlay();
    }

    @Override
    public ICaseReferenceOverlay verifyComboboxFieldsEnabled() {
        EnumUtil.getEnumString(CaseReferenceOverlayFields.class, r -> r.getKey().equals(COMBOBOX.getName()))
                .forEach(r -> caseReferenceOverlay.verifyComboboxFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getCaseReferenceOverlay();
    }

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.click();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Getter
    @AllArgsConstructor
    public enum CaseReferenceOverlayFields {
        REFERENCE_ID(INPUT.getName(), "Reference Id"),
        NOTE(INPUT.getName(), "Note"),
        TYPE(INPUT.getName(), "Type"),
        SAFETY_CASE_ID(INPUT.getName(), "Safety Case ID"),
        INTERNAL_EXTERNAL(COMBOBOX.getName(), "Internal / External");

        public final String key;
        public final String name;
    }
}
