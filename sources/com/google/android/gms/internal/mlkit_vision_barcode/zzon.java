package com.google.android.gms.internal.mlkit_vision_barcode;

import A.M;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzon implements ObjectEncoder {
    static final zzon zza = new zzon();
    private static final FieldDescriptor zzb = M.d(1, FieldDescriptor.builder("appId"));
    private static final FieldDescriptor zzc = M.d(2, FieldDescriptor.builder("appVersion"));
    private static final FieldDescriptor zzd = M.d(3, FieldDescriptor.builder("firebaseProjectId"));
    private static final FieldDescriptor zze = M.d(4, FieldDescriptor.builder("mlSdkVersion"));
    private static final FieldDescriptor zzf = M.d(5, FieldDescriptor.builder("tfliteSchemaVersion"));
    private static final FieldDescriptor zzg = M.d(6, FieldDescriptor.builder("gcmSenderId"));
    private static final FieldDescriptor zzh = M.d(7, FieldDescriptor.builder("apiKey"));
    private static final FieldDescriptor zzi = M.d(8, FieldDescriptor.builder("languages"));
    private static final FieldDescriptor zzj = M.d(9, FieldDescriptor.builder("mlSdkInstanceId"));
    private static final FieldDescriptor zzk = M.d(10, FieldDescriptor.builder("isClearcutClient"));
    private static final FieldDescriptor zzl = M.d(11, FieldDescriptor.builder("isStandaloneMlkit"));
    private static final FieldDescriptor zzm = M.d(12, FieldDescriptor.builder("isJsonLogging"));
    private static final FieldDescriptor zzn = M.d(13, FieldDescriptor.builder("buildLevel"));
    private static final FieldDescriptor zzo = M.d(14, FieldDescriptor.builder("optionalModuleVersion"));

    private zzon() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzvd zzvdVar = (zzvd) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzvdVar.zzg());
        objectEncoderContext2.add(zzc, zzvdVar.zzh());
        objectEncoderContext2.add(zzd, (Object) null);
        objectEncoderContext2.add(zze, zzvdVar.zzj());
        objectEncoderContext2.add(zzf, zzvdVar.zzk());
        objectEncoderContext2.add(zzg, (Object) null);
        objectEncoderContext2.add(zzh, (Object) null);
        objectEncoderContext2.add(zzi, zzvdVar.zza());
        objectEncoderContext2.add(zzj, zzvdVar.zzi());
        objectEncoderContext2.add(zzk, zzvdVar.zzb());
        objectEncoderContext2.add(zzl, zzvdVar.zzd());
        objectEncoderContext2.add(zzm, zzvdVar.zzc());
        objectEncoderContext2.add(zzn, zzvdVar.zze());
        objectEncoderContext2.add(zzo, zzvdVar.zzf());
    }
}
