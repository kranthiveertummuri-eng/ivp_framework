package utils;

import domain.web.pageobjects.pages.APIPageFactory;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import repository.box.TemplateBoxDataRepo;
import data.enums.AppUser;

public class DeltaJson {
    @Test
    public static Response deltaJson(String intakeID, String user) {
        String delta_json_id = APIPageFactory.getInboxQuery().getDeltaJsonIDWithIntakeId(intakeID, AppUser.valueOf(user));
        System.out.println("intakeid: " + delta_json_id);
        TemplateBoxDataRepo json = new TemplateBoxDataRepo();
        Response resp = json.getDeltaJsonFile(delta_json_id);
        return resp;
    }
}
