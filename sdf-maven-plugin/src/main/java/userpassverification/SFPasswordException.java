package userpassverification;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import data.enums.AppUser;
import goals.SFUsersValidation;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.extern.java.Log;

import java.util.Map;

@Log
@AllArgsConstructor
@Getter
public enum SFPasswordException {


    NO_USER_NOTIFICATION("All Passwords are working"),
    EXCEPTION("Either Password is wrong or, change the password for user: ");

    private String notification;

}
