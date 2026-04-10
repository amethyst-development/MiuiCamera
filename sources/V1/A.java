package V1;

import android.os.Bundle;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.faceunity.core.avatar.model.Scene;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.HeartRating;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.gms.internal.mlkit_common.zzay;
import com.google.firebase.encoders.FieldDescriptor;
import java.util.Arrays;
import java.util.HashSet;
import r2.C3211a;
import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements g.b, Bundleable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8907a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioTrackItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCarPanningCaptureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCineMasterPopupItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getPortraitRepairItemBuilder():r2.g$a, com.google.android.exoplayer2.HeartRating.<clinit>():void, com.google.android.exoplayer2.Tracks.Group.<clinit>():void, com.google.android.exoplayer2.audio.AudioAttributes.<clinit>():void, com.google.android.exoplayer2.source.TrackGroup.<clinit>():void] */
    public /* synthetic */ A(int i10) {
        this.f8907a = i10;
    }

    public static FieldDescriptor a(int i10, FieldDescriptor.Builder builder) {
        zzay zzayVar = new zzay();
        zzayVar.zza(i10);
        return builder.withProperty(zzayVar.zzb()).build();
    }

    public static String b(int i10, StringBuilder sb2) {
        sb2.append(Integer.toHexString(i10));
        return sb2.toString();
    }

    public static String c(long j10, String str) {
        return str + j10;
    }

    public static String d(long j10, String str, String str2) {
        return str + j10 + str2;
    }

    public static String e(Scene scene, StringBuilder sb2, String str) {
        sb2.append(scene.getMSceneId());
        sb2.append(str);
        return sb2.toString();
    }

    public static String f(String str, String str2, String str3, String str4, String str5) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(str2);
        stringBuffer.append(str3);
        stringBuffer.append(str4);
        stringBuffer.append(str5);
        return stringBuffer.toString();
    }

    public static String g(StringBuilder sb2, int[] iArr) {
        sb2.append(Arrays.toString(iArr));
        return sb2.toString();
    }

    public static StringBuilder h(String str, String str2, String str3, int i10, String str4) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2;
    }

    public static void i(String str, String str2, boolean z4) {
        LogU.i(str2, str + z4);
    }

    public static void j(StringBuilder sb2, String str, int i10) {
        sb2.append(Integer.toHexString(i10));
        sb2.append(str);
    }

    public static void k(HashSet hashSet, String str, String str2, String str3, String str4) {
        hashSet.add(str);
        hashSet.add(str2);
        hashSet.add(str3);
        hashSet.add(str4);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.HeartRating.b(android.os.Bundle):com.google.android.exoplayer2.HeartRating */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.Tracks.Group.a(android.os.Bundle):com.google.android.exoplayer2.Tracks$Group */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.audio.AudioAttributes.a(android.os.Bundle):com.google.android.exoplayer2.audio.AudioAttributes */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.source.TrackGroup.a(android.os.Bundle):com.google.android.exoplayer2.source.TrackGroup */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f8907a) {
            case 12:
                return HeartRating.fromBundle(bundle);
            case 13:
                return Tracks.Group.lambda$static$0(bundle);
            case 14:
                return AudioAttributes.lambda$static$0(bundle);
            default:
                return TrackGroup.lambda$static$0(bundle);
        }
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f8907a) {
            case 7:
                return TopConfigItemUtil.getCineMasterPopupItemBuilder$lambda$125(i10);
            case 8:
                return TopConfigItemUtil.getAiAudioTrackItemBuilder$lambda$50(i10);
            case 9:
                return TopConfigItemUtil.getPortraitRepairItemBuilder$lambda$306(i10);
            default:
                return TopConfigItemUtil.getCarPanningCaptureItemBuilder$lambda$119(i10);
        }
    }
}
