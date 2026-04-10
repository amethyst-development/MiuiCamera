package com.google.android.gms.internal.mlkit_vision_common;

import A.Q;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzgl implements ObjectEncoder {
    static final zzgl zza = new zzgl();
    private static final FieldDescriptor zzb = Q.b(1, FieldDescriptor.builder("inferenceCommonLogEvent"));
    private static final FieldDescriptor zzc = Q.b(2, FieldDescriptor.builder("options"));
    private static final FieldDescriptor zzd = Q.b(3, FieldDescriptor.builder("inputLength"));
    private static final FieldDescriptor zze = Q.b(4, FieldDescriptor.builder("outputLength"));
    private static final FieldDescriptor zzf = Q.b(5, FieldDescriptor.builder("loadDictionaryErrorCode"));
    private static final FieldDescriptor zzg = Q.b(6, FieldDescriptor.builder("translateResultStatusCode"));
    private static final FieldDescriptor zzh = Q.b(7, FieldDescriptor.builder("status"));
    private static final FieldDescriptor zzi = Q.b(8, FieldDescriptor.builder("downloadHttpResponseCode"));

    private zzgl() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
