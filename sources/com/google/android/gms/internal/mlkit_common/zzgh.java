package com.google.android.gms.internal.mlkit_common;

import V1.A;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzgh implements ObjectEncoder {
    static final zzgh zza = new zzgh();
    private static final FieldDescriptor zzb = A.a(1, FieldDescriptor.builder("modelType"));
    private static final FieldDescriptor zzc = A.a(2, FieldDescriptor.builder("isDownloaded"));
    private static final FieldDescriptor zzd = A.a(3, FieldDescriptor.builder("modelName"));

    private zzgh() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzmj zzmjVar = (zzmj) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzmjVar.zza());
        objectEncoderContext2.add(zzc, zzmjVar.zzb());
        objectEncoderContext2.add(zzd, (Object) null);
    }
}
