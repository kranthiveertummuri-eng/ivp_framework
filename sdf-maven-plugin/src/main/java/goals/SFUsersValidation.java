package goals;

import data.enums.AppUser;
import userpassverification.SfUsersReport;
import userpassverification.SfWebConnector;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import lombok.extern.java.Log;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;

import java.util.Map;

import static userpassverification.SFPasswordException.EXCEPTION;

@Log
@Mojo(name = "UsersValidity", defaultPhase = LifecyclePhase.COMPILE)
public class SFUsersValidation extends AbstractMojo {

    Multimap<String, String> usersRequiredPasswordChange = ArrayListMultimap.create();

    @Parameter(property = "skip", defaultValue = "false")
    private boolean skip;

    @Override
    public void execute() {
        if (!skip) {
            Map<String, String> allUsernamesAndPasswords = AppUser.getAllUsernamesAndPasswords();
            for (Map.Entry<String , String> user : allUsernamesAndPasswords.entrySet()) {
                String username = user.getKey();
                String password = user.getValue();
                System.out.println("Username: " + username + " Password: " + password);

                try {
                    SfWebConnector.getAPIConnectionForUser(username, password);
                } catch (Exception e) {
                    usersRequiredPasswordChange.put("Polonium", username);
                    log.info(EXCEPTION.getNotification() + username);
                }
                SfUsersReport.generateReport(usersRequiredPasswordChange);
            }

        }
    }

}