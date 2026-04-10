package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import A.P;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzgg {
    public static final /* synthetic */ int zza = 0;
    private static final zzgs zzb;

    static {
        int i10 = zzfu.zza;
        zzb = new zzgu();
    }

    public static void zzA(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzC(i10, list, z4);
    }

    public static void zzB(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzE(i10, list, z4);
    }

    public static void zzC(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzJ(i10, list, z4);
    }

    public static void zzD(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzL(i10, list, z4);
    }

    public static boolean zzE(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int zza(List list) {
        int iZzB;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzei) {
            zzei zzeiVar = (zzei) list;
            iZzB = 0;
            while (i10 < size) {
                iZzB += zzdn.zzB(zzeiVar.zze(i10));
                i10++;
            }
        } else {
            iZzB = 0;
            while (i10 < size) {
                iZzB += zzdn.zzB(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iZzB;
    }

    public static int zzb(int i10, List list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzdn.zzA(i10 << 3) + 4) * size;
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i10, List list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzdn.zzA(i10 << 3) + 8) * size;
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int iZzB;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzei) {
            zzei zzeiVar = (zzei) list;
            iZzB = 0;
            while (i10 < size) {
                iZzB += zzdn.zzB(zzeiVar.zze(i10));
                i10++;
            }
        } else {
            iZzB = 0;
            while (i10 < size) {
                iZzB += zzdn.zzB(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iZzB;
    }

    public static int zzg(List list) {
        int iZzB;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfb) {
            zzfb zzfbVar = (zzfb) list;
            iZzB = 0;
            while (i10 < size) {
                iZzB += zzdn.zzB(zzfbVar.zze(i10));
                i10++;
            }
        } else {
            iZzB = 0;
            while (i10 < size) {
                iZzB += zzdn.zzB(((Long) list.get(i10)).longValue());
                i10++;
            }
        }
        return iZzB;
    }

    public static int zzh(int i10, Object obj, zzge zzgeVar) {
        int i11 = i10 << 3;
        if (!(obj instanceof zzex)) {
            return zzdn.zzy((zzfm) obj, zzgeVar) + zzdn.zzA(i11);
        }
        int iZzA = zzdn.zzA(i11);
        int iZza = ((zzex) obj).zza();
        return P.a(iZza, iZza, iZzA);
    }

    public static int zzi(List list) {
        int iZzA;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzei) {
            zzei zzeiVar = (zzei) list;
            iZzA = 0;
            while (i10 < size) {
                int iZze = zzeiVar.zze(i10);
                iZzA += zzdn.zzA((iZze >> 31) ^ (iZze + iZze));
                i10++;
            }
        } else {
            iZzA = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iZzA += zzdn.zzA((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
        }
        return iZzA;
    }

    public static int zzj(List list) {
        int iZzB;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfb) {
            zzfb zzfbVar = (zzfb) list;
            iZzB = 0;
            while (i10 < size) {
                long jZze = zzfbVar.zze(i10);
                iZzB += zzdn.zzB((jZze >> 63) ^ (jZze + jZze));
                i10++;
            }
        } else {
            iZzB = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iZzB += zzdn.zzB((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
        }
        return iZzB;
    }

    public static int zzk(List list) {
        int iZzA;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzei) {
            zzei zzeiVar = (zzei) list;
            iZzA = 0;
            while (i10 < size) {
                iZzA += zzdn.zzA(zzeiVar.zze(i10));
                i10++;
            }
        } else {
            iZzA = 0;
            while (i10 < size) {
                iZzA += zzdn.zzA(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iZzA;
    }

    public static int zzl(List list) {
        int iZzB;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfb) {
            zzfb zzfbVar = (zzfb) list;
            iZzB = 0;
            while (i10 < size) {
                iZzB += zzdn.zzB(zzfbVar.zze(i10));
                i10++;
            }
        } else {
            iZzB = 0;
            while (i10 < size) {
                iZzB += zzdn.zzB(((Long) list.get(i10)).longValue());
                i10++;
            }
        }
        return iZzB;
    }

    public static zzgs zzm() {
        return zzb;
    }

    public static Object zzn(Object obj, int i10, int i11, Object obj2, zzgs zzgsVar) {
        Object obj3 = obj2;
        if (obj2 == null) {
            zzeh zzehVar = (zzeh) obj;
            zzgt zzgtVar = zzehVar.zzc;
            obj3 = zzgtVar;
            if (zzgtVar == zzgt.zzc()) {
                zzgt zzgtVarZzf = zzgt.zzf();
                zzehVar.zzc = zzgtVarZzf;
                obj3 = zzgtVarZzf;
            }
        }
        ((zzgt) obj3).zzj(i10 << 3, Long.valueOf(i11));
        return obj3;
    }

    public static void zzo(zzdt zzdtVar, Object obj, Object obj2) {
        zzdx zzdxVar = ((zzed) obj2).zzb;
        if (zzdxVar.zza.isEmpty()) {
            return;
        }
        ((zzed) obj).zzc().zzh(zzdxVar);
    }

    public static void zzp(zzgs zzgsVar, Object obj, Object obj2) {
        zzeh zzehVar = (zzeh) obj;
        zzgt zzgtVarZze = zzehVar.zzc;
        zzgt zzgtVar = ((zzeh) obj2).zzc;
        if (!zzgt.zzc().equals(zzgtVar)) {
            if (zzgt.zzc().equals(zzgtVarZze)) {
                zzgtVarZze = zzgt.zze(zzgtVarZze, zzgtVar);
            } else {
                zzgtVarZze.zzd(zzgtVar);
            }
        }
        zzehVar.zzc = zzgtVarZze;
    }

    public static void zzq(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzc(i10, list, z4);
    }

    public static void zzr(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzg(i10, list, z4);
    }

    public static void zzs(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzj(i10, list, z4);
    }

    public static void zzt(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzl(i10, list, z4);
    }

    public static void zzu(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzn(i10, list, z4);
    }

    public static void zzv(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzp(i10, list, z4);
    }

    public static void zzw(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzs(i10, list, z4);
    }

    public static void zzx(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzu(i10, list, z4);
    }

    public static void zzy(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzy(i10, list, z4);
    }

    public static void zzz(int i10, List list, zzhh zzhhVar, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhhVar.zzA(i10, list, z4);
    }
}
