package A;

import android.os.Bundle;
import android.view.View;
import b0.C1283A;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfa;
import com.google.firebase.encoders.FieldDescriptor;
import com.hannto.avocado.lib.RequestListener;
import com.hannto.laser.HanntoError;
import com.xiaomi.onetrack.api.al;
import io.reactivex.functions.Predicate;
import org.apache.xmlbeans.SchemaComponent;
import org.apache.xmlbeans.XmlBeans;
import org.json.JSONArray;
import org.json.JSONObject;
import r2.C3211a;
import r2.g;
import s5.C3316a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements Predicate, RequestListener, C3316a.b, g.b, Bundleable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f102a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.top.FragmentTopMenu.xi(android.view.View):void, com.android.camera.module.BaseModule.initializeMetaDataCallback(M extends com.android.camera.module.BaseModule):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getHdrItemBuilder():r2.g$a, com.google.android.exoplayer2.MediaItem.RequestMetadata.<clinit>():void, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.<clinit>():void] */
    public /* synthetic */ M(int i10) {
        this.f102a = i10;
    }

    public static double b(double d, double d10, double d11, double d12) {
        return ((d - d10) * d11) + d12;
    }

    public static FieldDescriptor d(int i10, FieldDescriptor.Builder builder) {
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(i10);
        return builder.withProperty(zzfaVar.zzb()).build();
    }

    public static String e(long j10, String str, StringBuilder sb2) {
        sb2.append(j10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String f(String str, String str2, boolean z4, boolean z7) {
        return str + z4 + str2 + z7;
    }

    public static String g(StringBuilder sb2, String str, int i10) {
        sb2.append(str);
        sb2.append(i10);
        return sb2.toString();
    }

    public static StringBuilder h(String str, String str2, String str3, int i10, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(i10);
        sb2.append(str4);
        return sb2;
    }

    public static SchemaComponent i(Class cls, String str, String str2) {
        return XmlBeans.typeSystemForClassLoader(cls.getClassLoader(), str).resolveHandle(str2);
    }

    @Override // s5.C3316a.b
    public void a(View view) {
        M.i.f(view, null);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f102a) {
            case 8:
                return MediaItem.RequestMetadata.lambda$static$0(bundle);
            default:
                return DefaultTrackSelector.Parameters.lambda$static$0(bundle);
        }
    }

    @Override // com.hannto.avocado.lib.RequestListener
    public void onResponse(boolean z4, JSONObject jSONObject, HanntoError hanntoError) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray(al.f19774N)) == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
            return;
        }
        Log.d("HanntoPrinterController", "dumpDeviceInfo: fw_ver: " + jSONObjectOptJSONObject.opt("fw_ver") + " | hw_ver: " + jSONObjectOptJSONObject.opt("hw_ver"), new Object[0]);
    }

    @Override // io.reactivex.functions.Predicate
    public boolean test(Object obj) {
        Log.e("ASDInterceptorChain", X.j((Throwable) obj, new StringBuilder("Disposable call retry() due to throwable = ")), new Object[0]);
        return true;
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f102a) {
            case 7:
                return TopConfigItemUtil.getHdrItemBuilder$lambda$191(i10);
            default:
                com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) Z.a.a().v(C1283A.class);
                C3211a c3211a = new C3211a();
                c3211a.f27802a = 0;
                c3211a.b = 0;
                c3211a.f27803c = -1;
                c3211a.f27804f = null;
                c3211a.f27805g = false;
                c3211a.f27806h = true;
                c3211a.f27807i = cVar;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                return c3211a;
        }
    }
}
