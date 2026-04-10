package com.google.android.exoplayer2.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.offline.Download;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class DownloadNotificationHelper {

    @StringRes
    private static final int NULL_STRING_ID = 0;
    private final NotificationCompat.Builder notificationBuilder;

    public DownloadNotificationHelper(Context context, String str) {
        this.notificationBuilder = new NotificationCompat.Builder(context.getApplicationContext(), str);
    }

    private Notification buildEndStateNotification(Context context, @DrawableRes int i10, @Nullable PendingIntent pendingIntent, @Nullable String str, @StringRes int i11) {
        return buildNotification(context, i10, pendingIntent, str, i11, 0, 0, false, false, true);
    }

    private Notification buildNotification(Context context, @DrawableRes int i10, @Nullable PendingIntent pendingIntent, @Nullable String str, @StringRes int i11, int i12, int i13, boolean z4, boolean z7, boolean z10) {
        this.notificationBuilder.setSmallIcon(i10);
        this.notificationBuilder.setContentTitle(i11 == 0 ? null : context.getResources().getString(i11));
        this.notificationBuilder.setContentIntent(pendingIntent);
        this.notificationBuilder.setStyle(str != null ? new NotificationCompat.BigTextStyle().bigText(str) : null);
        this.notificationBuilder.setProgress(i12, i13, z4);
        this.notificationBuilder.setOngoing(z7);
        this.notificationBuilder.setShowWhen(z10);
        return this.notificationBuilder.build();
    }

    public Notification buildDownloadCompletedNotification(Context context, @DrawableRes int i10, @Nullable PendingIntent pendingIntent, @Nullable String str) {
        return buildEndStateNotification(context, i10, pendingIntent, str, com.google.android.exoplayer2.core.R.string.exo_download_completed);
    }

    public Notification buildDownloadFailedNotification(Context context, @DrawableRes int i10, @Nullable PendingIntent pendingIntent, @Nullable String str) {
        return buildEndStateNotification(context, i10, pendingIntent, str, com.google.android.exoplayer2.core.R.string.exo_download_failed);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public Notification buildProgressNotification(Context context, @DrawableRes int i10, @Nullable PendingIntent pendingIntent, @Nullable String str, List<Download> list) {
        return buildProgressNotification(context, i10, pendingIntent, str, list, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Notification buildProgressNotification(Context context, @DrawableRes int i10, @Nullable PendingIntent pendingIntent, @Nullable String str, List<Download> list, int i11) {
        int i12;
        int i13;
        boolean z4;
        int i14;
        int i15;
        boolean z7;
        float f10 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        int i16 = 0;
        boolean z15 = true;
        for (int i17 = 0; i17 < list.size(); i17++) {
            Download download = list.get(i17);
            int i18 = download.state;
            if (i18 == 0) {
                z12 = true;
            } else if (i18 == 2) {
                float percentDownloaded = download.getPercentDownloaded();
                if (percentDownloaded != -1.0f) {
                    f10 += percentDownloaded;
                    z15 = false;
                }
                z13 |= download.getBytesDownloaded() > 0;
                i16++;
                z11 = true;
            } else if (i18 == 5) {
                z14 = true;
            } else if (i18 != 7) {
            }
        }
        if (z11) {
            i13 = com.google.android.exoplayer2.core.R.string.exo_download_downloading;
        } else {
            if (z12 && i11 != 0) {
                i12 = (i11 & 2) != 0 ? com.google.android.exoplayer2.core.R.string.exo_download_paused_for_wifi : (i11 & 1) != 0 ? com.google.android.exoplayer2.core.R.string.exo_download_paused_for_network : com.google.android.exoplayer2.core.R.string.exo_download_paused;
                z4 = false;
                if (z4) {
                }
                return buildNotification(context, i10, pendingIntent, str, i12, i14, i15, z7, true, false);
            }
            if (!z14) {
                i12 = 0;
                z4 = true;
                if (z4) {
                    if (z11) {
                        int i19 = (int) (f10 / i16);
                        if (z15 && z13) {
                            z10 = true;
                        }
                        i15 = i19;
                        z7 = z10;
                    } else {
                        i15 = 0;
                        z7 = true;
                    }
                    i14 = 100;
                } else {
                    i14 = 0;
                    i15 = 0;
                    z7 = false;
                }
                return buildNotification(context, i10, pendingIntent, str, i12, i14, i15, z7, true, false);
            }
            i13 = com.google.android.exoplayer2.core.R.string.exo_download_removing;
        }
        i12 = i13;
        z4 = true;
        if (z4) {
        }
        return buildNotification(context, i10, pendingIntent, str, i12, i14, i15, z7, true, false);
    }
}
