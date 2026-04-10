package com.google.android.gms.internal.mlkit_common;

import A.N2;
import Mf.f;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzfs implements ObjectEncoder {
    static final zzfs zza = new zzfs();

    static {
        f.h(15, N2.a(14, N2.a(13, N2.a(12, N2.a(11, N2.a(10, N2.a(9, N2.a(8, N2.a(7, N2.a(6, N2.a(5, N2.a(4, N2.a(3, N2.a(2, N2.a(1, FieldDescriptor.builder("initialImageUriCount"), "defaultCaptureMode"), "flashModeChangeAllowed"), "galleryImportAllowed"), "multiPageAllowed"), "filterAllowed"), "targetResolutionWidth"), "targetResolutionHeight"), "resultFormats"), "pageEditListenerSet"), "shadowRemovalAllowed"), "stainRemovalAllowed"), "enableAllNewFeaturesByDefault"), "pageLimitMax"), "enableGalleryImportAutoTransform"));
    }

    private zzfs() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
