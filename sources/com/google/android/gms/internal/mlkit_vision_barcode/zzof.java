package com.google.android.gms.internal.mlkit_vision_barcode;

import A.M;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzof implements ObjectEncoder {
    static final zzof zza = new zzof();
    private static final FieldDescriptor zzb = M.d(1, FieldDescriptor.builder("xMin"));
    private static final FieldDescriptor zzc = M.d(2, FieldDescriptor.builder("yMin"));
    private static final FieldDescriptor zzd = M.d(3, FieldDescriptor.builder("xMax"));
    private static final FieldDescriptor zze = M.d(4, FieldDescriptor.builder("yMax"));
    private static final FieldDescriptor zzf = M.d(5, FieldDescriptor.builder("confidenceScore"));

    private zzof() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzur zzurVar = (zzur) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzurVar.zzc());
        objectEncoderContext2.add(zzc, zzurVar.zze());
        objectEncoderContext2.add(zzd, zzurVar.zzb());
        objectEncoderContext2.add(zze, zzurVar.zzd());
        objectEncoderContext2.add(zzf, zzurVar.zza());
    }
}
