package com.google.android.gms.internal.mlkit_vision_barcode;

import A.M;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzkk implements ObjectEncoder {
    static final zzkk zza = new zzkk();
    private static final FieldDescriptor zzb = M.d(1, FieldDescriptor.builder("durationMs"));
    private static final FieldDescriptor zzc = M.d(2, FieldDescriptor.builder("errorCode"));
    private static final FieldDescriptor zzd = M.d(3, FieldDescriptor.builder("isColdCall"));
    private static final FieldDescriptor zze = M.d(4, FieldDescriptor.builder("autoManageModelOnBackground"));
    private static final FieldDescriptor zzf = M.d(5, FieldDescriptor.builder("autoManageModelOnLowMemory"));
    private static final FieldDescriptor zzg = M.d(6, FieldDescriptor.builder("isNnApiEnabled"));
    private static final FieldDescriptor zzh = M.d(7, FieldDescriptor.builder("eventsCount"));
    private static final FieldDescriptor zzi = M.d(8, FieldDescriptor.builder("otherErrors"));
    private static final FieldDescriptor zzj = M.d(9, FieldDescriptor.builder("remoteConfigValueForAcceleration"));
    private static final FieldDescriptor zzk = M.d(10, FieldDescriptor.builder("isAccelerated"));

    private zzkk() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzqq zzqqVar = (zzqq) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzqqVar.zze());
        objectEncoderContext2.add(zzc, zzqqVar.zza());
        objectEncoderContext2.add(zzd, zzqqVar.zzd());
        objectEncoderContext2.add(zze, zzqqVar.zzb());
        objectEncoderContext2.add(zzf, zzqqVar.zzc());
        objectEncoderContext2.add(zzg, (Object) null);
        objectEncoderContext2.add(zzh, (Object) null);
        objectEncoderContext2.add(zzi, (Object) null);
        objectEncoderContext2.add(zzj, (Object) null);
        objectEncoderContext2.add(zzk, (Object) null);
    }
}
