package domain.web.pageobjects.overlays.caseprocessing;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.dto.RouteCaseBackwardsDto;
import data.enums.caseintake.Button;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;

import java.util.Objects;

public class RouteCaseBackwardsOverlay implements IRouteCaseBackwardsOverlay {

    private final SelenideElement parent = Selenide.$x(".//div[contains(@class, 'slds-modal__container')][.//header//text()='" + UIStrings.ROUTE_CASE_BACKWARDS + "']");

    private final OverlaysComponent overlaysComponent = new OverlaysComponent(parent);

    @Override
    public IRouteCaseBackwardsOverlay fillAllFields(RouteCaseBackwardsDto routeCaseBackwardsDto) {

        if (Objects.nonNull(routeCaseBackwardsDto.getSelectAPreviousStage())) {
            overlaysComponent.selectComboboxField(UIStrings.SELECT_A_PREVIOUS_STAGE_TO_THE_ROUTE_THE_CASE_BACK_TO, routeCaseBackwardsDto.getSelectAPreviousStage());
        }

        if (Objects.nonNull(routeCaseBackwardsDto.getEnterRoutingComment())) {
            overlaysComponent.setValueToTextAreaField(UIStrings.ENTER_ROUTING_COMMENT_EXPLAINING_REASON_FOR_ROUTING_BACKWARDS, routeCaseBackwardsDto.getEnterRoutingComment());
            routeCaseBackwardsDto.getEnterRoutingComment();
        }

        if (Objects.nonNull(routeCaseBackwardsDto.getTaskSubject())) {
            overlaysComponent.setValueToInputField(UiSheetLabelsFromSnowflake_M_Z.SUBJECT__TASK_LIST__NA.getLocalizedLabel(), routeCaseBackwardsDto.getTaskSubject());
        }

        if (Objects.nonNull(routeCaseBackwardsDto.getTaskDescription())) {
            overlaysComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_D_L.DESCRIPTION__TASK_LIST__NA.getLocalizedLabel(), routeCaseBackwardsDto.getTaskDescription());
        }

        if (Objects.nonNull(routeCaseBackwardsDto.getTaskAssignee())) {
            overlaysComponent.selectComboboxField(UIStrings.ASSIGNEE, routeCaseBackwardsDto.getTaskAssignee());
        }

        if (Objects.nonNull(routeCaseBackwardsDto.getTaskDueDate())) {
            overlaysComponent.setValueToInputField(UIStrings.DUE_DATE, routeCaseBackwardsDto.getTaskDueDate());
        }

        return UnifiedPageFactory.getRouteCaseBackwardsOverlay();
    }

    @Override
    public IRouteCaseBackwardsOverlay clickTaskAdd() {
        overlaysComponent.clickButton(Button.ADD.getName());
        return UnifiedPageFactory.getRouteCaseBackwardsOverlay();
    }

    @Override
    public IRouteCaseBackwardsOverlay clickOK() {
        overlaysComponent.clickButton(Button.OK.getName());
        return UnifiedPageFactory.getRouteCaseBackwardsOverlay();
    }
}

