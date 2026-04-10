package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.play.core.remote.RemoteManager;
import com.google.android.play.core.splitcompat.util.PlayCore;
import com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceProxy;
import com.google.android.play.core.tasks.Task;
import com.google.android.play.core.tasks.TaskWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.poi.hpsf.Constants;

/* JADX INFO: loaded from: classes3.dex */
final class SplitInstallService {
    static final PlayCore playCore = new PlayCore("SplitInstallService");
    private final Context mContext;
    final String mPackageName;
    final RemoteManager<ISplitInstallServiceProxy> mSplitRemoteManager;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SplitInstallService(Context context) {
        this(context, context.getPackageName());
    }

    public static List<Bundle> wrapModuleNames(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (String str : collection) {
            Bundle bundle = new Bundle();
            bundle.putString("module_name", str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static Bundle wrapVersionCode() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore_version_code", Constants.CP_MAC_ROMANIA);
        return bundle;
    }

    public Task<Void> cancelInstall(int i10) {
        playCore.info("cancelInstall(%d)", Integer.valueOf(i10));
        TaskWrapper taskWrapper = new TaskWrapper();
        this.mSplitRemoteManager.bindService(new CancelInstallTask(this, taskWrapper, i10, taskWrapper));
        return taskWrapper.getTask();
    }

    public Task<Void> deferredInstall(List<String> list) {
        playCore.info("deferredInstall(%s)", list);
        TaskWrapper taskWrapper = new TaskWrapper();
        this.mSplitRemoteManager.bindService(new DeferredInstallTask(this, taskWrapper, list, taskWrapper));
        return taskWrapper.getTask();
    }

    public Task<Void> deferredUninstall(List<String> list) {
        playCore.info("deferredUninstall(%s)", list);
        TaskWrapper taskWrapper = new TaskWrapper();
        this.mSplitRemoteManager.bindService(new DeferredUninstallTask(this, taskWrapper, list, taskWrapper));
        return taskWrapper.getTask();
    }

    public Task<SplitInstallSessionState> getSessionState(int i10) {
        playCore.info("getSessionState(%d)", Integer.valueOf(i10));
        TaskWrapper taskWrapper = new TaskWrapper();
        this.mSplitRemoteManager.bindService(new GetSessionStateTask(this, taskWrapper, i10, taskWrapper));
        return taskWrapper.getTask();
    }

    public Task<List<SplitInstallSessionState>> getSessionStates() {
        playCore.info("getSessionStates", new Object[0]);
        TaskWrapper taskWrapper = new TaskWrapper();
        this.mSplitRemoteManager.bindService(new GetSessionStatesTask(this, taskWrapper, taskWrapper));
        return taskWrapper.getTask();
    }

    public void onBinderDied() {
        playCore.info("onBinderDied", new Object[0]);
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", -1);
        bundle.putInt("status", 6);
        bundle.putInt("error_code", -9);
        Intent intent = new Intent();
        intent.setPackage(this.mPackageName);
        intent.setAction("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService");
        intent.putExtra("session_state", bundle);
        intent.addFlags(1073741824);
        intent.addFlags(2097152);
        this.mContext.sendBroadcast(intent);
    }

    public Task<Integer> startInstall(List<String> list) {
        playCore.info("startInstall(%s)", list);
        TaskWrapper taskWrapper = new TaskWrapper();
        this.mSplitRemoteManager.bindService(new StartInstallTask(this, taskWrapper, list, taskWrapper));
        return taskWrapper.getTask();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private SplitInstallService(Context context, String str) {
        OnBinderDiedListenerImpl onBinderDiedListenerImpl = new OnBinderDiedListenerImpl(this);
        this.mContext = context;
        this.mPackageName = str;
        this.mSplitRemoteManager = new RemoteManager<>(context.getApplicationContext(), playCore, "SplitInstallService", new Intent("com.iqiyi.android.play.core.splitinstall.BIND_SPLIT_INSTALL_SERVICE").setPackage(str), SplitRemoteImpl.sInstance, onBinderDiedListenerImpl);
    }
}
