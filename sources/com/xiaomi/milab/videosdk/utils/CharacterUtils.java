package com.xiaomi.milab.videosdk.utils;

import A.C0542c0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CharacterUtils {
    public static List<CharacterDiffResult> diff(CharSequence charSequence, CharSequence charSequence2) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            char cCharAt = charSequence.charAt(i10);
            int i11 = 0;
            while (true) {
                if (i11 >= charSequence2.length()) {
                    break;
                }
                if (!hashSet.contains(Integer.valueOf(i11)) && cCharAt == charSequence2.charAt(i11)) {
                    hashSet.add(Integer.valueOf(i11));
                    CharacterDiffResult characterDiffResult = new CharacterDiffResult();
                    characterDiffResult.f19186c = cCharAt;
                    characterDiffResult.fromIndex = i10;
                    characterDiffResult.moveIndex = i11;
                    arrayList.add(characterDiffResult);
                    break;
                }
                i11++;
            }
        }
        return arrayList;
    }

    public static float getOffset(int i10, int i11, float f10, float f11, float f12, List<Float> list, List<Float> list2) {
        for (int i12 = 0; i12 < i11; i12++) {
            f11 += list.get(i12).floatValue();
        }
        for (int i13 = 0; i13 < i10; i13++) {
            f12 += list2.get(i13).floatValue();
        }
        return C0542c0.d(f11, f12, f10, f12);
    }

    public static int needMove(int i10, List<CharacterDiffResult> list) {
        for (CharacterDiffResult characterDiffResult : list) {
            if (characterDiffResult.fromIndex == i10) {
                return characterDiffResult.moveIndex;
            }
        }
        return -1;
    }

    public static boolean stayHere(int i10, List<CharacterDiffResult> list) {
        Iterator<CharacterDiffResult> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().moveIndex == i10) {
                return true;
            }
        }
        return false;
    }
}
