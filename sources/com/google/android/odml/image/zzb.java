package com.google.android.odml.image;

import A.W;

/* JADX INFO: loaded from: classes3.dex */
final class zzb extends zzh {
    private Integer zza;
    private Integer zzb;

    @Override // com.google.android.odml.image.zzh
    public final zzh zza(int i10) {
        this.zza = Integer.valueOf(i10);
        return this;
    }

    @Override // com.google.android.odml.image.zzh
    public final zzh zzb(int i10) {
        this.zzb = Integer.valueOf(i10);
        return this;
    }

    @Override // com.google.android.odml.image.zzh
    public final ImageProperties zzc() {
        Integer num = this.zza;
        if (num != null && this.zzb != null) {
            return new zzc(num.intValue(), this.zzb.intValue(), null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" imageFormat");
        }
        if (this.zzb == null) {
            sb2.append(" storageType");
        }
        String strValueOf = String.valueOf(sb2);
        throw new IllegalStateException(W.h(new StringBuilder(strValueOf.length() + 28), "Missing required properties:", strValueOf));
    }
}
