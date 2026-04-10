package com.google.android.gms.internal.mlkit_common;

import A.N2;
import Mf.f;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
final class zzhc implements ObjectEncoder {
    static final zzhc zza = new zzhc();

    static {
        f.h(11, N2.a(10, N2.a(9, N2.a(8, N2.a(7, N2.a(6, N2.a(5, N2.a(4, N2.a(3, N2.a(2, N2.a(1, FieldDescriptor.builder("status"), "options"), "model"), IjkMediaMeta.IJKM_KEY_LANGUAGE), "segmentationRequest"), "segmentationResult"), "aggregatedSegmentations"), "durationMs"), "nativeSegmentationException"), "downloadErrorCodes"), "domain"));
    }

    private zzhc() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
