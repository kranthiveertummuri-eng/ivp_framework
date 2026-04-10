package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.recordinformation.ICaseStudyFullView;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.StudyComponentModel;
import org.openqa.selenium.By;
import utils.LocalizationUtils;

import java.util.Objects;

public class VerifyStudyAllFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final StudyComponentModel studyComponentModel;
    private IIntakeItemRecordPage page;

    public VerifyStudyAllFieldsFeature(InboxComponentModel model, StudyComponentModel studyComponentModel) {
        this.model = model;
        this.studyComponentModel = studyComponentModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        Row row = getRow();
        final ICaseStudyFullView reporterOverlay = page.getStudyComponent().openRelatedRecord(row);
        if (Objects.nonNull(studyComponentModel.getProtocolId()))
            reporterOverlay.verifyProtocolId(studyComponentModel.getProtocolId());
        if (Objects.nonNull(studyComponentModel.getStudyType()))
            reporterOverlay.verifyStudyType(studyComponentModel.getStudyType());
        if (Objects.nonNull(studyComponentModel.getStudyName()))
            reporterOverlay.verifyStudyDescription(studyComponentModel.getStudyName());
    }

    private Row getRow() {
        return Row.builder().cell(Cell.builder()
                        .columnName(LocalizationUtils.translate("Protocol ID"))
                        .type(CellType.CONTENT)
                        .value(studyComponentModel.getProtocolId())
                        .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                        .build())
                .build();
    }
}
