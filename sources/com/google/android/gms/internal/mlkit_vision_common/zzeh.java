package com.google.android.gms.internal.mlkit_vision_common;

import A.Q;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzeh implements ObjectEncoder {
    static final zzeh zza = new zzeh();
    private static final FieldDescriptor zzb = Q.b(1, FieldDescriptor.builder("durationMs"));
    private static final FieldDescriptor zzc = Q.b(2, FieldDescriptor.builder("errorCode"));
    private static final FieldDescriptor zzd = Q.b(3, FieldDescriptor.builder("isColdCall"));
    private static final FieldDescriptor zze = Q.b(4, FieldDescriptor.builder("autoManageModelOnBackground"));
    private static final FieldDescriptor zzf = Q.b(5, FieldDescriptor.builder("autoManageModelOnLowMemory"));
    private static final FieldDescriptor zzg = Q.b(6, FieldDescriptor.builder("isNnApiEnabled"));
    private static final FieldDescriptor zzh = Q.b(7, FieldDescriptor.builder("eventsCount"));
    private static final FieldDescriptor zzi = Q.b(8, FieldDescriptor.builder("otherErrors"));
    private static final FieldDescriptor zzj = Q.b(9, FieldDescriptor.builder("remoteConfigValueForAcceleration"));
    private static final FieldDescriptor zzk = Q.b(10, FieldDescriptor.builder("isAccelerated"));

    private zzeh() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
