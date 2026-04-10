package com.google.android.gms.internal.mlkit_common;

import A.N2;
import Mf.f;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzkg implements ObjectEncoder {
    static final zzkg zza = new zzkg();

    static {
        f.h(5, N2.a(4, N2.a(3, N2.a(2, N2.a(1, FieldDescriptor.builder("isForegroundConfidenceMaskEnabled"), "isForegroundBitmapEnabled"), "isMultipleSubjectsEnabled"), "isSubjectConfidenceMaskEnabled"), "isSubjectBitmapEnabled"));
    }

    private zzkg() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
