package A;

import com.android.camera.data.observeable.VMFeature;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.faceunity.core.listener.OnExecuteListener;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfa;
import com.google.firebase.encoders.FieldDescriptor;
import io.reactivex.functions.BiFunction;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import p5.InterfaceC3138d;
import r2.C3211a;
import r2.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements BiFunction, InterfaceC3138d, g.b, OnExecuteListener {
    public static String b(String str, boolean z4) {
        return str + z4;
    }

    public static String c(StringBuilder sb2, int i10, int i11, String str) {
        sb2.append(i10);
        sb2.append(str);
        sb2.append(i11);
        return sb2.toString();
    }

    public static String d(StringBuilder sb2, float[] fArr) {
        sb2.append(Arrays.toString(fArr));
        return sb2.toString();
    }

    public static HashMap e(Locale locale, String str, Object[] objArr, HashMap map, HashMap map2) {
        map.put(String.format(locale, str, objArr), map2);
        return new HashMap();
    }

    public static void f(int i10, int i11, int i12, int i13, int i14) {
        String.valueOf(Character.toChars(i10));
        String.valueOf(Character.toChars(i11));
        String.valueOf(Character.toChars(i12));
        String.valueOf(Character.toChars(i13));
        String.valueOf(Character.toChars(i14));
    }

    public static void g(int i10, FieldDescriptor.Builder builder) {
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(i10);
        builder.withProperty(zzfaVar.zzb()).build();
    }

    @Override // p5.InterfaceC3138d
    public String a(int i10) {
        return (i10 * 10) + "";
    }

    @Override // io.reactivex.functions.BiFunction
    public Object apply(Object obj, Object obj2) {
        String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(Integer.valueOf(((com.android.camera.data.data.d) obj).f12804p).intValue());
        Log.d("FML", N2.g("zip: ", featureNameByLocalMode), new Object[0]);
        return featureNameByLocalMode;
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public void onCompleted() {
        Cc.b.b(0, "SceneAvatarData", "bindAvatar onCompleted");
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        return TopConfigItemUtil.getAiSceneItemBuilder$lambda$66(i10);
    }
}
