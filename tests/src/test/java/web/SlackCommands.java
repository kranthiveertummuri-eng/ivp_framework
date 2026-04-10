package web;

import com.slack.api.Slack;
import com.slack.api.bolt.App;
import com.slack.api.bolt.jetty.SlackAppServer;
import data.enums.AppUser;
import data.models.salesforce.SlackMap;
import data.models.token.Body;
import data.models.token.Login;
import data.models.token.Token;
import lombok.SneakyThrows;
import lombok.extern.java.Log;
import org.aeonbits.owner.ConfigFactory;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import salesforce.SalesforceController;

import java.util.List;

@Log
public class SlackCommands {

    public static void main(String[] args) throws Exception {
        System.setProperty("SLACK_BOT_TOKEN", System.getenv("SLACK_BOT_TOKEN"));
        System.setProperty("SLACK_SIGNING_SECRET", System.getenv("SLACK_SIGNING_SECRET"));

        // App expects env variables (SLACK_BOT_TOKEN, SLACK_SIGNING_SECRET)
        App app = new App();

        app.command("/password", (req, ctx) -> {
            return ctx.ack(":wave: Hello!");

        });
        SlackAppServer server = new SlackAppServer(app);
        server.start(); // https://c03b-178-134-154-239.eu.ngrok.io/slack/events
    }


    @Test
    @Parameters({"environment"})
    public void verifyPasswords(@Optional("DEVA0001") String environment) {
       ConfigFactory.setProperty("env", environment);
         String message = String.format("Incorrect passwords (%s): ", environment);
        String defaultMessage = message;
        List<AppUser> users = getUserModels();
        for (int i = 0; i < users.size(); i++) {
            log.info("User = " + users.get(i).getName());
            int code = verifyUser(users.get(i));
            if (code != 200) {
                message = message.concat("\n" + users.get(i).getUsername());
            }
        }
        String result = defaultMessage.equals(message) ? String.format("Password for all users are correct (%s) :tada:", environment) : message;
        publishMessage(SlackMap.get("password_check_channel"), result);
    }

    @SneakyThrows
    private void publishMessage(String id, String text) {
        var client = Slack.getInstance().methods();
        var result = client.chatPostMessage(r -> r
                .token(SlackMap.get("app_token"))
                .channel(id)
                .text(text));
        log.info("Result = " + result.toString());
    }

    private int verifyUser(AppUser user) {
        Token customToken = Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(user.getUsername())
                                .password(user.getPassword())
                                .build())
                        .build())
                .build();
        int statusCode = 0;
        try {
            statusCode = SalesforceController.getSessionIdByUSer(customToken).raw().code();
        } catch (RuntimeException e) {
            //Nothing to do
        }
        return statusCode;
    }

    private List<AppUser> getUserModels() {
        return List.of(
                AppUser.US_GLOBAL_INTAKE_USER_1,
                AppUser.CASE_INTAKE_US_SUPERVISOR,
                AppUser.CASE_INTAKE_EU_USER1,
                AppUser.CASE_INTAKE_EU_SUPERVISOR
        );
    }
}
