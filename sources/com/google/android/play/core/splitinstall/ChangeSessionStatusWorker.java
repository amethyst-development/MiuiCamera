package com.google.android.play.core.splitinstall;

/* JADX INFO: loaded from: classes3.dex */
final class ChangeSessionStatusWorker implements Runnable {
    private final SplitSessionStatusChanger changer;
    private final int errorCode;
    private final int status;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ChangeSessionStatusWorker(SplitSessionStatusChanger splitSessionStatusChanger, int i10) {
        this(splitSessionStatusChanger, i10, 0);
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10 = this.errorCode;
        if (i10 != 0) {
            SplitSessionStatusChanger splitSessionStatusChanger = this.changer;
            splitSessionStatusChanger.mRegistry.notifyListeners(splitSessionStatusChanger.sessionState.a(this.status, i10));
        } else {
            SplitSessionStatusChanger splitSessionStatusChanger2 = this.changer;
            splitSessionStatusChanger2.mRegistry.notifyListeners(splitSessionStatusChanger2.sessionState.a(this.status));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ChangeSessionStatusWorker(SplitSessionStatusChanger splitSessionStatusChanger, int i10, int i11) {
        this.changer = splitSessionStatusChanger;
        this.status = i10;
        this.errorCode = i11;
    }
}
