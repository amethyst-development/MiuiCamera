package com.xiaomi.camera.cloudfilter.resource;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadState {
    public static final int STATE_ACTIVE_NETWORK_METERED_ALLOWED = 24;
    public static final int STATE_CTA_ALLOWED = 25;
    public static final int STATE_DOWNLOADING = 19;
    public static final int STATE_DOWNLOAD_FAILED = 21;
    public static final int STATE_DOWNLOAD_START = 18;
    public static final int STATE_DOWNLOAD_SUCCESS = 0;
    public static final int STATE_ERROR_ACTIVE_NETWORK_METERED = 22;
    public static final int STATE_ERROR_CTA_NOT_ALLOWED = 23;
    public static final int STATE_EXIST = 17;
    public static final int STATE_NEED_DOWNLOAD = 20;

    @Retention(RetentionPolicy.SOURCE)
    public @interface StateDownload {
    }
}
