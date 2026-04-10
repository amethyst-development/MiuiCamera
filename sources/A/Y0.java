package A;

import A3.C0671c2;
import android.util.Pair;
import android.widget.RelativeLayout;
import b3.C1346f;
import b3.C1347g;
import b3.C1348h;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.observeable.RxData;
import com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomEditActivity;
import com.android.camera.log.Log;
import com.android.camera.module.VideoModule;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.ui.FragmentMicroFilm;
import com.xiaomi.microfilm.vlog.vv.FragmentVVGallery;
import com.xiaomi.microfilm.vlog.vv.VVItem;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import io.reactivex.functions.Consumer;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import n9.C3012E;
import s0.C3294f;
import z6.C3743d;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f214a;
    public final /* synthetic */ Object b;

    public /* synthetic */ Y0(Object obj, int i10) {
        this.f214a = i10;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x02e0, code lost:
    
        r4 = r4 + java.lang.Character.charCount(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0315  */
    @Override // io.reactivex.functions.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) throws Exception {
        boolean z4;
        switch (this.f214a) {
            case 0:
                Camera camera = (Camera) this.b;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                if (camera.f11991m) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.debug.show_af")) || IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.debug.enable"))) {
                    C0654y3.b("persist.camera.debug.param0", sb2);
                    C0654y3.b("persist.camera.debug.param1", sb2);
                    C0654y3.b("persist.camera.debug.param2", sb2);
                    C0654y3.b("persist.camera.debug.param3", sb2);
                    C0654y3.b("persist.camera.debug.param4", sb2);
                    C0654y3.b("persist.camera.debug.param5", sb2);
                    C0654y3.b("persist.camera.debug.param6", sb2);
                    C0654y3.b("persist.camera.debug.param7", sb2);
                    C0654y3.b("persist.camera.debug.param8", sb2);
                    C0654y3.b("persist.camera.debug.param9", sb2);
                }
                if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.debug.show_awb"))) {
                    C0654y3.b("persist.camera.debug.param10", sb2);
                    C0654y3.b("persist.camera.debug.param11", sb2);
                    C0654y3.b("persist.camera.debug.param12", sb2);
                    C0654y3.b("persist.camera.debug.param13", sb2);
                    C0654y3.b("persist.camera.debug.param14", sb2);
                    C0654y3.b("persist.camera.debug.param15", sb2);
                    C0654y3.b("persist.camera.debug.param16", sb2);
                    C0654y3.b("persist.camera.debug.param17", sb2);
                    C0654y3.b("persist.camera.debug.param18", sb2);
                    C0654y3.b("persist.camera.debug.param19", sb2);
                }
                if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.debug.show_aec"))) {
                    C0654y3.b("persist.camera.debug.param20", sb2);
                    C0654y3.b("persist.camera.debug.param21", sb2);
                    C0654y3.b("persist.camera.debug.param22", sb2);
                    C0654y3.b("persist.camera.debug.param23", sb2);
                    C0654y3.b("persist.camera.debug.param24", sb2);
                    C0654y3.b("persist.camera.debug.param25", sb2);
                    C0654y3.b("persist.camera.debug.param26", sb2);
                    C0654y3.b("persist.camera.debug.param27", sb2);
                    C0654y3.b("persist.camera.debug.param28", sb2);
                    C0654y3.b("persist.camera.debug.param29", sb2);
                }
                C0654y3.b("persist.camera.debug.checkerf", sb2);
                C0654y3.b("persist.camera.debug.fc", sb2);
                if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.debug.hht"))) {
                    C0654y3.b("camera.debug.hht.luma", sb2);
                }
                if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.debug.autoscene"))) {
                    C0654y3.b("camera.debug.hht.iso", sb2);
                }
                camera.x2(sb2.toString());
                return;
            case 1:
                Pair pair = (Pair) obj;
                int i10 = WmCustomEditActivity.f15159r;
                WmCustomEditActivity wmCustomEditActivity = (WmCustomEditActivity) this.b;
                wmCustomEditActivity.getClass();
                String str = (String) pair.first;
                boolean zBooleanValue = ((Boolean) pair.second).booleanValue();
                InputStream inputStream = Global.getContext().getAssets().open("watermarks/ranges.json");
                kotlin.jvm.internal.l.f(inputStream, "inputStream");
                J6.t tVar = new J6.t();
                C1348h c1348h = new C1348h();
                C3743d c3743d = tVar.f4022a;
                C6.c cVarB = c3743d.b(c3743d.a(inputStream), false);
                try {
                    A6.b bVarA = new F6.a(cVarB, inputStream).a(c3743d.d, c3743d.f30574f, c3743d.b, c3743d.f30572a, c3743d.f30573c);
                    a7.o oVar = tVar.b;
                    oVar.getClass();
                    Object objD = tVar.d(oVar.c(null, c1348h.f3312a, a7.o.f10750f), bVarA);
                    kotlin.jvm.internal.l.e(objD, "readValue(...)");
                    ArrayList<C1346f> arrayList = new ArrayList();
                    Iterator it = ((Map) objD).values().iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((List) it.next()).iterator();
                        while (it2.hasNext()) {
                            String strSubstring = ((String) it2.next()).substring(2);
                            kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
                            List listH0 = Cg.p.h0(strSubstring, new String[]{"-U+"}, 0, 6);
                            String str2 = (String) listH0.get(0);
                            C0671c2.d(16);
                            int i11 = Integer.parseInt(str2, 16);
                            String str3 = (String) listH0.get(1);
                            C0671c2.d(16);
                            arrayList.add(new C1346f(i11, Integer.parseInt(str3, 16)));
                        }
                    }
                    if (arrayList.size() > 1) {
                        Xe.q.M(arrayList, new C1347g());
                    }
                    ArrayList<C1346f> arrayList2 = new ArrayList();
                    for (C1346f c1346f : arrayList) {
                        if (arrayList2.isEmpty()) {
                            arrayList2.add(c1346f);
                        } else {
                            C1346f c1346f2 = (C1346f) Xe.u.c0(arrayList2);
                            if (c1346f.f11349a <= c1346f2.b + 1) {
                                arrayList2.set(Xe.m.z(arrayList2), new C1346f(c1346f2.f11349a, Math.max(c1346f2.b, c1346f.b)));
                            } else {
                                arrayList2.add(c1346f);
                            }
                        }
                    }
                    kotlin.jvm.internal.l.f(str, "str");
                    int iCharCount = 0;
                    while (iCharCount < str.length()) {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (!arrayList2.isEmpty()) {
                            for (C1346f c1346f3 : arrayList2) {
                                if (iCodePointAt > c1346f3.b || c1346f3.f11349a > iCodePointAt) {
                                }
                            }
                        }
                        z4 = false;
                        if (zBooleanValue && z4) {
                            wmCustomEditActivity.Oi(wmCustomEditActivity.Mi(str));
                            wmCustomEditActivity.ri();
                            wmCustomEditActivity.f15170p = true;
                            wmCustomEditActivity.finish();
                            return;
                        }
                        if (wmCustomEditActivity.f15162h != null) {
                            C3012E c3012e = C3012E.f26691a;
                            c3012e.a().M(wmCustomEditActivity, c3012e.a().f18248f.c());
                        } else {
                            C3012E c3012e2 = C3012E.f26691a;
                            c3012e2.a().S(wmCustomEditActivity, wmCustomEditActivity.f15162h, c3012e2.a().f18248f.n(wmCustomEditActivity.f15162h));
                        }
                        b4.e(wmCustomEditActivity, wmCustomEditActivity.getString(R.string.fed), false);
                        return;
                    }
                    z4 = true;
                    if (zBooleanValue) {
                    }
                    if (wmCustomEditActivity.f15162h != null) {
                    }
                    b4.e(wmCustomEditActivity, wmCustomEditActivity.getString(R.string.fed), false);
                    return;
                } catch (IOException | RuntimeException e) {
                    if (cVarB.d) {
                        try {
                            inputStream.close();
                        } catch (Exception e2) {
                            e.addSuppressed(e2);
                        }
                        break;
                    }
                    throw e;
                }
            case 2:
                FragmentMicroFilm.Yf((FragmentMicroFilm) this.b, (Throwable) obj);
                return;
            case 3:
                Log.w(Oc.h.this.f6230a, X.j((Throwable) obj, new StringBuilder("saveVideoClipInfo: error ")), new Object[0]);
                return;
            case 4:
                FragmentMimojiBottomList.d dVar = (FragmentMimojiBottomList.d) this.b;
                dVar.getClass();
                HashMap map = (HashMap) ((RxData.c) obj).f12835a;
                FragmentMimojiBottomList fragmentMimojiBottomList = FragmentMimojiBottomList.this;
                if (fragmentMimojiBottomList.isAdded()) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str4 = (String) entry.getKey();
                        Integer num = (Integer) entry.getValue();
                        if (fragmentMimojiBottomList.f19385i != null) {
                            int i12 = 0;
                            while (true) {
                                if (i12 >= fragmentMimojiBottomList.f19385i.getItemCount()) {
                                }
                                AvatarItem itemAt = fragmentMimojiBottomList.f19385i.getItemAt(i12);
                                if (itemAt != null && itemAt.f15870id.equals(str4) && num.intValue() == 5) {
                                    fragmentMimojiBottomList.f19385i.notifyItemChanged(i12);
                                } else {
                                    i12++;
                                }
                                break;
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                ((X0.c) this.b).invoke(obj);
                return;
            case 6:
                ((VideoModule) this.b).lambda$runContinuesVideoRecording$68((Boolean) obj);
                return;
            case 7:
                ((DualVideoModuleBase) this.b).lambda$stopRecorder$44((Boolean) obj);
                return;
            case 8:
                FragmentVVGallery fragmentVVGallery = (FragmentVVGallery) this.b;
                fragmentVVGallery.getClass();
                HashMap map2 = (HashMap) ((RxData.c) obj).f12835a;
                if (fragmentVVGallery.isAdded()) {
                    for (Map.Entry entry2 : map2.entrySet()) {
                        String str5 = (String) entry2.getKey();
                        if (str5.startsWith("vv")) {
                            if (fragmentVVGallery.d != null) {
                                int i13 = 0;
                                while (true) {
                                    if (i13 < fragmentVVGallery.d.getItemCount()) {
                                        if (fragmentVVGallery.d.f18947a.b(i13).f15870id.equals(str5)) {
                                            if (((Integer) entry2.getValue()).intValue() == 4) {
                                                b4.c(fragmentVVGallery.getContext(), R.string.fqc, false);
                                            }
                                            fragmentVVGallery.d.notifyItemChanged(i13, Boolean.FALSE);
                                        } else {
                                            i13++;
                                        }
                                    }
                                }
                            }
                            VVItem vVItem = fragmentVVGallery.f18879n;
                            if (vVItem != null && str5.equals(vVItem.f15870id)) {
                                FragmentVVGallery.ah(fragmentVVGallery.f18879n);
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                FragmentFu2Edit fragmentFu2Edit = (FragmentFu2Edit) this.b;
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) fragmentFu2Edit.f19529c.getLayoutParams();
                layoutParams.height = C3294f.f28100f;
                fragmentFu2Edit.f19529c.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) fragmentFu2Edit.f19551x.getLayoutParams();
                layoutParams2.bottomMargin = fragmentFu2Edit.getResources().getDimensionPixelOffset(R.dimen.cfh) + C3294f.i();
                fragmentFu2Edit.f19551x.setLayoutParams(layoutParams2);
                fragmentFu2Edit.f19551x.setVisibility(0);
                fragmentFu2Edit.f19552y.setVisibility(8);
                fragmentFu2Edit.f19540l.setVisibility(8);
                fragmentFu2Edit.d.setVisibility(8);
                fragmentFu2Edit.f19522V.setVisibility(8);
                fragmentFu2Edit.b.resumeRender();
                return;
        }
    }
}
