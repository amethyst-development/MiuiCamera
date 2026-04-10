package com.google.android.gms.internal.mlkit_vision_barcode;

import A.N;
import A.O;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
final class zzor implements ObjectEncoder {
    static final zzor zza = new zzor();

    static {
        O.g(2, N.d(1, FieldDescriptor.builder(IjkMediaMeta.IJKM_KEY_LANGUAGE), "inferenceCommonLogEvent"));
    }

    private zzor() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
