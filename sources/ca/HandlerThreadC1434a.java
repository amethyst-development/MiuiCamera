package ca;

import A.Q;
import A3.C0737w0;
import L3.i;
import L3.l;
import P5.C0996g;
import P5.Z;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: ca.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class HandlerThreadC1434a extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f11746a;

    /* JADX INFO: renamed from: ca.a$a, reason: collision with other inner class name */
    public static final class C0197a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11747a = false;
        public boolean b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f11748c = false;
        public C0996g d;
        public Z e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Handler f11749f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f11750g;

        public C0197a(String str) {
            Looper looper;
            i iVarE = l.g().e("Streaming_1st");
            if (iVarE == null) {
                HandlerThread handlerThread = new HandlerThread(Q.e("Streaming (", str, ")"));
                handlerThread.start();
                looper = handlerThread.getLooper();
            } else {
                looper = iVarE.b;
            }
            this.f11749f = new Handler(looper);
            this.f11750g = str;
        }
    }

    /* JADX INFO: renamed from: ca.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CameraManager f11751a;
        public final ConcurrentHashMap b = new ConcurrentHashMap();

        @NonNull
        public final C0197a a(String str) {
            return (C0197a) this.b.computeIfAbsent(str, new C0737w0(16));
        }

        @NonNull
        public final Set<C0197a> b() {
            return Collections.unmodifiableSet(new HashSet(this.b.values()));
        }
    }

    public HandlerThreadC1434a() {
        super("CameraHandlerThread", -19);
        this.f11746a = new b();
    }
}
