package utils.wsc;

import data.enums.AppUser;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

import java.util.List;

public class APIDelete implements IAPIDelete {
    @Override
    public void deleteSObjectsByListOfIds(List<String> recordIds, AppUser owner) {
        WSC.delete(recordIds, owner);
    }
}
