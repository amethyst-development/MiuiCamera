package d0;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import com.android.camera.data.data.l;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import i0.C2743c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public final class j extends T9.b<j, Integer> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f20606i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f20607j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f20608k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f20609l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f20610m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f20611n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f20612o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f20613p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f20614q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f20615r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @SuppressLint({"UseSparseArrays"})
    public final SparseArray<Integer> f20616s;

    public j(C2743c c2743c) {
        super(c2743c);
        this.f20605h = true;
        this.f20606i = SessionDescription.SUPPORTED_SDP_VERSION;
        this.f20607j = false;
        new Stack();
        this.f20615r = true;
        this.f20616s = new SparseArray<>();
    }

    public final int A() {
        Integer num = this.f20616s.get(190, -1);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final void B(boolean z4) {
        f();
        m("material_download_state", z4);
        b();
    }

    @Override // W9.a.b
    public final String a() {
        return "camera_settings_live";
    }

    @Override // W9.a.b
    public final boolean isTransient() {
        return false;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // T9.b
    public final j u() {
        return this;
    }

    @JacocoForceIgnore
    public final void z() {
        this.f20606i = SessionDescription.SUPPORTED_SDP_VERSION;
        this.f20607j = false;
        this.f20615r = true;
        com.android.camera.data.data.a aVar = new com.android.camera.data.data.a();
        HashMap<String, Object> map = this.f8516f.f8519c;
        Iterator it = new ArrayList(map.keySet()).iterator();
        while (it.hasNext()) {
            Object obj = map.get((String) it.next());
            if (obj instanceof l) {
                ((l) obj).clear(aVar);
            }
        }
        this.f20616s.clear();
    }
}
