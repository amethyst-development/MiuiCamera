package androidx.datastore.preferences.core;

import hf.C2712j;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import okio.Path;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lokio/Path;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class PreferenceDataStoreFactory$create$delegate$1 extends Lambda implements InterfaceC2906a<Path> {
    final /* synthetic */ InterfaceC2906a<File> $produceFile;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.a<? extends java.io.File> */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PreferenceDataStoreFactory$create$delegate$1(InterfaceC2906a<? extends File> interfaceC2906a) {
        super(0);
        this.$produceFile = interfaceC2906a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
    @Override // lf.InterfaceC2906a
    public final Path invoke() {
        File fileInvoke = this.$produceFile.invoke();
        if (C2712j.J(fileInvoke).equals(PreferencesSerializer.fileExtension)) {
            Path.Companion companion = Path.INSTANCE;
            File absoluteFile = fileInvoke.getAbsoluteFile();
            l.e(absoluteFile, "file.absoluteFile");
            return Path.Companion.get$default(companion, absoluteFile, false, 1, (Object) null);
        }
        throw new IllegalStateException(("File extension for file: " + fileInvoke + " does not match required extension for Preferences file: preferences_pb").toString());
    }
}
