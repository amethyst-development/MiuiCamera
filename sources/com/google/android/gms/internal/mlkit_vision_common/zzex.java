package com.google.android.gms.internal.mlkit_vision_common;

import A.Q;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzex implements ObjectEncoder {
    static final zzex zza = new zzex();
    private static final FieldDescriptor zzb = Q.b(1, FieldDescriptor.builder("category"));
    private static final FieldDescriptor zzc = Q.b(2, FieldDescriptor.builder("classificationConfidence"));
    private static final FieldDescriptor zzd = Q.b(3, FieldDescriptor.builder("trackingId"));
    private static final FieldDescriptor zze = Q.b(4, FieldDescriptor.builder("labelCount"));

    private zzex() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
