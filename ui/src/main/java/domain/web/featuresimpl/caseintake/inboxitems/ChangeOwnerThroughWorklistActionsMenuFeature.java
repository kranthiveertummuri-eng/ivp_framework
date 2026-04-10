package domain.web.featuresimpl.caseintake.inboxitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

public class ChangeOwnerThroughWorklistActionsMenuFeature extends InboxItemBaseFeature implements Feature {

    private final String recordNumber;
    private final TableFeature tableFeature;
    private final String owner;
    private String ownerType;
    private IInboxItemsPage page;

    public ChangeOwnerThroughWorklistActionsMenuFeature(String recordNumber, String owner, String ownerType) {
        this.recordNumber = recordNumber;
        this.owner = owner;
        tableFeature = new TableFeature(InboxComponentModel.builder().intakeItem(recordNumber).build());
        this.ownerType = ownerType;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IChangeOwnerOverlay iChangeOwnerOverlay = tableFeature.openChangeOwnerOverlay();
        if(Objects.nonNull(ownerType)) {
            iChangeOwnerOverlay.selectOwnerType(ownerType);
        }
        iChangeOwnerOverlay
                .selectOwner(owner)
                .save();
    }
}