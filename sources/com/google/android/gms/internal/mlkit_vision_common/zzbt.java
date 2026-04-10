package com.google.android.gms.internal.mlkit_vision_common;

import A.Q;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzbt implements ObjectEncoder {
    static final zzbt zza = new zzbt();
    private static final FieldDescriptor zzb = Q.b(1, FieldDescriptor.builder("durationMs"));
    private static final FieldDescriptor zzc = Q.b(2, FieldDescriptor.builder("handledErrors"));
    private static final FieldDescriptor zzd = Q.b(3, FieldDescriptor.builder("partiallyHandledErrors"));
    private static final FieldDescriptor zze = Q.b(4, FieldDescriptor.builder("unhandledErrors"));
    private static final FieldDescriptor zzf = Q.b(5, FieldDescriptor.builder("modelNamespace"));
    private static final FieldDescriptor zzg = Q.b(6, FieldDescriptor.builder("delegateFilter"));
    private static final FieldDescriptor zzh = Q.b(7, FieldDescriptor.builder("httpResponseCode"));

    private zzbt() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
