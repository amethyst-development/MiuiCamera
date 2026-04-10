package A;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfa;
import com.google.firebase.encoders.FieldDescriptor;
import com.hannto.avocado.lib.RequestListener;
import com.hannto.laser.HanntoError;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.HashMap;
import org.json.JSONObject;
import p2.c;
import r2.C3211a;
import r2.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements c.b, RequestListener, SingleOnSubscribe, g.b, Bundleable.Creator, DrmSessionManager.DrmSessionReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f110a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.CameraAppImpl.onCreate():void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoLogItemBuilder():r2.g$a, com.google.android.exoplayer2.MediaMetadata.<clinit>():void, com.google.android.exoplayer2.drm.DrmSessionManager.DrmSessionReference.<clinit>():void, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride.<clinit>():void, com.google.android.exoplayer2.video.ColorInfo.<clinit>():void] */
    public /* synthetic */ N(int i10) {
        this.f110a = i10;
    }

    public static double c(double d, double d10, double d11, double d12) {
        return (d * d10 * d11) + d12;
    }

    public static FieldDescriptor.Builder d(int i10, FieldDescriptor.Builder builder, String str) {
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(i10);
        builder.withProperty(zzfaVar.zzb()).build();
        return FieldDescriptor.builder(str);
    }

    public static Integer e(int i10, HashMap map, Integer num, int i11) {
        map.put(num, Integer.valueOf(i10));
        return Integer.valueOf(i11);
    }

    public static String f(TopBarView.TopBarViewHolder topBarViewHolder, StringBuilder sb2) {
        sb2.append(topBarViewHolder.toString());
        return sb2.toString();
    }

    public static String g(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String h(StringBuilder sb2, int i10, char c6) {
        sb2.append(i10);
        sb2.append(c6);
        return sb2.toString();
    }

    public static StringBuilder i(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static StringBuilder j(String str, String str2, Object[] objArr, String str3) {
        Log.d(str, str2, objArr);
        return new StringBuilder(str3);
    }

    @Override // p2.c.b
    public void a(View view) {
        ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = 8388691;
        view.findViewById(R.id.tip_text).setVisibility(8);
        ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
        p2.c cVar = (p2.c) view.getTag();
        if (cVar != null) {
            imageView.setImageResource(R.drawable.ic_vector_cv_lens);
            cVar.f27385m = com.android.camera.data.data.v.t();
            com.android.camera.features.mode.capture.A.g(imageView, com.android.camera.data.data.v.t());
            com.android.camera.features.mode.capture.A.e(view);
        }
        M.i.i(view);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.MediaMetadata.a(android.os.Bundle):com.google.android.exoplayer2.MediaMetadata */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride.a(android.os.Bundle):com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.video.ColorInfo.a(android.os.Bundle):com.google.android.exoplayer2.video.ColorInfo */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f110a) {
            case 13:
                return MediaMetadata.fromBundle(bundle);
            case 14:
            default:
                return ColorInfo.lambda$static$0(bundle);
            case 15:
                return DefaultTrackSelector.SelectionOverride.lambda$static$0(bundle);
        }
    }

    @Override // com.hannto.avocado.lib.RequestListener
    public void onResponse(boolean z4, JSONObject jSONObject, HanntoError hanntoError) {
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.drm.DrmSessionManager.DrmSessionReference.b():void */
    @Override // com.google.android.exoplayer2.drm.DrmSessionManager.DrmSessionReference
    public void release() {
        DrmSessionManager.DrmSessionReference.lambda$static$0();
    }

    @Override // io.reactivex.SingleOnSubscribe
    public void subscribe(SingleEmitter it) {
        kotlin.jvm.internal.l.f(it, "it");
        throw new IllegalStateException("Failed to get preload app path!");
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f110a) {
            case 11:
                return TopConfigItemUtil.getVideoLogItemBuilder$lambda$219(i10);
            default:
                boolean zE = com.android.camera.data.data.o.E();
                C3211a c3211a = new C3211a();
                c3211a.f27802a = R.drawable.ic_vector_center_mark_top_mm;
                c3211a.b = R.raw.extra_anim_center_mark_top_mm;
                c3211a.f27803c = R.string.f7t;
                c3211a.f27804f = null;
                c3211a.f27805g = zE;
                c3211a.f27806h = true;
                c3211a.f27807i = null;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                return c3211a;
        }
    }
}
