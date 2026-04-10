package com.iqiyi.android.qigsaw.core.splitinstall.remote;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.core.a;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.ProcessUtil;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.splitinstall.SplitPendingUninstallManager;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManagerService;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitPathManager;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class SplitInstallSupervisor {
    private static final String TAG = "SplitInstallSupervisor";

    public interface Callback {
        void onCancelInstall(int i10, Bundle bundle);

        void onDeferredInstall(Bundle bundle);

        void onDeferredUninstall(Bundle bundle);

        void onError(Bundle bundle);

        void onGetSession(int i10, Bundle bundle);

        void onGetSessionStates(List<Bundle> list);

        void onStartInstall(int i10, Bundle bundle);
    }

    public static Bundle bundleErrorCode(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("error_code", i10);
        return bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int createSessionId(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(a.g(str).toString().getBytes("UTF-8"));
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i10 = b & 255;
                if (i10 < 16) {
                    sb2.append(SessionDescription.SUPPORTED_SDP_VERSION);
                }
                sb2.append(Integer.toHexString(i10));
            }
            return sb2.toString().hashCode();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UnsupportedEncodingException", e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("NoSuchAlgorithmException", e2);
        }
    }

    public static boolean isMobileAvailable(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 0) ? false : true;
    }

    public static boolean isNetworkAvailable(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager != null) {
            NetworkInfo[] allNetworkInfo = connectivityManager.getAllNetworkInfo();
            if (allNetworkInfo.length > 0) {
                for (NetworkInfo networkInfo : allNetworkInfo) {
                    if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static List<String> unBundleModuleNames(Collection<Bundle> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<Bundle> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getString("module_name"));
        }
        return arrayList;
    }

    public abstract void cancelInstall(int i10, Callback callback) throws RemoteException;

    public abstract boolean cancelInstallWithoutUserConfirmation(int i10);

    public abstract boolean continueInstallWithUserConfirmation(int i10);

    public abstract void deferredInstall(List<Bundle> list, Callback callback) throws RemoteException;

    public abstract void deferredUninstall(List<Bundle> list, Callback callback) throws RemoteException;

    public abstract void getSessionState(int i10, Callback callback) throws RemoteException;

    public abstract void getSessionStates(Callback callback) throws RemoteException;

    public abstract void startInstall(List<Bundle> list, Callback callback) throws RemoteException;

    public final void startUninstall(Context context) {
        ArrayList arrayList;
        Collection<SplitInfo> allSplitInfo;
        List<SplitInfo> splitInfos;
        List<String> pendingUninstallSplits = new SplitPendingUninstallManager().readPendingUninstallSplits();
        SplitInfoManager splitInfoManagerService = SplitInfoManagerService.getInstance();
        if (pendingUninstallSplits == null || splitInfoManagerService == null || (splitInfos = splitInfoManagerService.getSplitInfos(context, pendingUninstallSplits)) == null) {
            arrayList = null;
        } else {
            ProcessUtil.killAllOtherProcess(context);
            arrayList = new ArrayList(splitInfos.size());
            for (SplitInfo splitInfo : splitInfos) {
                if (FileUtil.deleteFileSafely(SplitPathManager.require().getSplitMarkFile(splitInfo))) {
                    arrayList.add(splitInfo);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            SplitLog.d(TAG, "No splits need to uninstall!", new Object[0]);
        } else {
            SplitInstallService.getHandler(context.getPackageName()).post(new SplitStartUninstallTask(arrayList));
        }
        SplitInfoManager splitInfoManagerService2 = SplitInfoManagerService.getInstance();
        if (splitInfoManagerService2 == null || (allSplitInfo = splitInfoManagerService2.getAllSplitInfo(context)) == null) {
            return;
        }
        SplitInstallService.getHandler(context.getPackageName()).post(new SplitDeleteRedundantVersionTask(allSplitInfo));
    }

    public static int createSessionId(Collection<SplitInfo> collection) {
        int iCreateSessionId = 0;
        for (SplitInfo splitInfo : collection) {
            iCreateSessionId += createSessionId(splitInfo.getSplitName() + "@" + splitInfo.getAppVersion() + "@" + splitInfo.getSplitVersion());
        }
        return iCreateSessionId;
    }
}
