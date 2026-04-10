package com.google.android.gms.internal.mlkit_vision_common;

import A.Q;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.xiaomi.onetrack.api.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzgp implements ObjectEncoder {
    static final zzgp zza = new zzgp();
    private static final FieldDescriptor zzb = Q.b(1, FieldDescriptor.builder("deviceInfo"));
    private static final FieldDescriptor zzc = Q.b(2, FieldDescriptor.builder("nnapiInfo"));
    private static final FieldDescriptor zzd = Q.b(3, FieldDescriptor.builder("gpuInfo"));
    private static final FieldDescriptor zze = Q.b(4, FieldDescriptor.builder("pipelineIdentifier"));
    private static final FieldDescriptor zzf = Q.b(5, FieldDescriptor.builder("acceptedConfigurations"));
    private static final FieldDescriptor zzg = Q.b(6, FieldDescriptor.builder(a.f19720a));
    private static final FieldDescriptor zzh = Q.b(7, FieldDescriptor.builder("status"));
    private static final FieldDescriptor zzi = Q.b(8, FieldDescriptor.builder("customErrors"));
    private static final FieldDescriptor zzj = Q.b(9, FieldDescriptor.builder("benchmarkStatus"));
    private static final FieldDescriptor zzk = Q.b(10, FieldDescriptor.builder("validationTestResult"));
    private static final FieldDescriptor zzl = Q.b(11, FieldDescriptor.builder("timestampUs"));
    private static final FieldDescriptor zzm = Q.b(12, FieldDescriptor.builder("elapsedUs"));

    private zzgp() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
