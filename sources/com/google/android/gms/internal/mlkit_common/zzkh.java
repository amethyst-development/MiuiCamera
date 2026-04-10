package com.google.android.gms.internal.mlkit_common;

import V1.A;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzkh implements ObjectEncoder {
    static final zzkh zza = new zzkh();
    private static final FieldDescriptor zzb = A.a(1, FieldDescriptor.builder("appId"));
    private static final FieldDescriptor zzc = A.a(2, FieldDescriptor.builder("appVersion"));
    private static final FieldDescriptor zzd = A.a(3, FieldDescriptor.builder("firebaseProjectId"));
    private static final FieldDescriptor zze = A.a(4, FieldDescriptor.builder("mlSdkVersion"));
    private static final FieldDescriptor zzf = A.a(5, FieldDescriptor.builder("tfliteSchemaVersion"));
    private static final FieldDescriptor zzg = A.a(6, FieldDescriptor.builder("gcmSenderId"));
    private static final FieldDescriptor zzh = A.a(7, FieldDescriptor.builder("apiKey"));
    private static final FieldDescriptor zzi = A.a(8, FieldDescriptor.builder("languages"));
    private static final FieldDescriptor zzj = A.a(9, FieldDescriptor.builder("mlSdkInstanceId"));
    private static final FieldDescriptor zzk = A.a(10, FieldDescriptor.builder("isClearcutClient"));
    private static final FieldDescriptor zzl = A.a(11, FieldDescriptor.builder("isStandaloneMlkit"));
    private static final FieldDescriptor zzm = A.a(12, FieldDescriptor.builder("isJsonLogging"));
    private static final FieldDescriptor zzn = A.a(13, FieldDescriptor.builder("buildLevel"));
    private static final FieldDescriptor zzo = A.a(14, FieldDescriptor.builder("optionalModuleVersion"));

    private zzkh() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzqv zzqvVar = (zzqv) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzqvVar.zzg());
        objectEncoderContext2.add(zzc, zzqvVar.zzh());
        objectEncoderContext2.add(zzd, (Object) null);
        objectEncoderContext2.add(zze, zzqvVar.zzj());
        objectEncoderContext2.add(zzf, zzqvVar.zzk());
        objectEncoderContext2.add(zzg, (Object) null);
        objectEncoderContext2.add(zzh, (Object) null);
        objectEncoderContext2.add(zzi, zzqvVar.zza());
        objectEncoderContext2.add(zzj, zzqvVar.zzi());
        objectEncoderContext2.add(zzk, zzqvVar.zzb());
        objectEncoderContext2.add(zzl, zzqvVar.zzd());
        objectEncoderContext2.add(zzm, zzqvVar.zzc());
        objectEncoderContext2.add(zzn, zzqvVar.zze());
        objectEncoderContext2.add(zzo, zzqvVar.zzf());
    }
}
