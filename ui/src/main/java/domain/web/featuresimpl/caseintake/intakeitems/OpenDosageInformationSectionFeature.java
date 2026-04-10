package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import org.openqa.selenium.By;

public class OpenDosageInformationSectionFeature extends IntakeRecordBaseFeature implements Feature {
    private final DosageComponentModel dosageModel;

    public OpenDosageInformationSectionFeature(DosageComponentModel dosageModel) {
        this.dosageModel = dosageModel;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProductFullView()
                .clickOnDosageInformationInGrid(dosageModel.getStartDate());
    }
}
