package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.List;

public class VerifyIntakeSDTableColumnsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SDTableFeature sdTableFeature;
    private final List<String> columns;
    private IIntakeItemRecordPage page;


    public VerifyIntakeSDTableColumnsFeature(InboxComponentModel model, SDDto sdDto, List<String> columns) {
        this.model = model;
        this.sdTableFeature = new SDTableFeature(sdDto);
        this.columns = columns;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        sdTableFeature.verifySDTableColumns(columns);
    }
}
