package domain.web.featuresimpl.globalheader;

import data.dto.ToasterPopupDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Objects;

public class VerifyToasterPopupDisplayedFeature implements Feature {

private final ToasterPopupDto toasterPopupDto;

    public VerifyToasterPopupDisplayedFeature(ToasterPopupDto toasterPopupDto) {
        this.toasterPopupDto = toasterPopupDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (Objects.nonNull(toasterPopupDto.getTitle())) {
            UnifiedPageFactory.getToasterOverlay()
                    .verifyToasterTitle(toasterPopupDto.getTitle());
        }
        if (Objects.nonNull(toasterPopupDto.getMessage())) {
            UnifiedPageFactory.getToasterOverlay()
                    .verifyToasterMessage(toasterPopupDto.getMessage());
        }

    }
}