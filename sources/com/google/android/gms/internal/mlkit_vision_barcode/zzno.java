package com.google.android.gms.internal.mlkit_vision_barcode;

import A.N;
import A.O;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzno implements ObjectEncoder {
    static final zzno zza = new zzno();

    static {
        O.g(4, N.d(3, N.d(2, N.d(1, FieldDescriptor.builder("inferenceCommonLogEvent"), "imageInfo"), "errorCode"), "params"));
    }

    private zzno() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
