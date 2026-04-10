package domain.web.featuresimpl.caseprocessing;

import data.constans.UIStrings;
import data.picklists.Justification;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import helpers.DateHelper;

public class DeleteLocalPacketAndVerify implements Feature {

    private final Boolean isLocalCOI;

    public DeleteLocalPacketAndVerify(Boolean isLocalCOI) {
        this.isLocalCOI =isLocalCOI;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickMenuItem(UIStrings.LOCAL_PACKET_DELETE);
        UnifiedPageFactory.getLocalPacketDeleteOverlay()
                .setDeleteJustification(Justification.OTHER.getValue())
                .setDeleteJustificationOther(UIStrings.OTHER_JUSTIFICATION)
                .clickDelete();

        if(!isLocalCOI){
            UnifiedPageFactory.getLocalPacketDeleteConfirmOverlay().clickOK();
        }

        UnifiedPageFactory.getLocalPacketView()
                .verifyToastMessage(UIStrings.LOCAL_PACKET_HAS_BEEN_SUCCESSFULLY_DELETED)
                .verifyIfDeletedIconIsPresent(true)
                .clickDeletedIcon()
                .verifyDeletedIconTooltipFieldsAreNotEmpty()
                .verifyDeleteDate(DateHelper.getCurrentDate())
                .verifyDeleteJustification(Justification.OTHER.getValue())
                .verifyDeleteJustificationOther(UIStrings.OTHER_JUSTIFICATION);
    }
}
