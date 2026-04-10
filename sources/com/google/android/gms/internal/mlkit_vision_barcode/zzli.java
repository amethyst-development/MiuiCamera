package com.google.android.gms.internal.mlkit_vision_barcode;

import A.N;
import A.O;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
final class zzli implements ObjectEncoder {
    static final zzli zza = new zzli();

    static {
        O.g(11, N.d(10, N.d(9, N.d(8, N.d(7, N.d(6, N.d(5, N.d(4, N.d(3, N.d(2, N.d(1, FieldDescriptor.builder("status"), "options"), "model"), IjkMediaMeta.IJKM_KEY_LANGUAGE), "segmentationRequest"), "segmentationResult"), "aggregatedSegmentations"), "durationMs"), "nativeSegmentationException"), "downloadErrorCodes"), "domain"));
    }

    private zzli() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
