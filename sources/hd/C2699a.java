package hd;

import A.C0555e3;
import A.I0;
import A.W;
import A.X;
import Jg.i;
import S3.g;
import Tc.l;
import Tc.t;
import Tc.v;
import Xb.C1113c;
import android.text.TextUtils;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.mimoji.common.bean.AvatarBean;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import f0.C2309k;
import hf.C2712j;
import id.C2770a;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: hd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2699a implements Yc.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer[] f22422a = {Integer.valueOf(R.drawable.ic_mimoji_bg_station), Integer.valueOf(R.drawable.ic_mimoji_bg_placewall), Integer.valueOf(R.drawable.ic_mimoji_bg_classroom), Integer.valueOf(R.drawable.ic_mimoji_bg_indoor), Integer.valueOf(R.drawable.ic_mimoji_bg_forest), Integer.valueOf(R.drawable.ic_mimoji_bg_garden)};
    public final Integer[] b = {Integer.valueOf(R.drawable.ic_mimoji_bg_center), Integer.valueOf(R.drawable.ic_mimoji_bg_diagonal), Integer.valueOf(R.drawable.ic_mimoji_bg_wave), Integer.valueOf(R.drawable.ic_mimoji_bg_rotate), Integer.valueOf(R.drawable.ic_mimoji_bg_circle), Integer.valueOf(R.drawable.ic_mimoji_bg_white), Integer.valueOf(R.drawable.ic_mimoji_bg_pink), Integer.valueOf(R.drawable.ic_mimoji_bg_blue)};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer[] f22423c = {Integer.valueOf(R.drawable.ic_mimoji_bg_1), Integer.valueOf(R.drawable.ic_mimoji_bg_4), Integer.valueOf(R.drawable.ic_mimoji_bg_6), Integer.valueOf(R.drawable.ic_mimoji_bg_7), Integer.valueOf(R.drawable.ic_mimoji_bg_9), Integer.valueOf(R.drawable.ic_mimoji_bg_10), Integer.valueOf(R.drawable.ic_mimoji_bg_11)};
    public final int[] d = {R.drawable.ic_mimoji_filter_a1, R.drawable.ic_mimoji_filter_a2, R.drawable.ic_mimoji_filter_a3, R.drawable.ic_mimoji_filter_a4, R.drawable.ic_mimoji_filter_a5, R.drawable.ic_mimoji_filter_a6, R.drawable.ic_mimoji_filter_a7, R.drawable.ic_mimoji_filter_a8, R.drawable.ic_mimoji_filter_a9};
    public final Integer[] e = {Integer.valueOf(R.string.ftu), Integer.valueOf(R.string.ftv), Integer.valueOf(R.string.ftl), Integer.valueOf(R.string.ftp), Integer.valueOf(R.string.ftn), Integer.valueOf(R.string.fto)};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer[] f22424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer[] f22425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f22426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f22427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f22428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v f22429k;

    public C2699a(l lVar) {
        Integer numValueOf = Integer.valueOf(R.string.ftk);
        Integer numValueOf2 = Integer.valueOf(R.string.ftm);
        Integer numValueOf3 = Integer.valueOf(R.string.ftx);
        Integer numValueOf4 = Integer.valueOf(R.string.fts);
        Integer numValueOf5 = Integer.valueOf(R.string.ftt);
        Integer numValueOf6 = Integer.valueOf(R.string.ftw);
        Integer numValueOf7 = Integer.valueOf(R.string.ftr);
        this.f22424f = new Integer[]{numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, Integer.valueOf(R.string.ftq)};
        this.f22425g = new Integer[]{numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7};
        this.f22426h = new int[]{R.drawable.ic_mimoji_timbre_gentlemen, R.drawable.ic_mimoji_timbre_lady, R.drawable.ic_mimoji_timbre_girl, R.drawable.ic_mimoji_timbre_baby, R.drawable.ic_mimoji_timbre_robot};
        this.f22427i = new int[]{R.string.gpc, R.string.gpe, R.string.gpd, R.string.gpb, R.string.gpg};
        this.f22428j = lVar;
        this.f22429k = (v) Z.a.d().a(v.class);
    }

    @Override // Yc.e
    public final String Ke(AvatarItem avatarItem) {
        String componentValue = ((C2309k) Z.a.i().v(C2309k.class)).getComponentValue(184);
        if (TtmlNode.TAG_HEAD.equals(componentValue)) {
            return TextUtils.isEmpty(avatarItem.f19355g) ? avatarItem.f19356h : avatarItem.f19355g;
        }
        if (TtmlNode.TAG_BODY.equals(componentValue)) {
            return TextUtils.isEmpty(avatarItem.f19359k) ? avatarItem.f19352a : avatarItem.f19359k;
        }
        return null;
    }

    public final int m(final int i10, List<AvatarItem> list) {
        String str;
        String strG;
        final String strH;
        if (i10 != 100) {
            for (AvatarItem avatarItem : od.a.b.b()) {
                avatarItem.setState(7);
                list.add(avatarItem);
            }
            return list.size();
        }
        String str2 = i.f4109a;
        final l lVar = this.f22428j;
        lVar.f8560n = str2;
        if (lVar.f8551c != null && !Eh.a.d()) {
            Log.d("MIMOJI_AvatarRepository", "pullNewList: network is unavailable", new Object[0]);
            lVar.e(i10);
            return -1;
        }
        if (100 == i10) {
            str = C2770a.a() + "human.json";
            strH = W.h(new StringBuilder(), t.f8588a, "human.json");
            strG = androidx.concurrent.futures.a.g(str2, "human.json");
        } else {
            str = "";
            strG = "";
            strH = strG;
        }
        final File file = new File(strG);
        if (!C2770a.f22739a && file.exists() && System.currentTimeMillis() - Z.a.g().j("pref_mimoji_download_time", 0L) < 28800000) {
            Log.d("MIMOJI_AvatarRepository", "pullNewList:file exists ", new Object[0]);
            lVar.e(i10);
            return -1;
        }
        lVar.f8559m.post(new I0(2));
        l.f8549o.add(new c4.t(str, strH).h(strH).subscribe(new Consumer() { // from class: Tc.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws IOException {
                boolean z4;
                l lVar2 = lVar;
                lVar2.getClass();
                String str3 = strH;
                int i11 = i10;
                if (100 == i11) {
                    File file2 = file;
                    String strL = file2.exists() ? Xb.t.l(file2) : null;
                    int i12 = 1;
                    if (C0555e3.a(strL)) {
                        z4 = false;
                    } else {
                        C2712j.I(file2);
                        strL = C1113c.k(lVar2.f8551c, "human.json");
                        z4 = true;
                    }
                    if (Z.a.g().j("pref_mimoji_download_time", 0L) == 0) {
                        z4 = true;
                    }
                    String strL2 = Xb.t.l(new File(str3));
                    AvatarBean avatarBean = (AvatarBean) C0555e3.b(AvatarBean.class, strL);
                    AvatarBean avatarBean2 = (AvatarBean) C0555e3.b(AvatarBean.class, strL2);
                    if (!avatarBean.listVersion.equals(avatarBean2.listVersion)) {
                        if (TextUtils.isEmpty(avatarBean.materialVersion)) {
                            z4 = true;
                        }
                        int size = avatarBean2.avatarItem.size();
                        int i13 = 2;
                        int i14 = 0;
                        while (i14 < size) {
                            AvatarBean.FUDataBean fUDataBean = avatarBean2.avatarItem.get(i14);
                            int i15 = fUDataBean.getItemVersion().compareTo(avatarBean.listVersion) > 0 ? i12 : 0;
                            int size2 = avatarBean.avatarItem.size() - i12;
                            AvatarBean.FUDataBean fUDataBean2 = null;
                            boolean z7 = false;
                            while (size2 >= i13) {
                                AvatarBean.FUDataBean fUDataBean3 = avatarBean.avatarItem.get(size2);
                                boolean zIsEmpty = TextUtils.isEmpty(fUDataBean3.getIconUrl());
                                int i16 = size;
                                boolean z10 = i15 == 0 && fUDataBean3.f15870id.equals(fUDataBean.f15870id);
                                if (!zIsEmpty && !fUDataBean3.isDownloadState() && !avatarBean.avatarItem.contains(fUDataBean3)) {
                                    fUDataBean2 = fUDataBean3;
                                }
                                size2--;
                                z7 = z10;
                                size = i16;
                            }
                            int i17 = size;
                            if (fUDataBean2 != null) {
                                avatarBean.avatarItem.remove(fUDataBean2);
                            }
                            if (!z7) {
                                if (i15 != 0) {
                                    avatarBean.avatarItem.add(i13, fUDataBean);
                                    i13++;
                                } else if (z4) {
                                    List<AvatarBean.FUDataBean> list2 = avatarBean.avatarItem;
                                    list2.add(list2.size(), avatarBean2.avatarItem.get(i14));
                                }
                            }
                            i14++;
                            size = i17;
                            i12 = 1;
                        }
                        avatarBean.listVersion = avatarBean2.listVersion;
                        avatarBean.materialVersion = avatarBean2.materialVersion;
                        avatarBean.materialSize = avatarBean2.materialSize;
                        avatarBean.configVersion = avatarBean2.configVersion;
                        C0555e3.d(avatarBean, file2);
                        Xb.t.b(str3);
                    }
                }
                Xb.t.b(str3);
                lVar2.f(i11);
                if (100 == i11) {
                    com.android.camera.data.data.s.g(System.currentTimeMillis());
                }
            }
        }, new Consumer() { // from class: Tc.d
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                lVar.f(i10);
                Log.e("MIMOJI_AvatarRepository", X.j((Throwable) obj, new StringBuilder("PullNewError: ")), new Object[0]);
            }
        }));
        return -1;
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(Yc.e.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(Yc.e.class, this);
    }
}
