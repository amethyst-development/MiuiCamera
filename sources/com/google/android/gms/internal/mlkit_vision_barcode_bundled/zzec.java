package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: loaded from: classes3.dex */
public class zzec extends zzeb implements zzfn {
    public zzec(zzed zzedVar) {
        super(zzedVar);
    }

    /* JADX DEBUG: Method merged with bridge method: zzi()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/zzeh; */
    /* JADX DEBUG: Method merged with bridge method: zzk()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/zzfm; */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeb, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfl
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzed zzk() {
        if (!((zzed) this.zza).zzY()) {
            return (zzed) this.zza;
        }
        ((zzed) this.zza).zzb.zzg();
        return (zzed) super.zzk();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeb
    public final void zzn() {
        super.zzn();
        if (((zzed) this.zza).zzb != zzdx.zzd()) {
            zzed zzedVar = (zzed) this.zza;
            zzedVar.zzb = zzedVar.zzb.clone();
        }
    }
}
