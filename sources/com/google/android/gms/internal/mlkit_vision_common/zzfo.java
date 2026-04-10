package com.google.android.gms.internal.mlkit_vision_common;

import A.Q;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzfo implements ObjectEncoder {
    static final zzfo zza = new zzfo();
    private static final FieldDescriptor zzb = Q.b(1, FieldDescriptor.builder("detectorOptions"));
    private static final FieldDescriptor zzc = Q.b(2, FieldDescriptor.builder("errorCodes"));
    private static final FieldDescriptor zzd = Q.b(3, FieldDescriptor.builder("totalInitializationMs"));
    private static final FieldDescriptor zze = Q.b(4, FieldDescriptor.builder("loggingInitializationMs"));
    private static final FieldDescriptor zzf = Q.b(5, FieldDescriptor.builder("otherErrors"));

    private zzfo() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
