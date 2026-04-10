package com.google.android.gms.internal.mlkit_vision_common;

import A.Q;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzdt implements ObjectEncoder {
    static final zzdt zza = new zzdt();
    private static final FieldDescriptor zzb = Q.b(1, FieldDescriptor.builder("sdkVersion"));
    private static final FieldDescriptor zzc = Q.b(2, FieldDescriptor.builder("osBuild"));
    private static final FieldDescriptor zzd = Q.b(3, FieldDescriptor.builder("brand"));
    private static final FieldDescriptor zze = Q.b(4, FieldDescriptor.builder("device"));
    private static final FieldDescriptor zzf = Q.b(5, FieldDescriptor.builder("hardware"));
    private static final FieldDescriptor zzg = Q.b(6, FieldDescriptor.builder("manufacturer"));
    private static final FieldDescriptor zzh = Q.b(7, FieldDescriptor.builder("model"));
    private static final FieldDescriptor zzi = Q.b(8, FieldDescriptor.builder("product"));
    private static final FieldDescriptor zzj = Q.b(9, FieldDescriptor.builder("soc"));
    private static final FieldDescriptor zzk = Q.b(10, FieldDescriptor.builder("socMetaBuildId"));

    private zzdt() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
