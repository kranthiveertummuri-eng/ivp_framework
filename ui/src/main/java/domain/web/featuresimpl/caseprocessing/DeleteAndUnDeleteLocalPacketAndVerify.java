package domain.web.featuresimpl.caseprocessing;

import data.constans.UIStrings;
import data.picklists.Justification;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import helpers.DateHelper;
import utils.DateUtil;
import utils.pdf.util.DataFormatUtil;

import java.time.LocalDateTime;
import java.util.Date;

import static utils.JavaScriptFunction.waitForHTML;

public class DeleteAndUnDeleteLocalPacketAndVerify implements Feature {

    private final Boolean isLocalCOI;

    public DeleteAndUnDeleteLocalPacketAndVerify(Boolean isLocalCOI) {
        this.isLocalCOI =isLocalCOI;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        waitForHTML();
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
                .verifyDeletedIconTooltipFieldsAreNotEmpty();

        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickMenuItem(UIStrings.LOCAL_PACKET_UNDELETE);

        UnifiedPageFactory.getLocalPacketUnDeleteOverlay()
                .setUnDeleteJustification(Justification.OTHER.getValue())
                .setUnDeleteJustificationOther(UIStrings.OTHER_JUSTIFICATION)
                .clickUnDelete();

        UnifiedPageFactory.getLocalPacketView()
                .verifyToastMessage(UIStrings.LOCAL_PACKET_HAS_BEEN_SUCCESSFULLY_UNDELETED)
                .verifyUndeleteDate(DateHelper.dateFormDMYWithDash.format(LocalDateTime.now()).toUpperCase())
                .verifyUndeleteJustification(Justification.OTHER.getValue())
                .verifyUndeleteJustificationOther(UIStrings.OTHER_JUSTIFICATION)
                .verifyIfDeletedIconIsPresent(false);
    }
}
