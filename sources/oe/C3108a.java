package oe;

import android.net.Uri;
import androidx.annotation.NonNull;
import ie.C2772a;
import ie.C2773b;
import java.io.File;
import le.EnumC2905b;

/* JADX INFO: renamed from: oe.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3108a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f27217a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27218c;
    public boolean d;
    public final C2772a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ke.c f27219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f27220g;

    public C3108a(@NonNull C2772a c2772a, @NonNull ke.c cVar, long j10) {
        this.e = c2772a;
        this.f27219f = cVar;
        this.f27220g = j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039 A[EDGE_INSN: B:15:0x0039->B:40:0x0088 BREAK  A[LOOP:0: B:34:0x0077->B:38:0x0084]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        File fileJ;
        boolean z4;
        C2772a c2772a = this.e;
        Uri uri = c2772a.d;
        boolean z7 = true;
        this.b = !uri.getScheme().equals("content") ? (fileJ = c2772a.j()) == null || !fileJ.exists() : je.d.a(uri) <= 0;
        ke.c cVar = this.f27219f;
        int size = cVar.f23327g.size();
        if (size > 0 && !cVar.f23329i && cVar.c() != null) {
            if (cVar.c().equals(c2772a.j()) && cVar.c().length() <= cVar.d()) {
                long j10 = this.f27220g;
                if (j10 > 0 && cVar.d() != j10) {
                    z4 = false;
                    break;
                }
                for (int i10 = 0; i10 < size; i10++) {
                    if (cVar.b(i10).b <= 0) {
                        z4 = false;
                        break;
                    }
                }
                z4 = true;
            }
        }
        this.f27218c = z4;
        C2773b.a().e.getClass();
        this.d = true;
        if (this.f27218c && this.b) {
            z7 = false;
        }
        this.f27217a = z7;
    }

    @NonNull
    public final EnumC2905b b() {
        if (!this.f27218c) {
            return EnumC2905b.f23879a;
        }
        if (!this.b) {
            return EnumC2905b.b;
        }
        if (!this.d) {
            return EnumC2905b.f23880c;
        }
        throw new IllegalStateException("No cause find with dirty: " + this.f27217a);
    }

    public final String toString() {
        return "fileExist[" + this.b + "] infoRight[" + this.f27218c + "] outputStreamSupport[" + this.d + "] " + super.toString();
    }
}
