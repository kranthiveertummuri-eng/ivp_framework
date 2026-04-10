package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.models.caseprocessing.LocalEventComponentModel;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.pageobjects.components.FullViewComponent;
import org.testng.Assert;
import utils.TimeUtils;

import java.util.Objects;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class LocalPacketEventView implements ILocalPacketEventView {

    private final SelenideElement parent = $x("//*[contains(name(),'flexipage-record-home-pinned-header')]");
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);
    @Override
    public ILocalPacketEventView clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getLocalPacketEventView();
    }

    @Override
    public ILocalPacketEventView verifyEventReported(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.EVENT_AS_REPORTED__EVENT__EVENT_INFORMATION.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_D_L.EVENT_AS_REPORTED__EVENT__EVENT_INFORMATION.getLocalizedLabel()), value, "Event As Reported does not match");
        return UnifiedPageFactory.getLocalPacketEventView();
    }

    @Override
    public ILocalPacketEventView verifyEventReportedLanguage(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UIStrings.EVENT_AS_REPORTED_REPORTING_LANGUAGE).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UIStrings.EVENT_AS_REPORTED_REPORTING_LANGUAGE), value, "Event As Reported (Reporting Language) does not match");
        return UnifiedPageFactory.getLocalPacketEventView();
    }

    @Override
    public ILocalPacketEventView verifyAllFields(LocalEventComponentModel localEventComponentModel) {

        if (Objects.nonNull(localEventComponentModel.getEventAsReported())) {
            verifyEventReported(localEventComponentModel.getEventAsReported());
        }
        if (Objects.nonNull(localEventComponentModel.getEventAsReportedReportingLanguage())) {
            verifyEventReportedLanguage(localEventComponentModel.getEventAsReportedReportingLanguage());
        }

        return UnifiedPageFactory.getLocalPacketEventView();
    }


}
