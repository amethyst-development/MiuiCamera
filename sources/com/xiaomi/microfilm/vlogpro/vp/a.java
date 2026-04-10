package com.xiaomi.microfilm.vlogpro.vp;

import A.W;
import A.X;
import Bg.l;
import Xb.t;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import hf.C2712j;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19176a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f19177c;
    public String d;
    public long e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TreeMap<Integer, b> f19180h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19178f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TreeMap<Integer, b> f19179g = new TreeMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19181i = -1;

    /* JADX INFO: renamed from: com.xiaomi.microfilm.vlogpro.vp.a$a, reason: collision with other inner class name */
    public class RunnableC0275a implements Runnable {
        public RunnableC0275a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            File file = new File(a.this.f19177c);
            if (file.exists()) {
                C2712j.I(file);
            }
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f19183a;
        public String b;
    }

    public static void a(TreeMap treeMap, TreeMap treeMap2) {
        for (Integer num : treeMap.keySet()) {
            b bVar = (b) treeMap.get(num);
            String str = bVar.f19183a;
            String str2 = bVar.b;
            b bVar2 = (b) treeMap2.get(num);
            if (bVar2 == null || (str != null && !str.equals(bVar2.f19183a))) {
                ArrayList arrayList = new ArrayList();
                if (str != null && !str.trim().isEmpty()) {
                    arrayList.add(str);
                }
                if (str2 != null && !str2.trim().isEmpty()) {
                    arrayList.add(str2);
                }
                if (!arrayList.isEmpty()) {
                    t.b((String[]) arrayList.toArray(new String[0]));
                }
            }
        }
    }

    public final void b(int i10) {
        b bVar;
        b bVarC = c(i10);
        if (bVarC == null) {
            return;
        }
        int i11 = i10 + 1;
        d().remove(Integer.valueOf(i11));
        String str = bVarC.f19183a;
        if (this.f19180h == null || str == null || (bVar = this.f19179g.get(Integer.valueOf(i11))) == null || !str.equals(bVar.f19183a)) {
            t.b(str, bVarC.b);
        } else {
            Log.d("VPWorkspaceItem", "can't delete draft video", new Object[0]);
        }
    }

    public final b c(int i10) {
        return d().get(Integer.valueOf(i10 + 1));
    }

    public final TreeMap<Integer, b> d() {
        TreeMap<Integer, b> treeMap = this.f19180h;
        return treeMap == null ? this.f19179g : treeMap;
    }

    public final int e() {
        return d().size();
    }

    public final String f() {
        try {
            return t.l(new File(g()));
        } catch (IOException e) {
            Log.e("VPWorkspaceItem", X.h(e, new StringBuilder("getVideoName: ")), new Object[0]);
            return "";
        }
    }

    public final String g() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f19177c);
        return W.h(sb2, File.separator, "video_name");
    }

    public final int h() {
        String strL;
        int i10 = this.f19181i;
        if (i10 != -1) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f19177c);
        try {
            strL = t.l(new File(W.h(sb2, File.separator, "video_orientation")));
        } catch (IOException e) {
            Log.e("VPWorkspaceItem", X.h(e, new StringBuilder("getVideoOrientation: ")), new Object[0]);
            strL = null;
        }
        int i11 = TextUtils.isEmpty(strL) ? -1 : Integer.parseInt(strL);
        this.f19181i = i11;
        return i11;
    }

    public final void i() {
        Log.d("VPWorkspaceItem", "removeSelf", new Object[0]);
        if (new File(this.f19177c).exists()) {
            l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0275a());
        }
    }
}
