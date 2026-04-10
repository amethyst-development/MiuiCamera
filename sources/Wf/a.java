package Wf;

import Xe.C;
import Xe.m;
import Xe.u;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import rf.C3245c;
import rf.C3246d;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends Xf.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f9922f = new a(1, 0, 7);

    /* JADX INFO: renamed from: Wf.a$a, reason: collision with other inner class name */
    public static final class C0133a {
        public static a a(InputStream inputStream) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            C3246d c3246d = new C3246d(1, dataInputStream.readInt(), 1);
            ArrayList arrayList = new ArrayList(m.y(c3246d, 10));
            Iterator<Integer> it = c3246d.iterator();
            while (((C3245c) it).f27966c) {
                ((C) it).nextInt();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrR0 = u.r0(arrayList);
            return new a(Arrays.copyOf(iArrR0, iArrR0.length));
        }
    }

    static {
        new a(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        l.f(numbers, "numbers");
    }
}
