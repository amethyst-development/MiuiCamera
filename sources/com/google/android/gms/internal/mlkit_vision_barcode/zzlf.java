package com.google.android.gms.internal.mlkit_vision_barcode;

import A.M;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzlf implements ObjectEncoder {
    static final zzlf zza = new zzlf();
    private static final FieldDescriptor zzb = M.d(1, FieldDescriptor.builder("inferenceCommonLogEvent"));
    private static final FieldDescriptor zzc = M.d(2, FieldDescriptor.builder("options"));
    private static final FieldDescriptor zzd = M.d(3, FieldDescriptor.builder("detectedBarcodeFormats"));
    private static final FieldDescriptor zze = M.d(4, FieldDescriptor.builder("detectedBarcodeValueTypes"));
    private static final FieldDescriptor zzf = M.d(5, FieldDescriptor.builder("imageInfo"));

    private zzlf() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzrr zzrrVar = (zzrr) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzrrVar.zzd());
        objectEncoderContext2.add(zzc, zzrrVar.zze());
        objectEncoderContext2.add(zzd, zzrrVar.zza());
        objectEncoderContext2.add(zze, zzrrVar.zzb());
        objectEncoderContext2.add(zzf, zzrrVar.zzc());
    }
}
