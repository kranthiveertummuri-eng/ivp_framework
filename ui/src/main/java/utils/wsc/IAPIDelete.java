package utils.wsc;

import data.enums.AppUser;

import java.util.List;

public interface IAPIDelete {
    void deleteSObjectsByListOfIds(List<String> recordIds, AppUser owner);
}
