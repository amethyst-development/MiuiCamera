package xg;

/* JADX INFO: loaded from: classes6.dex */
public interface f {

    public static final class a {
        public static String a(f fVar, Mf.e eVar) {
            if (fVar.b(eVar)) {
                return null;
            }
            return fVar.getDescription();
        }
    }

    String a(Mf.e eVar);

    boolean b(Mf.e eVar);

    String getDescription();
}
