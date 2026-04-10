package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.itemcomponents.ICSAttachmentComponent;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.openqa.selenium.By;

import java.util.HashMap;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyAttachmentTypeFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel intake;
    private IIntakeItemRecordPage page;
    private HashMap<SDDto, String> hashModel;

    public VerifyAttachmentTypeFeature(InboxComponentModel intake, HashMap<SDDto, String> hashModel) {
        this.intake = intake;
        this.hashModel = hashModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, intake);
    }


    @Override
    public void execute() {
        waitForHTML();
        ICSAttachmentComponent attachmentComponent = page.getAttachmentComponent();
        attachmentComponent.scrollTo();
        for (int i = 0; i < hashModel.size(); i++) {
            SDDto modelKey = (SDDto) hashModel.keySet().toArray()[i];
            String value = hashModel.get(modelKey);
            attachmentComponent.isRowDisplayed(getRow(modelKey, value), true);
        }
    }


    private Row getRow(SDDto model, String fileType) {
        Row.RowBuilder row = Row.builder();
        row.cell(
                Cell.builder()
                        .columnName("Document Name")
                        .type(CellType.CONTENT)
                        .value(model.getFileName())
                        .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                        .build());
        row.cell(
                Cell.builder()
                        .columnName("Type")
                        .type(CellType.CONTENT)
                        .value(fileType)
                        .subLocator(new GridLocator(By.cssSelector("lightning-base-formatted-text")))
                        .build());
        return row.build();
    }
}