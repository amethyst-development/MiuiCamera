package Mf;

import A.C0542c0;
import A.P;
import android.os.Bundle;
import b0.F;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.gms.internal.mlkit_common.zzay;
import com.google.firebase.encoders.FieldDescriptor;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import kotlin.jvm.internal.l;
import miuix.preference.SingleChoicePreferenceCategory;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.impl.values.TypeStore;
import r2.C3211a;
import r2.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements g.b, ListenerSet.Event, Bundleable.Creator, u2.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5569a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getConfigEquipStreetItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSettingItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTiltItemBuilder():r2.g$a, com.google.android.exoplayer2.ExoPlayerImpl.updatePlaybackInfo(com.google.android.exoplayer2.PlaybackInfo, int, int, boolean, boolean, int, long, int):void, com.google.android.exoplayer2.MediaItem.ClippingConfiguration.<clinit>():void, com.google.android.exoplayer2.source.ads.AdPlaybackState.<clinit>():void] */
    public /* synthetic */ f(int i10) {
        this.f5569a = i10;
    }

    public static /* synthetic */ boolean b(int i10) {
        if (i10 == 1 || i10 == 2) {
            return false;
        }
        if (i10 == 3 || i10 == 4) {
            return true;
        }
        throw null;
    }

    public static int c(int i10, int i11, TypeStore typeStore, QNameSet qNameSet, int i12, int i13) {
        typeStore.remove_element(qNameSet, i10 - i11);
        return i12 + i13;
    }

    public static String d(int i10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String e(File file, StringBuilder sb2) {
        sb2.append(file.getAbsolutePath());
        return sb2.toString();
    }

    public static String f(StringBuffer stringBuffer, String str, String str2) {
        stringBuffer.append(str);
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    public static StringBuilder g(int i10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        return sb2;
    }

    public static void h(int i10, FieldDescriptor.Builder builder) {
        zzay zzayVar = new zzay();
        zzayVar.zza(i10);
        builder.withProperty(zzayVar.zzb()).build();
    }

    @Override // u2.h
    public void a(SingleChoicePreferenceCategory preference) {
        l.f(preference, "preference");
        String string = Global.getContext().getResources().getString(R.string.ge3);
        l.e(string, "getString(...)");
        if (preference.d.equals(string)) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.J0()) {
                P.i("pref_camera_crop_preferred_key", false);
            }
        }
        if (preference.d.equals(string) && ((F) C0542c0.g(F.class)).f11205f) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.b();
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.MediaItem.ClippingConfiguration.a(android.os.Bundle):com.google.android.exoplayer2.MediaItem$ClippingProperties */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.source.ads.AdPlaybackState.a(android.os.Bundle):com.google.android.exoplayer2.source.ads.AdPlaybackState */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f5569a) {
            case 8:
                return MediaItem.ClippingConfiguration.lambda$static$0(bundle);
            default:
                return AdPlaybackState.fromBundle(bundle);
        }
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onSeekProcessed();
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f5569a) {
            case 4:
                return TopConfigItemUtil.getConfigEquipStreetItemBuilder$lambda$133(i10);
            case 5:
                return TopConfigItemUtil.getSettingItemBuilder$lambda$341(i10);
            default:
                return TopConfigItemUtil.getTiltItemBuilder$lambda$398(i10);
        }
    }
}
