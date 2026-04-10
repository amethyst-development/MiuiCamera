package oi;

import android.os.HandlerThread;
import android.util.ArrayMap;

/* JADX INFO: renamed from: oi.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3114a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayMap f27260a = new ArrayMap();

    /* JADX INFO: renamed from: oi.a$a, reason: collision with other inner class name */
    public static class C0373a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HandlerThread f27261a;
        public int b = 1;

        public C0373a() {
            HandlerThread handlerThread = new HandlerThread("NumberPicker_sound_play");
            this.f27261a = handlerThread;
            handlerThread.start();
        }
    }
}
