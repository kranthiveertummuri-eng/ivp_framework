package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.By;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyEventMedDRAFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private ICaseEventOverlay event;
    private EventComponentModel eventModel;
    private IMedDRABrowserOverlay medDRABrowserOverlay;
    private boolean useMedDRABrowserSearch;
    private String recordName;

    public VerifyEventMedDRAFeature(InboxComponentModel model, boolean useMedDRABrowserSearch, EventComponentModel eventModel) {
        this.model = model;
        this.eventModel = eventModel;
        this.useMedDRABrowserSearch = useMedDRABrowserSearch;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        event = page.getCaseEventComponent().openCaseEventOverlay();
        event.verifyPopupOpen();

        if (Objects.nonNull(eventModel.getEventAsReported())) {
            if (useMedDRABrowserSearch) {
                medDRABrowserOverlay = event.openMedDRABrowser();
                recordName = medDRABrowserOverlay.populateSearchTerm(eventModel.getEventAsReported())
                        .clickSearchButton()
                        .getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                event.verifyEventMedDRALLT(recordName);
            } else {
                fillEvent();
                medDRABrowserOverlay = event.openMedDRABrowser();
                recordName = medDRABrowserOverlay.clickSearchButton().getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                event.verifyEventMedDRALLT(recordName);
                recordName = eventModel.getEventAsReported();
            }
        }
        saveAndVerifyRecord();
    }

    private void saveAndVerifyRecord() {
        event.verifyPopupOpen().save();
        Selenide.refresh();
        waitForHTML();
        page.getCaseEventComponent()
                .verifyComponentExist()
                .verifyIsRowPresent(getRow());
    }

    private void fillEvent() {
        if (Objects.nonNull(eventModel.getEventAsReported()))
            event.fillEventAsReported(eventModel.getEventAsReported());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (eventModel.getEventAsReported() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Event As Reported")
                            .type(CellType.CONTENT)
                            .value(recordName)
                            .subLocator(new GridLocator(By.cssSelector("lightning-button")))
                            .build());
        }
        return row.build();
    }
}