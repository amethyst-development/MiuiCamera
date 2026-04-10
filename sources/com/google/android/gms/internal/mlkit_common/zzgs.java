package com.google.android.gms.internal.mlkit_common;

import V1.A;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzgs implements ObjectEncoder {
    static final zzgs zza = new zzgs();
    private static final FieldDescriptor zzb = A.a(1, FieldDescriptor.builder("modelInfo"));
    private static final FieldDescriptor zzc = A.a(2, FieldDescriptor.builder("initialDownloadConditions"));
    private static final FieldDescriptor zzd = A.a(3, FieldDescriptor.builder("updateDownloadConditions"));
    private static final FieldDescriptor zze = A.a(4, FieldDescriptor.builder("isModelUpdateEnabled"));

    private zzgs() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, ((zznl) obj).zza());
        objectEncoderContext2.add(zzc, (Object) null);
        objectEncoderContext2.add(zzd, (Object) null);
        objectEncoderContext2.add(zze, (Object) null);
    }
}
