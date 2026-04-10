package oj;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.HashMap;
import org.apache.poi.openxml4j.opc.ContentTypes;
import org.jcodec.codecs.h264.mp4.AvcCBox;
import org.jcodec.containers.mp4.boxes.AliasBox;
import org.jcodec.containers.mp4.boxes.AudioSampleEntry;
import org.jcodec.containers.mp4.boxes.Box;
import org.jcodec.containers.mp4.boxes.ChannelBox;
import org.jcodec.containers.mp4.boxes.ChunkOffsets64Box;
import org.jcodec.containers.mp4.boxes.ChunkOffsetsBox;
import org.jcodec.containers.mp4.boxes.CleanApertureExtension;
import org.jcodec.containers.mp4.boxes.ClearApertureBox;
import org.jcodec.containers.mp4.boxes.ClipRegionBox;
import org.jcodec.containers.mp4.boxes.ColorExtension;
import org.jcodec.containers.mp4.boxes.CompositionOffsetsBox;
import org.jcodec.containers.mp4.boxes.DataInfoBox;
import org.jcodec.containers.mp4.boxes.DataRefBox;
import org.jcodec.containers.mp4.boxes.EditListBox;
import org.jcodec.containers.mp4.boxes.EncodedPixelBox;
import org.jcodec.containers.mp4.boxes.EndianBox;
import org.jcodec.containers.mp4.boxes.FielExtension;
import org.jcodec.containers.mp4.boxes.FileTypeBox;
import org.jcodec.containers.mp4.boxes.FormatBox;
import org.jcodec.containers.mp4.boxes.GamaExtension;
import org.jcodec.containers.mp4.boxes.GenericMediaInfoBox;
import org.jcodec.containers.mp4.boxes.HandlerBox;
import org.jcodec.containers.mp4.boxes.IListBox;
import org.jcodec.containers.mp4.boxes.KeysBox;
import org.jcodec.containers.mp4.boxes.LoadSettingsBox;
import org.jcodec.containers.mp4.boxes.MediaBox;
import org.jcodec.containers.mp4.boxes.MediaHeaderBox;
import org.jcodec.containers.mp4.boxes.MediaInfoBox;
import org.jcodec.containers.mp4.boxes.MetaBox;
import org.jcodec.containers.mp4.boxes.MovieBox;
import org.jcodec.containers.mp4.boxes.MovieExtendsBox;
import org.jcodec.containers.mp4.boxes.MovieExtendsHeaderBox;
import org.jcodec.containers.mp4.boxes.MovieFragmentBox;
import org.jcodec.containers.mp4.boxes.MovieFragmentHeaderBox;
import org.jcodec.containers.mp4.boxes.MovieHeaderBox;
import org.jcodec.containers.mp4.boxes.MsrtBox;
import org.jcodec.containers.mp4.boxes.MtagBox;
import org.jcodec.containers.mp4.boxes.NameBox;
import org.jcodec.containers.mp4.boxes.NodeBox;
import org.jcodec.containers.mp4.boxes.PartialSyncSamplesBox;
import org.jcodec.containers.mp4.boxes.PixelAspectExt;
import org.jcodec.containers.mp4.boxes.ProductionApertureBox;
import org.jcodec.containers.mp4.boxes.SampleDescriptionBox;
import org.jcodec.containers.mp4.boxes.SampleEntry;
import org.jcodec.containers.mp4.boxes.SampleSizesBox;
import org.jcodec.containers.mp4.boxes.SampleToChunkBox;
import org.jcodec.containers.mp4.boxes.SegmentIndexBox;
import org.jcodec.containers.mp4.boxes.SegmentTypeBox;
import org.jcodec.containers.mp4.boxes.SoundMediaHeaderBox;
import org.jcodec.containers.mp4.boxes.SyncSamplesBox;
import org.jcodec.containers.mp4.boxes.TimeToSampleBox;
import org.jcodec.containers.mp4.boxes.TimecodeMediaInfoBox;
import org.jcodec.containers.mp4.boxes.TimecodeSampleEntry;
import org.jcodec.containers.mp4.boxes.TrackExtendsBox;
import org.jcodec.containers.mp4.boxes.TrackFragmentBaseMediaDecodeTimeBox;
import org.jcodec.containers.mp4.boxes.TrackFragmentBox;
import org.jcodec.containers.mp4.boxes.TrackFragmentHeaderBox;
import org.jcodec.containers.mp4.boxes.TrackHeaderBox;
import org.jcodec.containers.mp4.boxes.TrakBox;
import org.jcodec.containers.mp4.boxes.TrunBox;
import org.jcodec.containers.mp4.boxes.UdtaBox;
import org.jcodec.containers.mp4.boxes.UrlBox;
import org.jcodec.containers.mp4.boxes.VideoMediaHeaderBox;
import org.jcodec.containers.mp4.boxes.VideoSampleEntry;
import org.jcodec.containers.mp4.boxes.WaveExtension;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements f {
    public static final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f27262c;
    public static final b d;
    public static final b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f27263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f27264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f27265h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A5.a f27266a;

    static {
        e eVar = new e(2);
        HashMap map = (HashMap) eVar.b;
        map.put(MovieExtendsBox.fourcc(), MovieExtendsBox.class);
        map.put(MovieExtendsHeaderBox.fourcc(), MovieExtendsHeaderBox.class);
        map.put(SegmentIndexBox.fourcc(), SegmentIndexBox.class);
        map.put(SegmentTypeBox.fourcc(), SegmentTypeBox.class);
        map.put(TrackExtendsBox.fourcc(), TrackExtendsBox.class);
        map.put(VideoMediaHeaderBox.fourcc(), VideoMediaHeaderBox.class);
        map.put(FileTypeBox.fourcc(), FileTypeBox.class);
        map.put(MovieBox.fourcc(), MovieBox.class);
        map.put(MovieHeaderBox.fourcc(), MovieHeaderBox.class);
        map.put(TrakBox.fourcc(), TrakBox.class);
        map.put(TrackHeaderBox.fourcc(), TrackHeaderBox.class);
        map.put("edts", NodeBox.class);
        map.put(EditListBox.fourcc(), EditListBox.class);
        map.put(MediaBox.fourcc(), MediaBox.class);
        map.put(MediaHeaderBox.fourcc(), MediaHeaderBox.class);
        map.put(MediaInfoBox.fourcc(), MediaInfoBox.class);
        map.put(HandlerBox.fourcc(), HandlerBox.class);
        map.put(DataInfoBox.fourcc(), DataInfoBox.class);
        map.put("stbl", NodeBox.class);
        map.put(SampleDescriptionBox.fourcc(), SampleDescriptionBox.class);
        map.put(TimeToSampleBox.fourcc(), TimeToSampleBox.class);
        map.put(SyncSamplesBox.STSS, SyncSamplesBox.class);
        map.put(PartialSyncSamplesBox.STPS, PartialSyncSamplesBox.class);
        map.put(SampleToChunkBox.fourcc(), SampleToChunkBox.class);
        map.put(SampleSizesBox.fourcc(), SampleSizesBox.class);
        map.put(ChunkOffsetsBox.fourcc(), ChunkOffsetsBox.class);
        map.put(UserMetadata.KEYDATA_FILENAME, KeysBox.class);
        map.put(IListBox.fourcc(), IListBox.class);
        map.put("mvex", NodeBox.class);
        map.put("moof", NodeBox.class);
        map.put("traf", NodeBox.class);
        map.put("mfra", NodeBox.class);
        map.put("skip", NodeBox.class);
        map.put(MetaBox.fourcc(), MetaBox.class);
        map.put(DataRefBox.fourcc(), DataRefBox.class);
        map.put("ipro", NodeBox.class);
        map.put("sinf", NodeBox.class);
        map.put(ChunkOffsets64Box.fourcc(), ChunkOffsets64Box.class);
        map.put(SoundMediaHeaderBox.fourcc(), SoundMediaHeaderBox.class);
        map.put("clip", NodeBox.class);
        map.put(ClipRegionBox.fourcc(), ClipRegionBox.class);
        map.put(LoadSettingsBox.fourcc(), LoadSettingsBox.class);
        map.put("tapt", NodeBox.class);
        map.put("gmhd", NodeBox.class);
        map.put("tmcd", Box.LeafBox.class);
        map.put("tref", NodeBox.class);
        map.put(ClearApertureBox.CLEF, ClearApertureBox.class);
        map.put(ProductionApertureBox.PROF, ProductionApertureBox.class);
        map.put(EncodedPixelBox.ENOF, EncodedPixelBox.class);
        map.put(GenericMediaInfoBox.fourcc(), GenericMediaInfoBox.class);
        map.put(TimecodeMediaInfoBox.fourcc(), TimecodeMediaInfoBox.class);
        map.put(UdtaBox.fourcc(), UdtaBox.class);
        map.put(CompositionOffsetsBox.fourcc(), CompositionOffsetsBox.class);
        map.put(NameBox.fourcc(), NameBox.class);
        map.put("mdta", Box.LeafBox.class);
        map.put(MovieFragmentHeaderBox.fourcc(), MovieFragmentHeaderBox.class);
        map.put(TrackFragmentHeaderBox.fourcc(), TrackFragmentHeaderBox.class);
        map.put(MovieFragmentBox.fourcc(), MovieFragmentBox.class);
        map.put(TrackFragmentBox.fourcc(), TrackFragmentBox.class);
        map.put(TrackFragmentBaseMediaDecodeTimeBox.fourcc(), TrackFragmentBaseMediaDecodeTimeBox.class);
        map.put(TrunBox.fourcc(), TrunBox.class);
        map.put(MsrtBox.fourcc(), MsrtBox.class);
        map.put(MtagBox.fourcc(), MtagBox.class);
        b = new b(eVar);
        a aVar = new a(2);
        HashMap map2 = (HashMap) aVar.b;
        map2.put(WaveExtension.fourcc(), WaveExtension.class);
        map2.put(ChannelBox.fourcc(), ChannelBox.class);
        map2.put("esds", Box.LeafBox.class);
        f27262c = new b(aVar);
        d dVar = new d(2);
        HashMap map3 = (HashMap) dVar.b;
        map3.put(UrlBox.fourcc(), UrlBox.class);
        map3.put(AliasBox.fourcc(), AliasBox.class);
        map3.put("cios", AliasBox.class);
        d = new b(dVar);
        h hVar = new h(2);
        ((HashMap) hVar.b).clear();
        hVar.f(VideoSampleEntry.class, "ap4h");
        hVar.f(VideoSampleEntry.class, "apch");
        hVar.f(VideoSampleEntry.class, "apcn");
        hVar.f(VideoSampleEntry.class, "apcs");
        hVar.f(VideoSampleEntry.class, "apco");
        hVar.f(VideoSampleEntry.class, "avc1");
        hVar.f(VideoSampleEntry.class, "cvid");
        hVar.f(VideoSampleEntry.class, ContentTypes.EXTENSION_JPG_2);
        hVar.f(VideoSampleEntry.class, "smc ");
        hVar.f(VideoSampleEntry.class, "rle ");
        hVar.f(VideoSampleEntry.class, "rpza");
        hVar.f(VideoSampleEntry.class, "kpcd");
        hVar.f(VideoSampleEntry.class, "png ");
        hVar.f(VideoSampleEntry.class, "mjpa");
        hVar.f(VideoSampleEntry.class, "mjpb");
        hVar.f(VideoSampleEntry.class, "SVQ1");
        hVar.f(VideoSampleEntry.class, "SVQ3");
        hVar.f(VideoSampleEntry.class, "mp4v");
        hVar.f(VideoSampleEntry.class, "dvc ");
        hVar.f(VideoSampleEntry.class, "dvcp");
        hVar.f(VideoSampleEntry.class, "gif ");
        hVar.f(VideoSampleEntry.class, "h263");
        hVar.f(VideoSampleEntry.class, "tiff");
        hVar.f(VideoSampleEntry.class, "raw ");
        hVar.f(VideoSampleEntry.class, "2vuY");
        hVar.f(VideoSampleEntry.class, "yuv2");
        hVar.f(VideoSampleEntry.class, "v308");
        hVar.f(VideoSampleEntry.class, "v408");
        hVar.f(VideoSampleEntry.class, "v216");
        hVar.f(VideoSampleEntry.class, "v410");
        hVar.f(VideoSampleEntry.class, "v210");
        hVar.f(VideoSampleEntry.class, "m2v1");
        hVar.f(VideoSampleEntry.class, "m1v1");
        hVar.f(VideoSampleEntry.class, "xd5b");
        hVar.f(VideoSampleEntry.class, "dv5n");
        hVar.f(VideoSampleEntry.class, "jp2h");
        hVar.f(VideoSampleEntry.class, "mjp2");
        hVar.f(AudioSampleEntry.class, "ac-3");
        hVar.f(AudioSampleEntry.class, "cac3");
        hVar.f(AudioSampleEntry.class, "ima4");
        hVar.f(AudioSampleEntry.class, "aac ");
        hVar.f(AudioSampleEntry.class, "celp");
        hVar.f(AudioSampleEntry.class, "hvxc");
        hVar.f(AudioSampleEntry.class, "twvq");
        hVar.f(AudioSampleEntry.class, ".mp1");
        hVar.f(AudioSampleEntry.class, ".mp2");
        hVar.f(AudioSampleEntry.class, "midi");
        hVar.f(AudioSampleEntry.class, "apvs");
        hVar.f(AudioSampleEntry.class, "alac");
        hVar.f(AudioSampleEntry.class, "aach");
        hVar.f(AudioSampleEntry.class, "aacl");
        hVar.f(AudioSampleEntry.class, "aace");
        hVar.f(AudioSampleEntry.class, "aacf");
        hVar.f(AudioSampleEntry.class, "aacp");
        hVar.f(AudioSampleEntry.class, "aacs");
        hVar.f(AudioSampleEntry.class, "samr");
        hVar.f(AudioSampleEntry.class, "AUDB");
        hVar.f(AudioSampleEntry.class, "ilbc");
        hVar.f(AudioSampleEntry.class, sj.a.d(new byte[]{109, 115, 0, 17}));
        hVar.f(AudioSampleEntry.class, sj.a.d(new byte[]{109, 115, 0, 49}));
        hVar.f(AudioSampleEntry.class, "aes3");
        hVar.f(AudioSampleEntry.class, "NONE");
        hVar.f(AudioSampleEntry.class, "raw ");
        hVar.f(AudioSampleEntry.class, "twos");
        hVar.f(AudioSampleEntry.class, "sowt");
        hVar.f(AudioSampleEntry.class, "MAC3 ");
        hVar.f(AudioSampleEntry.class, "MAC6 ");
        hVar.f(AudioSampleEntry.class, "ima4");
        hVar.f(AudioSampleEntry.class, "fl32");
        hVar.f(AudioSampleEntry.class, "fl64");
        hVar.f(AudioSampleEntry.class, "in24");
        hVar.f(AudioSampleEntry.class, "in32");
        hVar.f(AudioSampleEntry.class, "ulaw");
        hVar.f(AudioSampleEntry.class, "alaw");
        hVar.f(AudioSampleEntry.class, "dvca");
        hVar.f(AudioSampleEntry.class, "QDMC");
        hVar.f(AudioSampleEntry.class, "QDM2");
        hVar.f(AudioSampleEntry.class, "Qclp");
        hVar.f(AudioSampleEntry.class, ".mp3");
        hVar.f(AudioSampleEntry.class, "mp4a");
        hVar.f(AudioSampleEntry.class, "lpcm");
        hVar.f(TimecodeSampleEntry.class, "tmcd");
        hVar.f(TimecodeSampleEntry.class, "time");
        hVar.f(SampleEntry.class, "c608");
        hVar.f(SampleEntry.class, "c708");
        hVar.f(SampleEntry.class, "text");
        hVar.f(SampleEntry.class, "fdsc");
        e = new b(hVar);
        f27263f = new b(new j(2));
        k kVar = new k(2);
        HashMap map4 = (HashMap) kVar.b;
        map4.put(PixelAspectExt.fourcc(), PixelAspectExt.class);
        map4.put(AvcCBox.fourcc(), AvcCBox.class);
        map4.put(ColorExtension.fourcc(), ColorExtension.class);
        map4.put(GamaExtension.fourcc(), GamaExtension.class);
        map4.put(CleanApertureExtension.fourcc(), CleanApertureExtension.class);
        map4.put(FielExtension.fourcc(), FielExtension.class);
        f27264g = new b(kVar);
        l lVar = new l(2);
        HashMap map5 = (HashMap) lVar.b;
        map5.put(FormatBox.fourcc(), FormatBox.class);
        map5.put(EndianBox.fourcc(), EndianBox.class);
        f27265h = new b(lVar);
    }

    public b(A5.a aVar) {
        this.f27266a = aVar;
    }

    @Override // oj.f
    public final Box a(org.jcodec.containers.mp4.boxes.b bVar) {
        Class cls = (Class) ((HashMap) this.f27266a.b).get(bVar.f27322a);
        if (cls == null) {
            return new Box.LeafBox(bVar);
        }
        Box box = (Box) sj.a.c(cls, new Object[]{bVar});
        if (box instanceof NodeBox) {
            NodeBox nodeBox = (NodeBox) box;
            if (nodeBox instanceof SampleDescriptionBox) {
                nodeBox.setFactory(e);
            } else if (nodeBox instanceof VideoSampleEntry) {
                nodeBox.setFactory(f27264g);
            } else if (nodeBox instanceof AudioSampleEntry) {
                nodeBox.setFactory(f27262c);
            } else if (nodeBox instanceof TimecodeSampleEntry) {
                nodeBox.setFactory(f27263f);
            } else if (nodeBox instanceof DataRefBox) {
                nodeBox.setFactory(d);
            } else if (nodeBox instanceof WaveExtension) {
                nodeBox.setFactory(f27265h);
            } else {
                nodeBox.setFactory(this);
            }
        }
        return box;
    }
}
