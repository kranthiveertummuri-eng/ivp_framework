package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;

import java.util.List;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.SAVE;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class SelectFieldsToDisplayOverlay extends AbstractOverlay implements ISelectFieldsToDisplayOverlay {
    private final SelenideElement parent = $(".modal-container.slds-modal__container "),

    save = parent.$$("button").find(exactText(LocalizationUtils.translate(SAVE.getName()))),
            addFiledBtn = parent.$x(".//button[@title = '" + LocalizationUtils.translate(UIStrings.MOVE_SELECTION_TO_VISIBLE_FIELDS) + "']"),
            cancelButton = parent.$$("button").find(exactText(CANCEL.getName()));

    @Override
    public ISelectFieldsToDisplayOverlay save() {
        save.shouldBe(enabled).click();
        return this;
    }

    @Override
    public ISelectFieldsToDisplayOverlay addFieldsToDisplay(List<String> columns) {
        waitForHTML();
        for (int i = 0; i < columns.size(); i++) {
            SelenideElement field = parent.$x(".//span[text() = '" + LocalizationUtils.translate(UIStrings.AVAILABLE_FIELDS) + "']/..//span[@title = '" + columns.get(i) + "']");
            if (field.exists()) {
                field.execute(jsClick());
                sleep(500);
                addFiledBtn.click();
            }
        }
        return CaseIntakePageFactory.getSelectFieldsToDisplayOverlay();
    }

}
