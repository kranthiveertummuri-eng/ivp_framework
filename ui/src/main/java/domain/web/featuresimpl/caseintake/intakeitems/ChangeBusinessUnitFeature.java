package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.IChangeBUOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.apache.commons.lang3.RandomStringUtils;
import utils.TimeUtils;

import java.util.Objects;

import static utils.TimeUtils.TIMEOUT_L;

public class ChangeBusinessUnitFeature implements Feature {

    private final String targetBU;

    private String warningMessage;

    public ChangeBusinessUnitFeature(String targetBU) {
        this.targetBU = targetBU;
    }

    public ChangeBusinessUnitFeature(String targetBU, String warningMessage) {
        this.targetBU = targetBU;
        this.warningMessage = warningMessage;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IChangeBUOverlay iChangeBUOverlay = CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .changeBU()
                .clickOnChangeBusinessUnitButton()
                .verifyApplyButtonEnabled(false)
                .selectTargetBU(targetBU)
                .setJustificationMessage(RandomStringUtils.randomAlphabetic(50))
                .clickApply();
        if (Objects.nonNull(warningMessage)) {
            iChangeBUOverlay.verifyDialogWarningMessage(warningMessage);

        }
        iChangeBUOverlay.clickContinue();
        TimeUtils.waitABit(TIMEOUT_L);
    }
}
