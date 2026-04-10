package com.google.android.gms.internal.mlkit_vision_common;

import A.Q;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.xiaomi.onetrack.g.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzeq implements ObjectEncoder {
    static final zzeq zza = new zzeq();
    private static final FieldDescriptor zzb = Q.b(1, FieldDescriptor.builder("name"));
    private static final FieldDescriptor zzc = Q.b(2, FieldDescriptor.builder("version"));
    private static final FieldDescriptor zzd = Q.b(3, FieldDescriptor.builder("source"));
    private static final FieldDescriptor zze = Q.b(4, FieldDescriptor.builder("uri"));
    private static final FieldDescriptor zzf = Q.b(5, FieldDescriptor.builder(a.e));
    private static final FieldDescriptor zzg = Q.b(6, FieldDescriptor.builder("modelType"));
    private static final FieldDescriptor zzh = Q.b(7, FieldDescriptor.builder("size"));
    private static final FieldDescriptor zzi = Q.b(8, FieldDescriptor.builder("hasLabelMap"));
    private static final FieldDescriptor zzj = Q.b(9, FieldDescriptor.builder("isManifestModel"));

    private zzeq() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
