package domain.web.featuresimpl.whole_test.promethium;

import data.enums.caseintake.Button;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class ELEM_124285_Impl implements Feature {

    private final String expectedBU;
    private final List<String> buttonsThatShouldBePresent = List.of(
            Button.BACK.getName(),
            Button.APPLY.getName(),
            Button.AUTO_CALCULATE_TARGET_BU.getName());

    public ELEM_124285_Impl(String expectedBU) {
        this.expectedBU = expectedBU;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .changeBU()
                .verifyIfSelectOptionModalIsOpened(true)
                .clickOnChangeBusinessUnitButton()
                .verifyCurrentBU(expectedBU)
                .verifyIfCurrentBUFieldIsEnabled(false)
                .verifyThatSelectTargetBusinessUnitFromTheListIsPresent()
                .verifyThatEnterJustificationTextAreaIsEnabled()
                .verifyThatButtonsArePresent(buttonsThatShouldBePresent);


    }
}
