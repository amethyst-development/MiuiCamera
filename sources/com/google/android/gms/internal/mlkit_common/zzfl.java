package com.google.android.gms.internal.mlkit_common;

import A.N2;
import Mf.f;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzfl implements ObjectEncoder {
    static final zzfl zza = new zzfl();

    static {
        f.h(11, N2.a(10, N2.a(9, N2.a(8, N2.a(7, N2.a(6, N2.a(5, N2.a(4, N2.a(3, N2.a(2, N2.a(1, FieldDescriptor.builder("sdkVersion"), "osBuild"), "brand"), "device"), "hardware"), "manufacturer"), "model"), "product"), "soc"), "socMetaBuildId"), "fingerprint"));
    }

    private zzfl() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
