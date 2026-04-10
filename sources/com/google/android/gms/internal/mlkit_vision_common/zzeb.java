package com.google.android.gms.internal.mlkit_vision_common;

import A.Q;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzeb implements ObjectEncoder {
    static final zzeb zza = new zzeb();
    private static final FieldDescriptor zzb = Q.b(1, FieldDescriptor.builder("mode"));
    private static final FieldDescriptor zzc = Q.b(2, FieldDescriptor.builder("landmark"));
    private static final FieldDescriptor zzd = Q.b(3, FieldDescriptor.builder("classification"));
    private static final FieldDescriptor zze = Q.b(4, FieldDescriptor.builder("prominentFaceOnly"));
    private static final FieldDescriptor zzf = Q.b(5, FieldDescriptor.builder("tracking"));
    private static final FieldDescriptor zzg = Q.b(6, FieldDescriptor.builder("minFaceSize"));

    private zzeb() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
