package h0;

/* JADX INFO: renamed from: h0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2668c {
    public abstract boolean achieveEndOfCycle();

    public final void judge() {
        if (achieveEndOfCycle()) {
            rollbackData();
        }
    }

    public void onCleared() {
    }

    public abstract void rollbackData();
}
