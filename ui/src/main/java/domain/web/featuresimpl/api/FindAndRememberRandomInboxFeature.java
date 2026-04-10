package domain.web.featuresimpl.api;

import data.enums.AppUser;
import data.picklists.Status;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.DateUtil;
import utils.TestContext;

import java.time.LocalDateTime;

public class FindAndRememberRandomInboxFeature implements Feature {


    private final AppUser appUser;

    public FindAndRememberRandomInboxFeature(AppUser appUser) {
        this.appUser = appUser;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        String ownerId = APIPageFactory.getUserQuery().getUserIdByUsername(appUser.getUsername(), appUser);
        TestContext.setInboxId(APIPageFactory.getInboxQuery().getE2BInboxIdByStatusAndOwnerAndReceivedDate(Status.IN_PROGRESS.name(), ownerId, DateUtil.localDateTimeToBackendStringDateTime(LocalDateTime.now().minusDays(2))));
        TestContext.setInboxNumber(APIPageFactory.getInboxQuery().getInboxById(TestContext.getInboxId()));
    }
}
