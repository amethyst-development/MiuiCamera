package com.xiaomi.microfilm.vlog.vv;

import com.xiaomi.camera.rx.CameraSchedulers;
import hf.C2712j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class v implements Comparable<v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19023a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f19024c;
    public ArrayList d;
    public ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f19025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f19026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f19027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f19028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient boolean f19029j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            File file = new File(v.this.f19025f);
            if (file.exists()) {
                C2712j.I(file);
            }
        }
    }

    public final String a(int i10) {
        ArrayList arrayList = this.d;
        return (arrayList == null || arrayList.size() <= i10 || i10 < 0) ? "" : (String) this.d.get(i10);
    }

    public final void b() {
        if (new File(this.f19025f).exists()) {
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new a());
        }
    }

    public final void c() {
        for (String str : this.d) {
            ArrayList arrayList = this.e;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        break;
                    }
                }
            }
            C2712j.I(new File(str));
        }
        for (File file : new File(this.f19025f).listFiles()) {
            String name = file.getName();
            if (name.startsWith("d_")) {
                file.renameTo(new File(this.f19025f, name.substring(2)));
            }
        }
        File file2 = new File(this.f19027h);
        if (file2.exists()) {
            file2.delete();
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(v vVar) {
        return 0;
    }
}
