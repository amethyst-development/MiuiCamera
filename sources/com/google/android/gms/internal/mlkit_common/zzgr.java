package com.google.android.gms.internal.mlkit_common;

import V1.A;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.xiaomi.onetrack.g.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzgr implements ObjectEncoder {
    static final zzgr zza = new zzgr();
    private static final FieldDescriptor zzb = A.a(1, FieldDescriptor.builder("name"));
    private static final FieldDescriptor zzc = A.a(2, FieldDescriptor.builder("version"));
    private static final FieldDescriptor zzd = A.a(3, FieldDescriptor.builder("source"));
    private static final FieldDescriptor zze = A.a(4, FieldDescriptor.builder("uri"));
    private static final FieldDescriptor zzf = A.a(5, FieldDescriptor.builder(a.e));
    private static final FieldDescriptor zzg = A.a(6, FieldDescriptor.builder("modelType"));
    private static final FieldDescriptor zzh = A.a(7, FieldDescriptor.builder("size"));
    private static final FieldDescriptor zzi = A.a(8, FieldDescriptor.builder("hasLabelMap"));
    private static final FieldDescriptor zzj = A.a(9, FieldDescriptor.builder("isManifestModel"));

    private zzgr() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zznh zznhVar = (zznh) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zznhVar.zzd());
        objectEncoderContext2.add(zzc, (Object) null);
        objectEncoderContext2.add(zzd, zznhVar.zzb());
        objectEncoderContext2.add(zze, (Object) null);
        objectEncoderContext2.add(zzf, zznhVar.zzc());
        objectEncoderContext2.add(zzg, zznhVar.zza());
        objectEncoderContext2.add(zzh, (Object) null);
        objectEncoderContext2.add(zzi, (Object) null);
        objectEncoderContext2.add(zzj, (Object) null);
    }
}
