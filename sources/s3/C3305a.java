package s3;

import V3.InterfaceC1069f0;
import android.location.Location;
import android.net.Uri;
import java.util.Optional;

/* JADX INFO: renamed from: s3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3305a implements InterfaceC3306b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f28146a;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f28148f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f28151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f28152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Uri f28153k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f28154l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f28155m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f28156n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f28157o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f28158p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f28159q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Location f28160r;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28147c = 0;
    public float d = -1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28149g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28150h = -1;

    public final boolean a() {
        if (!this.f28151i && !this.f28152j) {
            return false;
        }
        Optional<InterfaceC1069f0> optionalImpl = InterfaceC1069f0.impl();
        return optionalImpl.isPresent() && optionalImpl.get().isShowing();
    }
}
