package oe;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.net.SocketException;
import java.util.Objects;
import pe.h;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f27228a;
    public final qe.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f27229c;
    public volatile boolean d;
    public volatile boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f27230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f27231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f27232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile IOException f27233i;

    public static class a extends d {
        public a(IOException iOException) {
            super(null);
            this.f27230f = true;
            this.f27233i = iOException;
        }
    }

    public d(@NonNull qe.e eVar) {
        this.b = eVar;
    }

    public final void a(IOException iOException) {
        if (this.d) {
            return;
        }
        if (iOException instanceof pe.e) {
            this.f27229c = true;
            this.f27233i = iOException;
            return;
        }
        if (iOException instanceof h) {
            this.e = true;
            this.f27233i = iOException;
            return;
        }
        if (iOException == pe.b.f27479a) {
            this.f27231g = true;
            return;
        }
        if (iOException instanceof pe.d) {
            this.f27232h = true;
            this.f27233i = iOException;
        } else if (iOException != pe.c.f27480a) {
            this.f27230f = true;
            this.f27233i = iOException;
            if (iOException instanceof SocketException) {
                return;
            }
            Objects.toString(iOException);
        }
    }

    @NonNull
    public final qe.e b() {
        qe.e eVar = this.b;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException();
    }

    public final boolean c() {
        return this.f27229c || this.d || this.e || this.f27230f || this.f27231g || this.f27232h;
    }
}
