package com.google.android.gms.internal.mlkit_vision_common;

import A.Q;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzea implements ObjectEncoder {
    static final zzea zza = new zzea();
    private static final FieldDescriptor zzb = Q.b(1, FieldDescriptor.builder("landmarkMode"));
    private static final FieldDescriptor zzc = Q.b(2, FieldDescriptor.builder("classificationMode"));
    private static final FieldDescriptor zzd = Q.b(3, FieldDescriptor.builder("performanceMode"));
    private static final FieldDescriptor zze = Q.b(4, FieldDescriptor.builder("contourMode"));
    private static final FieldDescriptor zzf = Q.b(5, FieldDescriptor.builder("isTrackingEnabled"));
    private static final FieldDescriptor zzg = Q.b(6, FieldDescriptor.builder("minFaceSize"));

    private zzea() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
