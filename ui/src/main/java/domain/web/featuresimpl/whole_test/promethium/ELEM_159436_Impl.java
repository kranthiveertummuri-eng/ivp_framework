package domain.web.featuresimpl.whole_test.promethium;

import data.constans.UIStrings;
import data.picklists.Justification;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_159436_Impl implements Feature {

    private final String csrLocalId;

    public ELEM_159436_Impl(String csrLocalId) {
        this.csrLocalId = csrLocalId;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickMenuItem(UIStrings.LOCAL_PACKET_DELETE);
        UnifiedPageFactory.getLocalPacketDeleteOverlay()
                .verifyDeleteJustification(Justification.OTHER.getValue())
                .setDeleteJustificationOther(UIStrings.OTHER_JUSTIFICATION)
                .clickDelete()
                .verifyConfirmationMessage(UIStrings.THERE_ARE_REPORTS_SCHEDULED_AGAINST_THIS_LOCAL_PACKET)
                .clickCancel()
                .verifyIfDeletedIconIsPresent(false);

        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickMenuItem(UIStrings.LOCAL_PACKET_DELETE);
        UnifiedPageFactory.getLocalPacketDeleteOverlay()
                .setDeleteJustification(Justification.OTHER.getValue())
                .setDeleteJustificationOther(UIStrings.OTHER_JUSTIFICATION)
                .clickDelete()
                .clickOK()
                .verifyToastMessage(UIStrings.LOCAL_PACKET_HAS_BEEN_SUCCESSFULLY_DELETED)
                .verifyIfDeletedIconIsPresent(true)
                .clickDeletedIcon()
                .verifyDeletedIconTooltipFieldsAreNotEmpty();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToLocalCaseItemsPage();
        UnifiedPageFactory.getNavigationMenu()
                .openCSRLocalItem()
                .selectWorklist("Deleted Local Packets")
                .verifyIfCaseCanBeFoundInCurrentWorklist(csrLocalId, true)
                .selectWorklist("Local Cases")
                .verifyIfCaseCanBeFoundInCurrentWorklist(csrLocalId, false);
    }
}
