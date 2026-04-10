package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ParentProductHistoryPageTooltips;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IParentProductHistoryFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyParentProductHistoryPageTooltipsFeature extends IntakeRecordBaseFeature implements Feature {
    private final String productName;

    public VerifyParentProductHistoryPageTooltipsFeature(String productName) {
        this.productName = productName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IParentProductHistoryFullView iParentProductHistoryFullView = UnifiedPageFactory.getParentFullViewPage()
                .clickOnParentsProductHistoryOnGrid(productName);
        iParentProductHistoryFullView
                .verifyFieldTooltip(ParentProductHistoryPageTooltips.NAME_PART_INVENTED_NAME.getLabel(), ParentProductHistoryPageTooltips.NAME_PART_INVENTED_NAME.getTootTip())
                .verifyFieldTooltip(ParentProductHistoryPageTooltips.NAME_PART_SCIENTIFIC_NAME.getLabel(), ParentProductHistoryPageTooltips.NAME_PART_SCIENTIFIC_NAME.getTootTip())
                .verifyFieldTooltip(ParentProductHistoryPageTooltips.NAME_PART_TRADEMARK_NAME.getLabel(), ParentProductHistoryPageTooltips.NAME_PART_TRADEMARK_NAME.getTootTip())
                .verifyFieldTooltip(ParentProductHistoryPageTooltips.NAME_PART_STRENGTH_NAME.getLabel(), ParentProductHistoryPageTooltips.NAME_PART_STRENGTH_NAME.getTootTip())
                .verifyFieldTooltip(ParentProductHistoryPageTooltips.NAME_PART_FORM_NAME.getLabel(), ParentProductHistoryPageTooltips.NAME_PART_FORM_NAME.getTootTip())
                .verifyFieldTooltip(ParentProductHistoryPageTooltips.NAME_PART_CONTAINER_NAME.getLabel(), ParentProductHistoryPageTooltips.NAME_PART_CONTAINER_NAME.getTootTip())
                .verifyFieldTooltip(ParentProductHistoryPageTooltips.NAME_PART_DEVICE_NAME.getLabel(), ParentProductHistoryPageTooltips.NAME_PART_DEVICE_NAME.getTootTip())
                .verifyFieldTooltip(ParentProductHistoryPageTooltips.NAME_PART_INTENDED_USE_NAME.getLabel(), ParentProductHistoryPageTooltips.NAME_PART_INTENDED_USE_NAME.getTootTip())
                .verifyFieldTooltip(ParentProductHistoryPageTooltips.MPID.getLabel(), ParentProductHistoryPageTooltips.MPID.getTootTip())
                .verifyFieldTooltip(ParentProductHistoryPageTooltips.MPID_VERSION_DATE_NUMBER.getLabel(), ParentProductHistoryPageTooltips.MPID_VERSION_DATE_NUMBER.getTootTip());
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}
