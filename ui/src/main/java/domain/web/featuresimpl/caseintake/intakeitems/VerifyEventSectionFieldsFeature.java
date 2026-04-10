package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.CodingStatus;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.assertj.core.api.Assertions;
import repository.codings.ConsumerCodingDataRepo;

import java.util.List;
import java.util.Objects;

import static data.picklists.CodingStatus.*;

public class VerifyEventSectionFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel intakeModel;
    private final EventComponentModel eventModel;
    private IIntakeItemRecordPage page;

    public VerifyEventSectionFieldsFeature(InboxComponentModel intakeModel, EventComponentModel eventModel) {
        this.intakeModel = intakeModel;
        this.eventModel = eventModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.ALL, intakeModel);
    }

    @Override
    public void execute() {
        ICaseEventOverlay caseEventOverlay = page.getCaseEventComponent().editRecord();

        if (Objects.nonNull(eventModel.getEventAsReported()))
            caseEventOverlay.verifyEventAsReportedEndDate(eventModel.getEventAsReported());
        if (Objects.nonNull(eventModel.getMedDraSOC()))
            caseEventOverlay.verifyMedDraSOC(eventModel.getMedDraSOC());
        if (Objects.nonNull(eventModel.getMedDraHLGT()))
            caseEventOverlay.verifyMedDraHLGT(eventModel.getMedDraHLGT());
        if (Objects.nonNull(eventModel.getMedDraHLT()))
            caseEventOverlay.verifyMedDraHLT(eventModel.getMedDraHLT());
        if (Objects.nonNull(eventModel.getMedDraPT()))
            caseEventOverlay.verifyMedDraPT(eventModel.getMedDraPT());
        if (Objects.nonNull(eventModel.getMedDraLLT()))
            caseEventOverlay.verifyMedDraLLT(eventModel.getMedDraLLT());
        if (Objects.nonNull(eventModel.getStartDate())) {
            caseEventOverlay.verifyStartDate(eventModel.getStartDate());
        }
        if (eventModel.getEventAsReported().isBlank())
            caseEventOverlay.verifyEventWarningDisplayed("The record is missing details.", true);
        if (Objects.nonNull(eventModel.getCodingStatus()))
            Assertions.assertThat(new ConsumerCodingDataRepo().getMedDraCodingRelatedBackendFields(intakeModel.getId()).getCodingStatus())
                    .isEqualTo(eventModel.getCodingStatus().name());
      //  caseEventOverlay.verifyEventWarningDisplayed("Event is not coded.", getUnsuccessfulCodingStatuses().contains(eventModel.getCodingStatus()));
        caseEventOverlay.cancel();
    }

    private List<CodingStatus> getUnsuccessfulCodingStatuses() {
        return List.of(ERROR, NOT_FOUND, MULTIPLE_FOUND, NOT_STARTED);
    }
}
