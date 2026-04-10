package oj;

import java.io.IOException;
import java.util.ArrayList;
import org.jcodec.containers.mp4.boxes.Box;
import org.jcodec.containers.mp4.boxes.MovieBox;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f27267a;
        public final org.jcodec.containers.mp4.boxes.b b;

        public a(org.jcodec.containers.mp4.boxes.b bVar, long j10) {
            this.b = bVar;
            this.f27267a = j10;
        }

        public final Box a(mj.a aVar) throws IOException {
            org.jcodec.containers.mp4.boxes.b bVar = this.b;
            aVar.a(bVar.c() + this.f27267a);
            return c.a(mj.b.b(aVar, (int) bVar.b()), bVar, oj.b.b);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MovieBox f27268a;
    }

    public static a a(String str, mj.a aVar, long j10, long j11) throws IOException {
        aVar.a(j10);
        long j12 = j10;
        while (j12 < aVar.f26658a.size() && j12 < j10 + j11) {
            aVar.a(j12);
            org.jcodec.containers.mp4.boxes.b bVarD = org.jcodec.containers.mp4.boxes.b.d(mj.b.b(aVar, 16));
            if (bVarD == null) {
                return null;
            }
            if (str.equals(bVarD.f27322a)) {
                return new a(bVarD, j12);
            }
            j12 += bVarD.b;
        }
        return null;
    }

    public static ArrayList b(mj.a aVar) throws IOException {
        long j10 = 0;
        aVar.a(0L);
        ArrayList arrayList = new ArrayList();
        while (j10 < aVar.f26658a.size()) {
            aVar.a(j10);
            org.jcodec.containers.mp4.boxes.b bVarD = org.jcodec.containers.mp4.boxes.b.d(mj.b.b(aVar, 16));
            if (bVarD == null) {
                break;
            }
            arrayList.add(new a(bVarD, j10));
            j10 += bVarD.b;
        }
        return arrayList;
    }

    public static b c(mj.a aVar) throws IOException {
        for (a aVar2 : b(aVar)) {
            if ("ftyp".equals(aVar2.b.f27322a)) {
            } else if ("moov".equals(aVar2.b.f27322a)) {
                MovieBox movieBox = (MovieBox) aVar2.a(aVar);
                b bVar = new b();
                bVar.f27268a = movieBox;
                return bVar;
            }
        }
        return null;
    }
}
