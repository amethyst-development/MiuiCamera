package com.google.firebase.util;

import A.C0644w3;
import Xe.C;
import Xe.m;
import Xe.u;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import pf.AbstractC3159c;
import rf.C3245c;
import rf.C3246d;
import rf.C3247e;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0006\u001a\u00020\u00038\u0002X\u0082T¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lpf/c;", "", SessionDescription.ATTR_LENGTH, "", "nextAlphanumericString", "(Lpf/c;I)Ljava/lang/String;", "ALPHANUMERIC_ALPHABET", "Ljava/lang/String;", "getALPHANUMERIC_ALPHABET$annotations", "()V", "com.google.firebase-firebase-common"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RandomUtilKt {
    private static final String ALPHANUMERIC_ALPHABET = "23456789abcdefghjkmnpqrstvwxyz";

    private static /* synthetic */ void getALPHANUMERIC_ALPHABET$annotations() {
    }

    public static final String nextAlphanumericString(AbstractC3159c abstractC3159c, int i10) {
        l.f(abstractC3159c, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C0644w3.i("invalid length: ", i10).toString());
        }
        C3246d c3246dV = C3247e.v(0, i10);
        ArrayList arrayList = new ArrayList(m.y(c3246dV, 10));
        Iterator<Integer> it = c3246dV.iterator();
        while (((C3245c) it).f27966c) {
            ((C) it).nextInt();
            arrayList.add(Character.valueOf(ALPHANUMERIC_ALPHABET.charAt(abstractC3159c.c(30))));
        }
        return u.a0(arrayList, "", null, null, null, 62);
    }
}
