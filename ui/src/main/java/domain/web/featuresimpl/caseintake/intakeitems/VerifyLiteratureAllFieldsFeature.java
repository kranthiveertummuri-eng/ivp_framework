package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.recordinformation.ILiteratureFullView;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.LiteratureComponentModel;
import org.openqa.selenium.By;

import java.util.Objects;

public class VerifyLiteratureAllFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final LiteratureComponentModel literatureModel;
    private IIntakeItemRecordPage page;

    public VerifyLiteratureAllFieldsFeature(InboxComponentModel model, LiteratureComponentModel literatureModel) {
        this.model = model;
        this.literatureModel = literatureModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        Row row = getRow();
        final ILiteratureFullView reporterOverlay = page.getLiteratureComponent().openRelatedRecord(row);
        if (Objects.nonNull(literatureModel.getJournal()))
            reporterOverlay.verifyJournal(literatureModel.getJournal());
        if (Objects.nonNull(literatureModel.getYear()))
            reporterOverlay.verifyYear(literatureModel.getYear());
        if (Objects.nonNull(literatureModel.getVolume()))
            reporterOverlay.verifyVolume(literatureModel.getVolume());
        if (Objects.nonNull(literatureModel.getPages()))
            reporterOverlay.verifyPages(literatureModel.getPages());
        if (Objects.nonNull(literatureModel.getAuthor()))
            reporterOverlay.verifyAuthor(literatureModel.getAuthor());
        if (Objects.nonNull(literatureModel.getTitle()))
            reporterOverlay.verifyTitle(literatureModel.getTitle());
    }

    private Row getRow() {
        return Row.builder().cell(Cell.builder()
                        .columnName("Author")
                        .type(CellType.CONTENT)
                        .value(literatureModel.getAuthor())
                        .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                        .build())
                .build();
    }
}
