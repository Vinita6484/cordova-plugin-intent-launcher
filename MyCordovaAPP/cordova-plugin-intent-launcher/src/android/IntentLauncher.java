package com.vinita.intentlauncher;

import android.content.Intent;
import android.net.Uri;
import org.apache.cordova.*;
import org.json.JSONArray;
import org.json.JSONException;

public class IntentLauncher extends CordovaPlugin {
    @Override
    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        if ("launch".equals(action)) {
            String url = args.getString(0);
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            cordova.getActivity().startActivity(intent);
            callbackContext.success("Intent launched");
            return true;
        }
        callbackContext.error("Invalid action");
        return false;
    }
}