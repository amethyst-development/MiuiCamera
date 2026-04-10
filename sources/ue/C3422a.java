package ue;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C2772a;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;
import ke.c;
import le.EnumC2904a;
import te.AbstractC3383a;
import ue.b;

/* JADX INFO: renamed from: ue.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3422a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ue.b<b> f28832a = new ue.b<>(this);
    public AbstractC3383a b;

    /* JADX INFO: renamed from: ue.a$a, reason: collision with other inner class name */
    public interface InterfaceC0410a {
        void a(@NonNull C2772a c2772a);

        void b(@NonNull C2772a c2772a);

        void c(@NonNull C2772a c2772a);

        void d(@NonNull C2772a c2772a, @NonNull EnumC2904a enumC2904a, @Nullable IOException iOException);

        void e(@NonNull C2772a c2772a, @IntRange(from = 0) long j10);
    }

    /* JADX INFO: renamed from: ue.a$b */
    public static class b implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28833a;
        public Boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Boolean f28834c;
        public volatile Boolean d;
        public final AtomicLong e = new AtomicLong();

        public b(int i10) {
            this.f28833a = i10;
        }

        public final void a(@NonNull c cVar) {
            cVar.f23327g.size();
            cVar.d();
            this.e.set(cVar.e());
            if (this.b == null) {
                this.b = Boolean.FALSE;
            }
            if (this.f28834c == null) {
                this.f28834c = Boolean.valueOf(this.e.get() > 0);
            }
            if (this.d == null) {
                this.d = Boolean.TRUE;
            }
        }
    }
}
