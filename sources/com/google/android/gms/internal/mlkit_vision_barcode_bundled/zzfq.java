package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzfq implements zzge {
    private final zzfm zza;
    private final zzgs zzb;
    private final boolean zzc;
    private final zzdt zzd;

    private zzfq(zzgs zzgsVar, zzdt zzdtVar, zzfm zzfmVar) {
        this.zzb = zzgsVar;
        this.zzc = zzfmVar instanceof zzed;
        this.zzd = zzdtVar;
        this.zza = zzfmVar;
    }

    public static zzfq zzc(zzgs zzgsVar, zzdt zzdtVar, zzfm zzfmVar) {
        return new zzfq(zzgsVar, zzdtVar, zzfmVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final int zza(Object obj) {
        int iZzb = ((zzeh) obj).zzc.zzb();
        return this.zzc ? iZzb + ((zzed) obj).zzb.zzb() : iZzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final int zzb(Object obj) {
        int iHashCode = ((zzeh) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzed) obj).zzb.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final Object zze() {
        zzfm zzfmVar = this.zza;
        return zzfmVar instanceof zzeh ? ((zzeh) zzfmVar).zzK() : zzfmVar.zzZ().zzk();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final void zzf(Object obj) {
        this.zzb.zza(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final void zzg(Object obj, Object obj2) {
        zzgg.zzp(this.zzb, obj, obj2);
        if (this.zzc) {
            zzgg.zzo(this.zzd, obj, obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b5 A[EDGE_INSN: B:57:0x00b5->B:33:0x00b5 BREAK  A[LOOP:1: B:18:0x0062->B:60:0x0062], SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzh(Object obj, byte[] bArr, int i10, int i11, zzcu zzcuVar) throws IOException {
        zzeh zzehVar = (zzeh) obj;
        zzgt zzgtVarZzf = zzehVar.zzc;
        if (zzgtVarZzf == zzgt.zzc()) {
            zzgtVarZzf = zzgt.zzf();
            zzehVar.zzc = zzgtVarZzf;
        }
        zzdx zzdxVarZzc = ((zzed) obj).zzc();
        zzef zzefVarZzb = null;
        while (i10 < i11) {
            int iZzj = zzcv.zzj(bArr, i10, zzcuVar);
            int i12 = zzcuVar.zza;
            if (i12 == 11) {
                int i13 = 0;
                zzdf zzdfVar = null;
                while (iZzj < i11) {
                    iZzj = zzcv.zzj(bArr, iZzj, zzcuVar);
                    int i14 = zzcuVar.zza;
                    int i15 = i14 >>> 3;
                    int i16 = i14 & 7;
                    if (i15 != 2) {
                        if (i15 == 3) {
                            if (zzefVarZzb != null) {
                                iZzj = zzcv.zze(zzfu.zza().zzb(zzefVarZzb.zza.getClass()), bArr, iZzj, i11, zzcuVar);
                                zzdxVarZzc.zzi(zzefVarZzb.zzb, zzcuVar.zzc);
                            } else if (i16 == 2) {
                                iZzj = zzcv.zza(bArr, iZzj, zzcuVar);
                                zzdfVar = (zzdf) zzcuVar.zzc;
                            }
                        }
                        if (i14 != 12) {
                            break;
                        } else {
                            iZzj = zzcv.zzp(i14, bArr, iZzj, i11, zzcuVar);
                        }
                    } else if (i16 == 0) {
                        iZzj = zzcv.zzj(bArr, iZzj, zzcuVar);
                        i13 = zzcuVar.zza;
                        zzefVarZzb = zzcuVar.zzd.zzb(this.zza, i13);
                    } else if (i14 != 12) {
                    }
                }
                if (zzdfVar != null) {
                    zzgtVarZzf.zzj((i13 << 3) | 2, zzdfVar);
                }
                i10 = iZzj;
            } else if ((i12 & 7) == 2) {
                zzef zzefVarZzb2 = zzcuVar.zzd.zzb(this.zza, i12 >>> 3);
                if (zzefVarZzb2 != null) {
                    i10 = zzcv.zze(zzfu.zza().zzb(zzefVarZzb2.zza.getClass()), bArr, iZzj, i11, zzcuVar);
                    zzdxVarZzc.zzi(zzefVarZzb2.zzb, zzcuVar.zzc);
                } else {
                    i10 = zzcv.zzi(i12, bArr, iZzj, i11, zzgtVarZzf, zzcuVar);
                }
                zzefVarZzb = zzefVarZzb2;
            } else {
                i10 = zzcv.zzp(i12, bArr, iZzj, i11, zzcuVar);
            }
        }
        if (i10 != i11) {
            throw new zzer("Failed to parse the message.");
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final void zzi(Object obj, zzhh zzhhVar) throws IOException {
        Iterator itZzf = ((zzed) obj).zzb.zzf();
        while (itZzf.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzf.next();
            zzdw zzdwVar = (zzdw) entry.getKey();
            if (zzdwVar.zze() != zzhg.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzdwVar.zzg();
            zzdwVar.zzf();
            if (entry instanceof zzeu) {
                zzhhVar.zzw(zzdwVar.zza(), ((zzeu) entry).zza().zzb());
            } else {
                zzhhVar.zzw(zzdwVar.zza(), entry.getValue());
            }
        }
        ((zzeh) obj).zzc.zzk(zzhhVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final boolean zzj(Object obj, Object obj2) {
        if (!((zzeh) obj).zzc.equals(((zzeh) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzed) obj).zzb.equals(((zzed) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final boolean zzk(Object obj) {
        return ((zzed) obj).zzb.zzk();
    }
}
