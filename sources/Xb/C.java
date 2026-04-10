package Xb;

import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import io.reactivex.Scheduler;
import java.util.LinkedList;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList<b> f10105a = new LinkedList<>();
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Scheduler f10106c;

    public interface a {
        void a();

        void b();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10107a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ b[] f10108c;

        static {
            b bVar = new b("INIT", 0);
            f10107a = bVar;
            b bVar2 = new b("RELEASE", 1);
            b = bVar2;
            f10108c = new b[]{bVar, bVar2};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f10108c.clone();
        }
    }

    public C(@NonNull a aVar, @NonNull Scheduler scheduler) {
        Objects.requireNonNull(aVar);
        Objects.requireNonNull(scheduler);
        this.b = aVar;
        this.f10106c = scheduler;
    }

    public final synchronized void a(b bVar) {
        try {
            if (this.f10105a.peekLast() != bVar) {
                b bVarPeekFirst = this.f10105a.peekFirst();
                if (bVarPeekFirst == bVar) {
                    this.f10105a.clear();
                }
                this.f10105a.offer(bVar);
                if (bVarPeekFirst == null) {
                    b();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b() {
        b bVarPeekFirst = this.f10105a.peekFirst();
        if (bVarPeekFirst == null) {
            return;
        }
        Log.d("SDKInitHelper", "processEvent: launching task " + bVarPeekFirst, new Object[0]);
        Bg.l.u(this.f10106c, new Fc.h(2, this, bVarPeekFirst));
    }
}
