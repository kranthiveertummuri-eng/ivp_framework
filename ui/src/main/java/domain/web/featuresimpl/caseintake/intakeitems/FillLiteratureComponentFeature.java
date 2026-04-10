package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ILiteratureOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.LiteratureComponentModel;

import java.util.Objects;


public class FillLiteratureComponentFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final LiteratureComponentModel literatureComponentModel;
    private IIntakeItemRecordPage page;
    private ILiteratureOverlay literature;

    public FillLiteratureComponentFeature(InboxComponentModel model, LiteratureComponentModel literatureComponentModel) {
        this.model = model;
        this.literatureComponentModel = literatureComponentModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        literature = page.getLiteratureComponent().openLiteratureOverlay();
        fillLiteratureComponent();
        literature.save();
    }

    private void fillLiteratureComponent() {
        if (Objects.nonNull(literatureComponentModel.getAuthor()))
            literature.fillAuthor(literatureComponentModel.getAuthor());
        if (Objects.nonNull(literatureComponentModel.getTitle()))
            literature.fillTitle(literatureComponentModel.getTitle());
        if (Objects.nonNull(literatureComponentModel.getJournal()))
            literature.fillJournal(literatureComponentModel.getJournal());
        if (Objects.nonNull(literatureComponentModel.getYear()))
            literature.fillYear(literatureComponentModel.getYear());
        if (Objects.nonNull(literatureComponentModel.getVolume()))
            literature.fillVolume(literatureComponentModel.getVolume());
        if (Objects.nonNull(literatureComponentModel.getPages()))
            literature.fillPages(literatureComponentModel.getPages());
        if (Objects.nonNull(literatureComponentModel.getDigitalObjectIdentifier()))
            literature.fillDigitalObjectIdentifier(literatureComponentModel.getDigitalObjectIdentifier());
    }
}