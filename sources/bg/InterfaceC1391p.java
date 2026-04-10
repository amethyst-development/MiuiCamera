package bg;

import java.io.IOException;

/* JADX INFO: renamed from: bg.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC1391p extends InterfaceC1392q {

    /* JADX INFO: renamed from: bg.p$a */
    public interface a extends Cloneable, InterfaceC1392q {
        InterfaceC1391p build();

        a h(C1379d c1379d, C1381f c1381f) throws IOException;
    }

    void a(C1380e c1380e) throws IOException;

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();
}
