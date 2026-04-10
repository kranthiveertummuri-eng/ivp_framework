package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDosageOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

public class VerifyDosageInformationFilledFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private DosageComponentModel dosageModel;
    private int record;
    private IDosageOverlay dosageOverlay;


    public VerifyDosageInformationFilledFeature(InboxComponentModel model, DosageComponentModel dosageModel, int record) {
        this.model = model;
        this.dosageModel=dosageModel;
        this.record=record;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        dosageOverlay = page.getDosageInformationComponent().clickOnRecord(record);
        if (Objects.nonNull(dosageModel.getDosageText()))
            dosageOverlay.verifyDosage(dosageModel.getDosageText());
        if (Objects.nonNull(dosageModel.getRouteOfAdministration()))
            dosageOverlay.verifyROA(dosageModel.getRouteOfAdministration());
        if (Objects.nonNull(dosageModel.getParentRouteOfAdministration()))
            dosageOverlay.verifyParentROA(dosageModel.getParentRouteOfAdministration());
        dosageOverlay.closeDosageInfo();
    }
}