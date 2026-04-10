package domain.web.page_objects_unified.overlays;

import data.picklists.ProductIndicatorSnowflake;
import domain.web.page_objects_unified.pages.IGlobalFormsFullView;

public interface IProceedRecordGlobalFormsOverlay {
    IProceedRecordGlobalFormsOverlay selectOptionToProceed(ProductIndicatorSnowflake option);

    IGlobalFormsFullView clickProceed();
}
