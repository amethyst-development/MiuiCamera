package Ui;

import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends AnimationUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0114a f8833a = new C0114a();

    /* JADX INFO: renamed from: Ui.a$a, reason: collision with other inner class name */
    public class C0114a extends ThreadLocal<b> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final b initialValue() {
            return new b();
        }
    }

    public static class b {
    }

    public static long a() {
        b bVar = f8833a.get();
        long jNanoTime = System.nanoTime();
        bVar.getClass();
        return jNanoTime;
    }
}
