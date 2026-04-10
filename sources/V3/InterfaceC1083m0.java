package V3;

/* JADX INFO: renamed from: V3.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1083m0 extends S3.a {
    float getRecordSpeed();

    default long getStartRecordingTime() {
        return 0L;
    }

    default long getTotalRecordingTime() {
        return 0L;
    }

    void setMaxDuration(long j10);

    void setRecordSpeed(int i10);
}
