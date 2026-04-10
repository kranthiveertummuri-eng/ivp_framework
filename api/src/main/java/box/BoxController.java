package box;

import data.models.box.FileUploadResponseRoot;
import data.models.box.FileUploadResponseRootNew;
import data.models.box.FolderCreateResponse;
import okhttp3.MultipartBody;
import retrofit.RetrofitCallAdapter;
import retrofit2.Response;

import java.util.List;

public class BoxController {

//    private static final String PARAM = ENV.getRelease().equalsIgnoreCase("V6") ? "1.0" : "multi-tenant";

    private static final String PARAM = "1.0";

    public static FileUploadResponseRoot uploadFile(String env, MultipartBody.Part configHandler, MultipartBody.Part attachment) {
        Response resp = RetrofitCallAdapter.execute(BoxClient.getSession().uploadFile(env, PARAM, configHandler, attachment));
        return (FileUploadResponseRoot) resp.body();
    }

    public static List<FolderCreateResponse> createFolder(String env, MultipartBody.Part configHandler) {
        return RetrofitCallAdapter.execute(BoxClient.getSession().createFolder(env, PARAM, configHandler)).body();
    }

    public static Ichicsrack downloadFile(String env, MultipartBody.Part configHandler) {
        return RetrofitCallAdapter.execute(BoxClientForXMLDownload.getSession().downloadXML(env, PARAM, configHandler)).body();
    }

    public static MCCIIN200101UV01 downloadFileR3(String env, MultipartBody.Part configHandler) {
        return RetrofitCallAdapter.execute(BoxClientForXMLDownload.getSession().downloadXMLR3(env, PARAM, configHandler)).body();
    }

    public static FileUploadResponseRootNew uploadFileNew(String env, MultipartBody.Part configHandler, MultipartBody.Part attachment) {
        Response resp = RetrofitCallAdapter.execute(BoxClient.getSessionNew().uploadFileNew(env, PARAM, configHandler, attachment));
        return (FileUploadResponseRootNew) resp.body();
    }

    public static List<FolderCreateResponse> createFolderNew(String env, MultipartBody.Part configHandler) {
        return RetrofitCallAdapter.execute(BoxClient.getSessionNew().createFolderNew(env, PARAM, configHandler)).body();
    }
}
