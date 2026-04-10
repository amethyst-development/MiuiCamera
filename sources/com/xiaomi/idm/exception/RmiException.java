package com.xiaomi.idm.exception;

import com.xiaomi.idm.constant.ResponseCode;
import com.xiaomi.idm.util.LogUtil;
import com.xiaomi.onetrack.g.a;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class RmiException extends IDMException {
    private static final String TAG = "RmiException";

    public RmiException(int i10, String str) {
        super(i10, str);
    }

    public static RmiException createException(ExecutionException executionException) {
        RmiException rmiException;
        try {
            ResponseCode.RequestCode requestCodeFromCode = ResponseCode.RequestCode.fromCode(new JSONObject(executionException.getMessage()).getInt(a.d));
            rmiException = new RmiException(requestCodeFromCode.getCode(), requestCodeFromCode.getMsg());
        } catch (JSONException e) {
            LogUtil.e(TAG, e.getMessage(), e);
            rmiException = null;
        }
        return rmiException == null ? new RmiException(ResponseCode.UNKNOWN, ResponseCode.UNKNOWN_MSG) : rmiException;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + "; response code: " + getCode();
    }

    public int getResponseCode() {
        return getCode();
    }
}
