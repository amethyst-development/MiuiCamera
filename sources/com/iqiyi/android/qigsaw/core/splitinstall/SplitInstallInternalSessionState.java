package com.iqiyi.android.qigsaw.core.splitinstall;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import com.iqiyi.android.qigsaw.core.splitdownload.DownloadRequest;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class SplitInstallInternalSessionState {
    private long bytesDownloaded;
    final List<DownloadRequest> downloadRequests;
    private int errorCode;
    private final List<String> moduleNames;
    final List<SplitInfo> needInstalledSplits;
    private int sessionId;
    private List<Intent> splitFileIntents;
    private int status;
    private long totalBytesToDownload;
    private PendingIntent userConfirmationIntent;

    public SplitInstallInternalSessionState(int i10, List<String> list, List<SplitInfo> list2, List<DownloadRequest> list3) {
        this.sessionId = i10;
        this.moduleNames = list;
        this.needInstalledSplits = list2;
        this.downloadRequests = list3;
    }

    public static Bundle transform2Bundle(SplitInstallInternalSessionState splitInstallInternalSessionState) {
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", splitInstallInternalSessionState.sessionId());
        bundle.putInt("status", splitInstallInternalSessionState.status());
        bundle.putInt("error_code", splitInstallInternalSessionState.errorCode);
        bundle.putLong("total_bytes_to_download", splitInstallInternalSessionState.totalBytesToDownload);
        bundle.putLong("bytes_downloaded", splitInstallInternalSessionState.bytesDownloaded);
        bundle.putStringArrayList("module_names", (ArrayList) splitInstallInternalSessionState.moduleNames());
        bundle.putParcelable("user_confirmation_intent", splitInstallInternalSessionState.userConfirmationIntent);
        bundle.putParcelableArrayList("split_file_intents", (ArrayList) splitInstallInternalSessionState.splitFileIntents);
        return bundle;
    }

    public List<String> moduleNames() {
        return this.moduleNames;
    }

    public int sessionId() {
        return this.sessionId;
    }

    public void setBytesDownloaded(long j10) {
        if (this.bytesDownloaded != j10) {
            this.bytesDownloaded = j10;
        }
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setSessionId(int i10) {
        this.sessionId = i10;
    }

    public void setSplitFileIntents(List<Intent> list) {
        this.splitFileIntents = list;
    }

    public void setStatus(int i10) {
        if (this.status != i10) {
            this.status = i10;
        }
    }

    public void setTotalBytesToDownload(long j10) {
        this.totalBytesToDownload = j10;
    }

    public void setUserConfirmationIntent(PendingIntent pendingIntent) {
        this.userConfirmationIntent = pendingIntent;
    }

    public int status() {
        return this.status;
    }
}
