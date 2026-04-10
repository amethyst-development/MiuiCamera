package G1;

import Eg.C0843k;
import F1.A;
import F1.E;
import af.C1193j;
import android.util.Log;
import b7.InterfaceC1356b;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.camera.heif.Heif;
import com.camera.heif.HeifMetadata;
import com.camera.heif.meta.water.LensMetaData;
import com.camera.heif.meta.water.SubMetaData;
import com.camera.heif.meta.water.TimeMetaData;
import com.hannto.avocado.lib.RequestListener;
import com.hannto.laser.HanntoError;
import com.xiaomi.camera.image_printer.hannto.bean.JobInfoBean;
import f8.C2347b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import l6.C2889b;
import l6.InterfaceC2890c;
import l6.InterfaceC2891d;
import n6.C2998a;
import org.json.JSONException;
import org.json.JSONObject;
import vj.u;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements RequestListener, InterfaceC1356b, InterfaceC2890c, vj.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2987a;
    public Object b;

    public static l i(l lVar, l lVar2) {
        HashMap map;
        HashMap map2;
        if (lVar == null || (map = (HashMap) lVar.b) == null || map.isEmpty()) {
            return lVar2;
        }
        if (lVar2 == null || (map2 = (HashMap) lVar2.b) == null || map2.isEmpty()) {
            return lVar;
        }
        HashMap map3 = new HashMap();
        for (Annotation annotation : ((HashMap) lVar2.b).values()) {
            map3.put(annotation.annotationType(), annotation);
        }
        for (Annotation annotation2 : ((HashMap) lVar.b).values()) {
            map3.put(annotation2.annotationType(), annotation2);
        }
        return new l(map3, 2);
    }

    @Override // vj.d
    public void a(vj.b call, u uVar) {
        kotlin.jvm.internal.l.g(call, "call");
        ((C0843k) this.b).resumeWith(uVar);
    }

    @Override // vj.d
    public void b(vj.b call, Throwable t10) {
        kotlin.jvm.internal.l.g(call, "call");
        kotlin.jvm.internal.l.g(t10, "t");
        ((C0843k) this.b).resumeWith(We.l.a(t10));
    }

    @Override // l6.InterfaceC2890c
    public boolean c(InterfaceC2891d coderData, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        InterfaceC2891d interfaceC2891d;
        kotlin.jvm.internal.l.f(coderData, "coderData");
        byte[] bArrE = coderData.e();
        if (bArrE != null) {
            HeifMetadata heifMetadataG = g(coderData, true);
            if (heifMetadataG == null) {
                throw new IOException("heif meta data is null");
            }
            heifMetadataG.setData(bArrE);
            return true;
        }
        C2889b c2889bC = coderData.c();
        if (c2889bC == null || (interfaceC2891d = c2889bC.f23832a) == null) {
            return false;
        }
        HeifMetadata heifMetadataG2 = g(coderData, true);
        if (heifMetadataG2 == null) {
            throw new IOException("heif meta data is null");
        }
        InterfaceC2890c interfaceC2890c = c2889bC.b;
        if (interfaceC2890c == null) {
            return false;
        }
        heifMetadataG2.setData(interfaceC2890c.e(interfaceC2891d));
        Log.d("MiCameraCoderHeif", "writerBuffer by decoder info ");
        return true;
    }

    @Override // l6.InterfaceC2890c
    public int d() {
        return 0;
    }

    @Override // l6.InterfaceC2890c
    public byte[] e(InterfaceC2891d coderData) {
        kotlin.jvm.internal.l.f(coderData, "coderData");
        HeifMetadata heifMetadataG = g(coderData, false);
        if (heifMetadataG != null) {
            return heifMetadataG.getData();
        }
        return null;
    }

    @Override // l6.InterfaceC2890c
    public C2998a f() {
        return null;
    }

    public HeifMetadata g(InterfaceC2891d interfaceC2891d, boolean z4) {
        HeifMetadata waterSub;
        String strD = interfaceC2891d.d();
        int iHashCode = strD.hashCode();
        Heif heif = (Heif) this.b;
        if (iHashCode != -2070555877) {
            if (iHashCode != -186848201) {
                if (iHashCode != 1390871846 || !strD.equals("lenswatermark")) {
                    return null;
                }
                waterSub = heif.getPrimaryImage().getWaterLens();
                if (waterSub == null) {
                    if (!z4) {
                        this = null;
                    }
                    if (this == null) {
                        return null;
                    }
                    LensMetaData lensMetaData = new LensMetaData();
                    heif.getPrimaryImage().addMetadata(lensMetaData);
                    return lensMetaData;
                }
            } else {
                if (!strD.equals("timewatermark")) {
                    return null;
                }
                waterSub = heif.getPrimaryImage().getWaterTime();
                if (waterSub == null) {
                    if (!z4) {
                        this = null;
                    }
                    if (this == null) {
                        return null;
                    }
                    TimeMetaData timeMetaData = new TimeMetaData();
                    heif.getPrimaryImage().addMetadata(timeMetaData);
                    return timeMetaData;
                }
            }
        } else {
            if (!strD.equals("subimage")) {
                return null;
            }
            waterSub = heif.getPrimaryImage().getWaterSub();
            if (waterSub == null) {
                if (!z4) {
                    this = null;
                }
                if (this == null) {
                    return null;
                }
                SubMetaData subMetaData = new SubMetaData();
                heif.getPrimaryImage().addMetadata(subMetaData);
                return subMetaData;
            }
        }
        return waterSub;
    }

    @Override // b7.InterfaceC1356b
    public Annotation get(Class cls) {
        HashMap map = (HashMap) this.b;
        if (map == null) {
            return null;
        }
        return (Annotation) map.get(cls);
    }

    public void h(String str, K.a aVar) {
        Cc.b.b(0, "XADataBin", "jsonToAvatar start");
        if (((Ag.c) this.b) == null) {
            this.b = new Ag.c();
        }
        ((Ag.c) this.b).getClass();
        try {
            Vd.a aVar2 = new Vd.a();
            Wd.a.a(str, aVar2);
            aVar.b = aVar2;
        } catch (JSONException e) {
            aVar.f4176a = e.getMessage();
            Cc.b.b(4, "PTAJsonHelper", "loadPTAJson error:" + e.getMessage());
        }
        Cc.b.b(1, "XADataBin", "jsonToAvatar finishes");
    }

    public void j() {
        FragmentPolaroidReview fragmentPolaroidReview = (FragmentPolaroidReview) this.b;
        fragmentPolaroidReview.b.setVisibility(0);
        fragmentPolaroidReview.f13186a.setVisibility(0);
        fragmentPolaroidReview.d.setVisibility(0);
        A a10 = fragmentPolaroidReview.f13190h;
        a10.e.e = false;
        a10.e();
        fragmentPolaroidReview.Zc(false);
        E e = fragmentPolaroidReview.f13196n;
        if (e != null) {
            e.f2560D = null;
        }
    }

    @Override // com.hannto.avocado.lib.RequestListener
    public void onResponse(boolean z4, JSONObject jSONObject, HanntoError hanntoError) {
        C1193j c1193j = (C1193j) this.b;
        if (!z4) {
            c1193j.resumeWith(We.l.a(new RuntimeException("request job status error " + hanntoError)));
        } else {
            try {
                c1193j.resumeWith(JobInfoBean.objectFromData(jSONObject.toString()));
            } catch (JSONException e) {
                c1193j.resumeWith(We.l.a(e));
            }
        }
    }

    @Override // b7.InterfaceC1356b
    public int size() {
        HashMap map = (HashMap) this.b;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public String toString() {
        switch (this.f2987a) {
            case 2:
                HashMap map = (HashMap) this.b;
                return map == null ? "[null]" : map.toString();
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ l(Object obj, int i10) {
        this.f2987a = i10;
        this.b = obj;
    }

    public l(Heif heif, C2347b exifInterface) {
        this.f2987a = 6;
        kotlin.jvm.internal.l.f(heif, "heif");
        kotlin.jvm.internal.l.f(exifInterface, "exifInterface");
        this.b = heif;
    }
}
