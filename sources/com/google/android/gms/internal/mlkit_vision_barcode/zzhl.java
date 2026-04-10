package com.google.android.gms.internal.mlkit_vision_barcode;

import A.M;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzhl implements ObjectEncoder {
    static final zzhl zza = new zzhl();
    private static final FieldDescriptor zzb = M.d(1, FieldDescriptor.builder("errorCode"));
    private static final FieldDescriptor zzc = M.d(2, FieldDescriptor.builder("hasResult"));
    private static final FieldDescriptor zzd = M.d(3, FieldDescriptor.builder("isColdCall"));
    private static final FieldDescriptor zze = M.d(4, FieldDescriptor.builder("imageInfo"));
    private static final FieldDescriptor zzf = M.d(5, FieldDescriptor.builder("options"));
    private static final FieldDescriptor zzg = M.d(6, FieldDescriptor.builder("detectedBarcodeFormats"));
    private static final FieldDescriptor zzh = M.d(7, FieldDescriptor.builder("detectedBarcodeValueTypes"));

    private zzhl() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzft zzftVar = (zzft) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzftVar.zzc());
        objectEncoderContext2.add(zzc, (Object) null);
        objectEncoderContext2.add(zzd, zzftVar.zze());
        objectEncoderContext2.add(zze, (Object) null);
        objectEncoderContext2.add(zzf, zzftVar.zzd());
        objectEncoderContext2.add(zzg, zzftVar.zza());
        objectEncoderContext2.add(zzh, zzftVar.zzb());
    }
}
