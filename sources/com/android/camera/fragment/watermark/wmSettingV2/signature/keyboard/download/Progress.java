package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download;

import androidx.annotation.Keep;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/download/Progress;", "", "downloadSize", "", "totalSize", "isChunked", "", "<init>", "(JJZ)V", "getDownloadSize", "()J", "setDownloadSize", "(J)V", "getTotalSize", "setTotalSize", "()Z", "setChunked", "(Z)V", "totalSizeStr", "", "downloadSizeStr", "percent", "", "percentStr", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Progress {
    private long downloadSize;
    private boolean isChunked;
    private long totalSize;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Progress() {
        this(0L, 0L, false, 7, null);
    }

    public final String downloadSizeStr() {
        return Ag.a.p(this.downloadSize);
    }

    public final long getDownloadSize() {
        return this.downloadSize;
    }

    public final long getTotalSize() {
        return this.totalSize;
    }

    /* JADX INFO: renamed from: isChunked, reason: from getter */
    public final boolean getIsChunked() {
        return this.isChunked;
    }

    public final double percent() {
        if (this.isChunked) {
            throw new IllegalStateException("Chunked can not get percent!");
        }
        long j10 = this.downloadSize;
        long j11 = this.totalSize;
        if (j11 <= 0) {
            return 0.0d;
        }
        return new BigDecimal(String.valueOf(j10 * 100.0d)).divide(new BigDecimal(String.valueOf(j11 * 1.0d)), 2, 4).doubleValue();
    }

    public final String percentStr() {
        return percent() + "%";
    }

    public final void setChunked(boolean z4) {
        this.isChunked = z4;
    }

    public final void setDownloadSize(long j10) {
        this.downloadSize = j10;
    }

    public final void setTotalSize(long j10) {
        this.totalSize = j10;
    }

    public final String totalSizeStr() {
        return Ag.a.p(this.totalSize);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Progress(long j10, long j11, boolean z4) {
        this.downloadSize = j10;
        this.totalSize = j11;
        this.isChunked = z4;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0011: CONSTRUCTOR 
      (wrap:long:?: TERNARY null = ((wrap:int:0x0000: ARITH (r8v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (0 long) : (r3v0 long))
      (wrap:long:?: TERNARY null = ((wrap:int:0x0007: ARITH (r8v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (0 long) : (r5v0 long))
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x000c: ARITH (r8v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? false : (r7v0 boolean))
     A[MD:(long, long, boolean):void (m)] (LINE:6) call: com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.Progress.<init>(long, long, boolean):void type: THIS */
    public /* synthetic */ Progress(long j10, long j11, boolean z4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? 0L : j11, (i10 & 4) != 0 ? false : z4);
    }
}
