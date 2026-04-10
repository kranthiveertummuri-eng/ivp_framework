package domain.web.featuresimpl.caseintake.event;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import data.models.caseintake.EventComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IEventFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class EditEvent_Impl implements Feature {

    private final EventComponentModel eventModel;
    private final Boolean event_Re_Encoding_Required;
    private final String eventName;

    public EditEvent_Impl(String eventName, EventComponentModel eventModel, Boolean event_Re_Encoding_Required) {
        this.eventModel = eventModel;
        this.event_Re_Encoding_Required = event_Re_Encoding_Required;
        this.eventName = eventName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnEventInGrid(eventName)
                .clickOnEditButtonFullView();

        IEventFullViewEdit eventFullViewEdit = UnifiedPageFactory.getEventFullViewEdit();

        if(event_Re_Encoding_Required){
            eventFullViewEdit.setEventAsReportedAndPressEnter(eventModel.getEventAsReported())
                    .verifyEncodedSuccessfullyMessageAndClickClose();
        }

        if(Objects.nonNull(eventModel.getAlwaysSerious()))
            eventFullViewEdit.selectDeselectAlwaysSeriousCB(eventModel.getAlwaysSerious());

        if(Objects.nonNull(eventModel.getMedicallySignificantBoolean()))
                eventFullViewEdit.selectDeselectMedicallySignificantCB(eventModel.getMedicallySignificantBoolean());

        if(Objects.nonNull(eventModel.getCongenitalAnomalyBirthDefect()))
                eventFullViewEdit.clickCongenitalAnomalyBirthDefectCB();

        UnifiedPageFactory.getEventFullView().clickOnSaveButtonFullView();
        Selenide.sleep(15000);


        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}
