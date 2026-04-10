package domain.web.pageobjects.overlays.caseintake;

import java.util.List;

public interface ISelectFieldsToDisplayOverlay {

    ISelectFieldsToDisplayOverlay save();

    ISelectFieldsToDisplayOverlay addFieldsToDisplay(List<String> columns);
}
