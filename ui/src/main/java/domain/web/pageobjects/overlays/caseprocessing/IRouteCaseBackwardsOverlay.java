package domain.web.pageobjects.overlays.caseprocessing;

import data.dto.RouteCaseBackwardsDto;

public interface IRouteCaseBackwardsOverlay {

    IRouteCaseBackwardsOverlay fillAllFields(RouteCaseBackwardsDto routeCaseBackwardsDto);

    IRouteCaseBackwardsOverlay clickTaskAdd();

    IRouteCaseBackwardsOverlay clickOK();
}
