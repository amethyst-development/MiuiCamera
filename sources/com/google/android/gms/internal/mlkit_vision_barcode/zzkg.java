package com.google.android.gms.internal.mlkit_vision_barcode;

import A.M;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzkg implements ObjectEncoder {
    static final zzkg zza = new zzkg();
    private static final FieldDescriptor zzb = M.d(1, FieldDescriptor.builder("imageFormat"));
    private static final FieldDescriptor zzc = M.d(2, FieldDescriptor.builder("originalImageSize"));
    private static final FieldDescriptor zzd = M.d(3, FieldDescriptor.builder("compressedImageSize"));
    private static final FieldDescriptor zze = M.d(4, FieldDescriptor.builder("isOdmlImage"));

    private zzkg() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzqk zzqkVar = (zzqk) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzqkVar.zza());
        objectEncoderContext2.add(zzc, zzqkVar.zzb());
        objectEncoderContext2.add(zzd, (Object) null);
        objectEncoderContext2.add(zze, (Object) null);
    }
}
