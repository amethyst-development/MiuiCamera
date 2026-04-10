package com.google.android.gms.internal.mlkit_vision_barcode;

import A.M;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzka implements ObjectEncoder {
    static final zzka zza = new zzka();
    private static final FieldDescriptor zzb = M.d(1, FieldDescriptor.builder("maxMs"));
    private static final FieldDescriptor zzc = M.d(2, FieldDescriptor.builder("minMs"));
    private static final FieldDescriptor zzd = M.d(3, FieldDescriptor.builder("avgMs"));
    private static final FieldDescriptor zze = M.d(4, FieldDescriptor.builder("firstQuartileMs"));
    private static final FieldDescriptor zzf = M.d(5, FieldDescriptor.builder("medianMs"));
    private static final FieldDescriptor zzg = M.d(6, FieldDescriptor.builder("thirdQuartileMs"));

    private zzka() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzqd zzqdVar = (zzqd) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzqdVar.zzc());
        objectEncoderContext2.add(zzc, zzqdVar.zze());
        objectEncoderContext2.add(zzd, zzqdVar.zza());
        objectEncoderContext2.add(zze, zzqdVar.zzb());
        objectEncoderContext2.add(zzf, zzqdVar.zzd());
        objectEncoderContext2.add(zzg, zzqdVar.zzf());
    }
}
