package domain.web.featuresimpl.api;

import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

import java.util.List;
import java.util.Map;

public class DeleteEventsByCaseIdAndEventAsReportedFeature implements Feature {
    private final Map<String, List<String>> listOfcaseIDAndEventsAsReported;


    public DeleteEventsByCaseIdAndEventAsReportedFeature(Map<String, List<String>> listOfcaseIDAndEventsAsReported) {
        this.listOfcaseIDAndEventsAsReported = listOfcaseIDAndEventsAsReported;
    }

    @Override
    public void init() {
        TestContext.setAppUser(AppUser.SYSTEM_ADMIN_USER);
    }

    @Override
    public void execute() {
        for (String caseID : listOfcaseIDAndEventsAsReported.keySet()) {
            for (String eventAsReported : listOfcaseIDAndEventsAsReported.get(caseID)) {
                String reactionID = APIPageFactory.getCSRReactionQuery().getIdByCaseIdAndEventAsReported(caseID, eventAsReported);
                APIPageFactory.getAPIDelete().deleteSObjectsByListOfIds(List.of(reactionID), TestContext.getAppUser());
            }
        }
    }
}
