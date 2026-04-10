package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.NetworkTypeObserver;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.primitives.UnsignedBytes;
import com.google.mlkit.common.MlKitException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import okio.Utf8;
import org.apache.poi.hslf.model.PPFont;
import org.apache.poi.hssf.record.PaletteRecord;
import org.apache.poi.hssf.record.UnknownRecord;
import org.apache.poi.ss.formula.ptg.Area3DPtg;
import org.apache.poi.ss.formula.ptg.AreaErrPtg;
import org.apache.poi.ss.formula.ptg.DeletedArea3DPtg;
import org.apache.poi.ss.formula.ptg.DeletedRef3DPtg;
import org.apache.poi.ss.formula.ptg.MemFuncPtg;
import org.apache.poi.ss.formula.ptg.Ref3DPtg;
import org.apache.poi.ss.formula.ptg.RefErrorPtg;
import org.apache.poi.ss.formula.ptg.RefNPtg;
import org.apache.poi.ss.formula.ptg.RefPtg;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {
    private static final int BYTES_TRANSFERRED_FOR_ESTIMATE = 524288;
    private static final int COUNTRY_GROUP_INDEX_2G = 1;
    private static final int COUNTRY_GROUP_INDEX_3G = 2;
    private static final int COUNTRY_GROUP_INDEX_4G = 3;
    private static final int COUNTRY_GROUP_INDEX_5G_NSA = 4;
    private static final int COUNTRY_GROUP_INDEX_5G_SA = 5;
    private static final int COUNTRY_GROUP_INDEX_WIFI = 0;
    public static final long DEFAULT_INITIAL_BITRATE_ESTIMATE = 1000000;
    public static final int DEFAULT_SLIDING_WINDOW_MAX_WEIGHT = 2000;
    private static final int ELAPSED_MILLIS_FOR_ESTIMATE = 2000;

    @Nullable
    private static DefaultBandwidthMeter singletonInstance;
    private long bitrateEstimate;
    private final Clock clock;
    private final BandwidthMeter.EventListener.EventDispatcher eventDispatcher;
    private final ImmutableMap<Integer, Long> initialBitrateEstimates;
    private long lastReportedBitrateEstimate;
    private int networkType;
    private int networkTypeOverride;
    private boolean networkTypeOverrideSet;
    private final boolean resetOnNetworkTypeChange;
    private long sampleBytesTransferred;
    private long sampleStartTimeMs;
    private final SlidingPercentile slidingPercentile;
    private int streamCount;
    private long totalBytesTransferred;
    private long totalElapsedTimeMs;
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = ImmutableList.of(4800000L, 3100000L, 2100000L, 1500000L, 800000L);
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = ImmutableList.of(1500000L, 1000000L, 730000L, 440000L, 170000L);
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = ImmutableList.of(2200000L, 1400000L, 1100000L, 910000L, 620000L);
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = ImmutableList.of(3000000L, 1900000L, 1400000L, 1000000L, 660000L);
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA = ImmutableList.of(6000000L, 4100000L, 3200000L, 1800000L, 1000000L);
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_SA = ImmutableList.of(2800000L, 2400000L, 1600000L, 1100000L, 950000L);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int[] getInitialBitrateCountryGroupAssignment(String str) {
        byte b = 0;
        str.getClass();
        switch (str.hashCode()) {
            case 2083:
                if (!str.equals("AD")) {
                    b = -1;
                }
                break;
            case 2084:
                b = !str.equals("AE") ? (byte) -1 : (byte) 1;
                break;
            case 2085:
                b = !str.equals("AF") ? (byte) -1 : (byte) 2;
                break;
            case 2086:
                b = !str.equals("AG") ? (byte) -1 : (byte) 3;
                break;
            case 2088:
                b = !str.equals("AI") ? (byte) -1 : (byte) 4;
                break;
            case 2091:
                b = !str.equals("AL") ? (byte) -1 : (byte) 5;
                break;
            case 2092:
                b = !str.equals("AM") ? (byte) -1 : (byte) 6;
                break;
            case 2094:
                b = !str.equals("AO") ? (byte) -1 : (byte) 7;
                break;
            case 2096:
                b = !str.equals("AQ") ? (byte) -1 : (byte) 8;
                break;
            case 2097:
                b = !str.equals("AR") ? (byte) -1 : (byte) 9;
                break;
            case 2098:
                b = !str.equals("AS") ? (byte) -1 : (byte) 10;
                break;
            case 2099:
                b = !str.equals("AT") ? (byte) -1 : (byte) 11;
                break;
            case 2100:
                b = !str.equals("AU") ? (byte) -1 : (byte) 12;
                break;
            case 2102:
                b = !str.equals("AW") ? (byte) -1 : (byte) 13;
                break;
            case 2103:
                b = !str.equals("AX") ? (byte) -1 : (byte) 14;
                break;
            case 2105:
                b = !str.equals("AZ") ? (byte) -1 : (byte) 15;
                break;
            case 2111:
                b = !str.equals("BA") ? (byte) -1 : (byte) 16;
                break;
            case 2112:
                b = !str.equals("BB") ? (byte) -1 : (byte) 17;
                break;
            case 2114:
                b = !str.equals("BD") ? (byte) -1 : (byte) 18;
                break;
            case 2115:
                b = !str.equals("BE") ? (byte) -1 : (byte) 19;
                break;
            case 2116:
                b = !str.equals("BF") ? (byte) -1 : (byte) 20;
                break;
            case 2117:
                b = !str.equals("BG") ? (byte) -1 : (byte) 21;
                break;
            case 2118:
                b = !str.equals("BH") ? (byte) -1 : (byte) 22;
                break;
            case 2119:
                b = !str.equals("BI") ? (byte) -1 : (byte) 23;
                break;
            case 2120:
                b = !str.equals("BJ") ? (byte) -1 : (byte) 24;
                break;
            case 2122:
                b = !str.equals("BL") ? (byte) -1 : (byte) 25;
                break;
            case 2123:
                b = !str.equals("BM") ? (byte) -1 : Ascii.SUB;
                break;
            case 2124:
                b = !str.equals("BN") ? (byte) -1 : Ascii.ESC;
                break;
            case 2125:
                b = !str.equals("BO") ? (byte) -1 : Ascii.FS;
                break;
            case 2127:
                b = !str.equals("BQ") ? (byte) -1 : (byte) 29;
                break;
            case 2129:
                b = !str.equals("BS") ? (byte) -1 : (byte) 30;
                break;
            case 2130:
                b = !str.equals("BT") ? (byte) -1 : (byte) 31;
                break;
            case 2133:
                b = !str.equals("BW") ? (byte) -1 : (byte) 32;
                break;
            case 2135:
                b = !str.equals("BY") ? (byte) -1 : (byte) 33;
                break;
            case 2136:
                b = !str.equals("BZ") ? (byte) -1 : (byte) 34;
                break;
            case 2142:
                b = !str.equals("CA") ? (byte) -1 : (byte) 35;
                break;
            case 2145:
                b = !str.equals("CD") ? (byte) -1 : RefPtg.sid;
                break;
            case 2147:
                b = !str.equals("CF") ? (byte) -1 : (byte) 37;
                break;
            case 2148:
                b = !str.equals("CG") ? (byte) -1 : (byte) 38;
                break;
            case 2149:
                b = !str.equals("CH") ? (byte) -1 : (byte) 39;
                break;
            case 2150:
                b = !str.equals("CI") ? (byte) -1 : (byte) 40;
                break;
            case 2152:
                b = !str.equals("CK") ? (byte) -1 : MemFuncPtg.sid;
                break;
            case 2153:
                b = !str.equals("CL") ? (byte) -1 : RefErrorPtg.sid;
                break;
            case 2154:
                b = !str.equals("CM") ? (byte) -1 : AreaErrPtg.sid;
                break;
            case 2155:
                b = !str.equals("CN") ? (byte) -1 : RefNPtg.sid;
                break;
            case 2156:
                b = !str.equals("CO") ? (byte) -1 : (byte) 45;
                break;
            case 2159:
                b = !str.equals("CR") ? (byte) -1 : (byte) 46;
                break;
            case 2162:
                b = !str.equals("CU") ? (byte) -1 : (byte) 47;
                break;
            case 2163:
                b = !str.equals("CV") ? (byte) -1 : PPFont.FF_MODERN;
                break;
            case 2164:
                b = !str.equals("CW") ? (byte) -1 : (byte) 49;
                break;
            case 2165:
                b = !str.equals("CX") ? (byte) -1 : (byte) 50;
                break;
            case 2166:
                b = !str.equals("CY") ? (byte) -1 : (byte) 51;
                break;
            case 2167:
                b = !str.equals("CZ") ? (byte) -1 : (byte) 52;
                break;
            case 2177:
                b = !str.equals("DE") ? (byte) -1 : (byte) 53;
                break;
            case 2182:
                b = !str.equals("DJ") ? (byte) -1 : (byte) 54;
                break;
            case 2183:
                b = !str.equals("DK") ? (byte) -1 : (byte) 55;
                break;
            case 2185:
                b = !str.equals("DM") ? (byte) -1 : PaletteRecord.STANDARD_PALETTE_SIZE;
                break;
            case 2187:
                b = !str.equals("DO") ? (byte) -1 : (byte) 57;
                break;
            case 2198:
                b = !str.equals("DZ") ? (byte) -1 : Ref3DPtg.sid;
                break;
            case 2206:
                b = !str.equals("EC") ? (byte) -1 : Area3DPtg.sid;
                break;
            case 2208:
                b = !str.equals("EE") ? (byte) -1 : DeletedRef3DPtg.sid;
                break;
            case 2210:
                b = !str.equals("EG") ? (byte) -1 : DeletedArea3DPtg.sid;
                break;
            case 2221:
                b = !str.equals("ER") ? (byte) -1 : (byte) 62;
                break;
            case 2222:
                b = !str.equals("ES") ? (byte) -1 : Utf8.REPLACEMENT_BYTE;
                break;
            case 2223:
                b = !str.equals("ET") ? (byte) -1 : (byte) 64;
                break;
            case 2243:
                b = !str.equals("FI") ? (byte) -1 : (byte) 65;
                break;
            case 2244:
                b = !str.equals("FJ") ? (byte) -1 : (byte) 66;
                break;
            case 2245:
                b = !str.equals("FK") ? (byte) -1 : (byte) 67;
                break;
            case 2247:
                b = !str.equals("FM") ? (byte) -1 : (byte) 68;
                break;
            case 2249:
                b = !str.equals("FO") ? (byte) -1 : (byte) 69;
                break;
            case 2252:
                b = !str.equals("FR") ? (byte) -1 : (byte) 70;
                break;
            case 2266:
                b = !str.equals("GA") ? (byte) -1 : (byte) 71;
                break;
            case 2267:
                b = !str.equals("GB") ? (byte) -1 : (byte) 72;
                break;
            case 2269:
                b = !str.equals("GD") ? (byte) -1 : (byte) 73;
                break;
            case 2270:
                b = !str.equals("GE") ? (byte) -1 : (byte) 74;
                break;
            case 2271:
                b = !str.equals("GF") ? (byte) -1 : (byte) 75;
                break;
            case 2272:
                b = !str.equals("GG") ? (byte) -1 : (byte) 76;
                break;
            case 2273:
                b = !str.equals("GH") ? (byte) -1 : (byte) 77;
                break;
            case 2274:
                b = !str.equals("GI") ? (byte) -1 : (byte) 78;
                break;
            case 2277:
                b = !str.equals("GL") ? (byte) -1 : (byte) 79;
                break;
            case 2278:
                b = !str.equals("GM") ? (byte) -1 : PPFont.FF_DECORATIVE;
                break;
            case 2279:
                b = !str.equals("GN") ? (byte) -1 : (byte) 81;
                break;
            case 2281:
                b = !str.equals("GP") ? (byte) -1 : (byte) 82;
                break;
            case 2282:
                b = !str.equals("GQ") ? (byte) -1 : (byte) 83;
                break;
            case 2283:
                b = !str.equals("GR") ? (byte) -1 : (byte) 84;
                break;
            case 2285:
                b = !str.equals("GT") ? (byte) -1 : (byte) 85;
                break;
            case 2286:
                b = !str.equals("GU") ? (byte) -1 : (byte) 86;
                break;
            case 2288:
                b = !str.equals("GW") ? (byte) -1 : (byte) 87;
                break;
            case 2290:
                b = !str.equals("GY") ? (byte) -1 : (byte) 88;
                break;
            case 2307:
                b = !str.equals("HK") ? (byte) -1 : (byte) 89;
                break;
            case 2314:
                b = !str.equals("HR") ? (byte) -1 : (byte) 90;
                break;
            case 2316:
                b = !str.equals("HT") ? (byte) -1 : (byte) 91;
                break;
            case 2317:
                b = !str.equals("HU") ? (byte) -1 : (byte) 92;
                break;
            case 2331:
                b = !str.equals("ID") ? (byte) -1 : (byte) 93;
                break;
            case 2332:
                b = !str.equals("IE") ? (byte) -1 : (byte) 94;
                break;
            case 2339:
                b = !str.equals("IL") ? (byte) -1 : (byte) 95;
                break;
            case 2340:
                b = !str.equals("IM") ? (byte) -1 : (byte) 96;
                break;
            case 2341:
                b = !str.equals("IN") ? (byte) -1 : (byte) 97;
                break;
            case 2342:
                b = !str.equals("IO") ? (byte) -1 : (byte) 98;
                break;
            case 2344:
                b = !str.equals("IQ") ? (byte) -1 : (byte) 99;
                break;
            case 2345:
                b = !str.equals("IR") ? (byte) -1 : (byte) 100;
                break;
            case 2346:
                b = !str.equals("IS") ? (byte) -1 : (byte) 101;
                break;
            case 2347:
                b = !str.equals("IT") ? (byte) -1 : (byte) 102;
                break;
            case 2363:
                b = !str.equals("JE") ? (byte) -1 : (byte) 103;
                break;
            case 2371:
                b = !str.equals("JM") ? (byte) -1 : (byte) 104;
                break;
            case 2373:
                b = !str.equals("JO") ? (byte) -1 : (byte) 105;
                break;
            case 2374:
                b = !str.equals("JP") ? (byte) -1 : (byte) 106;
                break;
            case 2394:
                b = !str.equals("KE") ? (byte) -1 : (byte) 107;
                break;
            case 2396:
                b = !str.equals("KG") ? (byte) -1 : (byte) 108;
                break;
            case 2397:
                b = !str.equals("KH") ? (byte) -1 : (byte) 109;
                break;
            case 2398:
                b = !str.equals("KI") ? (byte) -1 : (byte) 110;
                break;
            case 2402:
                b = !str.equals("KM") ? (byte) -1 : (byte) 111;
                break;
            case 2403:
                b = !str.equals("KN") ? (byte) -1 : (byte) 112;
                break;
            case 2405:
                b = !str.equals("KP") ? (byte) -1 : (byte) 113;
                break;
            case 2407:
                b = !str.equals("KR") ? (byte) -1 : (byte) 114;
                break;
            case 2412:
                b = !str.equals("KW") ? (byte) -1 : (byte) 115;
                break;
            case 2414:
                b = !str.equals("KY") ? (byte) -1 : (byte) 116;
                break;
            case 2415:
                b = !str.equals("KZ") ? (byte) -1 : (byte) 117;
                break;
            case 2421:
                b = !str.equals("LA") ? (byte) -1 : (byte) 118;
                break;
            case 2422:
                b = !str.equals("LB") ? (byte) -1 : (byte) 119;
                break;
            case 2423:
                b = !str.equals("LC") ? (byte) -1 : (byte) 120;
                break;
            case 2429:
                b = !str.equals("LI") ? (byte) -1 : (byte) 121;
                break;
            case 2431:
                b = !str.equals("LK") ? (byte) -1 : (byte) 122;
                break;
            case 2438:
                b = !str.equals("LR") ? (byte) -1 : (byte) 123;
                break;
            case 2439:
                b = !str.equals("LS") ? (byte) -1 : (byte) 124;
                break;
            case 2440:
                b = !str.equals("LT") ? (byte) -1 : (byte) 125;
                break;
            case 2441:
                b = !str.equals("LU") ? (byte) -1 : (byte) 126;
                break;
            case 2442:
                b = !str.equals("LV") ? (byte) -1 : Ascii.DEL;
                break;
            case 2445:
                b = !str.equals("LY") ? (byte) -1 : UnsignedBytes.MAX_POWER_OF_TWO;
                break;
            case 2452:
                b = !str.equals("MA") ? (byte) -1 : (byte) 129;
                break;
            case 2454:
                b = !str.equals("MC") ? (byte) -1 : (byte) 130;
                break;
            case 2455:
                b = !str.equals("MD") ? (byte) -1 : (byte) 131;
                break;
            case 2456:
                b = !str.equals("ME") ? (byte) -1 : (byte) 132;
                break;
            case 2457:
                b = !str.equals("MF") ? (byte) -1 : (byte) 133;
                break;
            case 2458:
                b = !str.equals("MG") ? (byte) -1 : (byte) 134;
                break;
            case 2459:
                b = !str.equals("MH") ? (byte) -1 : (byte) 135;
                break;
            case 2462:
                b = !str.equals("MK") ? (byte) -1 : (byte) 136;
                break;
            case 2463:
                b = !str.equals("ML") ? (byte) -1 : (byte) 137;
                break;
            case 2464:
                b = !str.equals("MM") ? (byte) -1 : (byte) 138;
                break;
            case 2465:
                b = !str.equals("MN") ? (byte) -1 : (byte) 139;
                break;
            case 2466:
                b = !str.equals("MO") ? (byte) -1 : (byte) 140;
                break;
            case 2467:
                b = !str.equals("MP") ? (byte) -1 : (byte) 141;
                break;
            case 2468:
                b = !str.equals("MQ") ? (byte) -1 : (byte) 142;
                break;
            case 2469:
                b = !str.equals("MR") ? (byte) -1 : (byte) 143;
                break;
            case 2470:
                b = !str.equals("MS") ? (byte) -1 : (byte) 144;
                break;
            case 2471:
                b = !str.equals("MT") ? (byte) -1 : (byte) 145;
                break;
            case 2472:
                b = !str.equals("MU") ? (byte) -1 : (byte) 146;
                break;
            case 2473:
                b = !str.equals("MV") ? (byte) -1 : (byte) 147;
                break;
            case 2474:
                b = !str.equals("MW") ? (byte) -1 : (byte) 148;
                break;
            case 2475:
                b = !str.equals("MX") ? (byte) -1 : (byte) 149;
                break;
            case 2476:
                b = !str.equals("MY") ? (byte) -1 : (byte) 150;
                break;
            case 2477:
                b = !str.equals("MZ") ? (byte) -1 : (byte) 151;
                break;
            case 2483:
                b = !str.equals("NA") ? (byte) -1 : (byte) 152;
                break;
            case 2485:
                b = !str.equals("NC") ? (byte) -1 : (byte) 153;
                break;
            case 2487:
                b = !str.equals("NE") ? (byte) -1 : (byte) 154;
                break;
            case 2489:
                b = !str.equals("NG") ? (byte) -1 : (byte) 155;
                break;
            case 2491:
                b = !str.equals("NI") ? (byte) -1 : (byte) 156;
                break;
            case 2494:
                b = !str.equals("NL") ? (byte) -1 : (byte) 157;
                break;
            case 2497:
                b = !str.equals("NO") ? (byte) -1 : (byte) 158;
                break;
            case 2498:
                b = !str.equals("NP") ? (byte) -1 : (byte) 159;
                break;
            case DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS /* 2500 */:
                b = !str.equals("NR") ? (byte) -1 : (byte) 160;
                break;
            case 2503:
                b = !str.equals("NU") ? (byte) -1 : (byte) 161;
                break;
            case 2508:
                b = !str.equals("NZ") ? (byte) -1 : (byte) 162;
                break;
            case 2526:
                b = !str.equals("OM") ? (byte) -1 : (byte) 163;
                break;
            case 2545:
                b = !str.equals("PA") ? (byte) -1 : (byte) 164;
                break;
            case 2549:
                b = !str.equals("PE") ? (byte) -1 : (byte) 165;
                break;
            case 2550:
                b = !str.equals("PF") ? (byte) -1 : (byte) 166;
                break;
            case 2551:
                b = !str.equals("PG") ? (byte) -1 : (byte) 167;
                break;
            case 2552:
                b = !str.equals("PH") ? (byte) -1 : (byte) 168;
                break;
            case 2555:
                b = !str.equals("PK") ? (byte) -1 : (byte) 169;
                break;
            case 2556:
                b = !str.equals("PL") ? (byte) -1 : (byte) 170;
                break;
            case 2557:
                b = !str.equals("PM") ? (byte) -1 : (byte) 171;
                break;
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_MONO_I420 /* 2562 */:
                b = !str.equals("PR") ? (byte) -1 : (byte) 172;
                break;
            case 2563:
                b = !str.equals("PS") ? (byte) -1 : (byte) 173;
                break;
            case 2564:
                b = !str.equals("PT") ? (byte) -1 : (byte) 174;
                break;
            case 2567:
                b = !str.equals("PW") ? (byte) -1 : (byte) 175;
                break;
            case 2576:
                b = !str.equals("QA") ? (byte) -1 : (byte) 176;
                break;
            case 2611:
                b = !str.equals("RE") ? (byte) -1 : (byte) 177;
                break;
            case 2621:
                b = !str.equals("RO") ? (byte) -1 : (byte) 178;
                break;
            case 2625:
                b = !str.equals("RS") ? (byte) -1 : (byte) 179;
                break;
            case 2627:
                b = !str.equals("RU") ? (byte) -1 : (byte) 180;
                break;
            case 2629:
                b = !str.equals("RW") ? (byte) -1 : (byte) 181;
                break;
            case 2638:
                b = !str.equals("SA") ? (byte) -1 : (byte) 182;
                break;
            case 2639:
                b = !str.equals("SB") ? (byte) -1 : (byte) 183;
                break;
            case 2640:
                b = !str.equals("SC") ? (byte) -1 : (byte) 184;
                break;
            case 2641:
                b = !str.equals("SD") ? (byte) -1 : (byte) 185;
                break;
            case 2642:
                b = !str.equals("SE") ? (byte) -1 : (byte) 186;
                break;
            case 2644:
                b = !str.equals("SG") ? (byte) -1 : (byte) 187;
                break;
            case 2645:
                b = !str.equals("SH") ? (byte) -1 : (byte) 188;
                break;
            case 2646:
                b = !str.equals("SI") ? (byte) -1 : (byte) 189;
                break;
            case 2648:
                b = !str.equals("SK") ? (byte) -1 : (byte) 190;
                break;
            case 2649:
                b = !str.equals("SL") ? (byte) -1 : (byte) 191;
                break;
            case 2650:
                b = !str.equals("SM") ? (byte) -1 : (byte) 192;
                break;
            case 2651:
                b = !str.equals("SN") ? (byte) -1 : (byte) 193;
                break;
            case 2652:
                b = !str.equals("SO") ? (byte) -1 : (byte) 194;
                break;
            case 2655:
                b = !str.equals("SR") ? (byte) -1 : (byte) 195;
                break;
            case 2656:
                b = !str.equals("SS") ? (byte) -1 : (byte) 196;
                break;
            case 2657:
                b = !str.equals("ST") ? (byte) -1 : (byte) 197;
                break;
            case 2659:
                b = !str.equals("SV") ? (byte) -1 : (byte) 198;
                break;
            case 2661:
                b = !str.equals("SX") ? (byte) -1 : (byte) 199;
                break;
            case 2662:
                b = !str.equals("SY") ? (byte) -1 : (byte) 200;
                break;
            case 2663:
                b = !str.equals("SZ") ? (byte) -1 : (byte) 201;
                break;
            case 2671:
                b = !str.equals("TC") ? (byte) -1 : (byte) 202;
                break;
            case 2672:
                b = !str.equals("TD") ? (byte) -1 : (byte) 203;
                break;
            case 2675:
                b = !str.equals("TG") ? (byte) -1 : (byte) 204;
                break;
            case 2676:
                b = !str.equals("TH") ? (byte) -1 : (byte) 205;
                break;
            case 2678:
                b = !str.equals("TJ") ? (byte) -1 : (byte) 206;
                break;
            case 2679:
                b = !str.equals("TK") ? (byte) -1 : (byte) 207;
                break;
            case 2680:
                b = !str.equals("TL") ? (byte) -1 : (byte) 208;
                break;
            case 2681:
                b = !str.equals("TM") ? (byte) -1 : (byte) 209;
                break;
            case 2682:
                b = !str.equals("TN") ? (byte) -1 : (byte) 210;
                break;
            case 2683:
                b = !str.equals("TO") ? (byte) -1 : (byte) 211;
                break;
            case 2686:
                b = !str.equals("TR") ? (byte) -1 : (byte) 212;
                break;
            case 2688:
                b = !str.equals("TT") ? (byte) -1 : (byte) 213;
                break;
            case 2690:
                b = !str.equals("TV") ? (byte) -1 : (byte) 214;
                break;
            case 2691:
                b = !str.equals("TW") ? (byte) -1 : (byte) 215;
                break;
            case 2694:
                b = !str.equals("TZ") ? (byte) -1 : (byte) 216;
                break;
            case 2700:
                b = !str.equals("UA") ? (byte) -1 : (byte) 217;
                break;
            case 2706:
                b = !str.equals("UG") ? (byte) -1 : (byte) 218;
                break;
            case 2718:
                b = !str.equals("US") ? (byte) -1 : (byte) 219;
                break;
            case 2724:
                b = !str.equals("UY") ? (byte) -1 : (byte) 220;
                break;
            case 2725:
                b = !str.equals("UZ") ? (byte) -1 : (byte) 221;
                break;
            case 2731:
                b = !str.equals("VA") ? (byte) -1 : (byte) 222;
                break;
            case 2733:
                b = !str.equals("VC") ? (byte) -1 : (byte) 223;
                break;
            case 2735:
                b = !str.equals("VE") ? (byte) -1 : (byte) 224;
                break;
            case 2737:
                b = !str.equals("VG") ? (byte) -1 : (byte) 225;
                break;
            case 2739:
                b = !str.equals("VI") ? (byte) -1 : (byte) 226;
                break;
            case 2744:
                b = !str.equals("VN") ? (byte) -1 : (byte) 227;
                break;
            case 2751:
                b = !str.equals("VU") ? (byte) -1 : (byte) 228;
                break;
            case 2767:
                b = !str.equals("WF") ? (byte) -1 : (byte) 229;
                break;
            case 2780:
                b = !str.equals("WS") ? (byte) -1 : (byte) 230;
                break;
            case 2803:
                b = !str.equals("XK") ? (byte) -1 : (byte) 231;
                break;
            case 2828:
                b = !str.equals("YE") ? (byte) -1 : (byte) 232;
                break;
            case 2843:
                b = !str.equals("YT") ? (byte) -1 : (byte) 233;
                break;
            case 2855:
                b = !str.equals("ZA") ? (byte) -1 : (byte) 234;
                break;
            case 2867:
                b = !str.equals("ZM") ? (byte) -1 : (byte) 235;
                break;
            case 2877:
                b = !str.equals("ZW") ? (byte) -1 : (byte) 236;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 26:
            case 29:
            case 73:
            case 79:
            case 112:
            case 116:
            case 120:
            case 223:
                return new int[]{1, 2, 0, 0, 2, 2};
            case 1:
                return new int[]{1, 4, 4, 4, 4, 0};
            case 2:
            case 80:
                return new int[]{4, 3, 3, 4, 2, 2};
            case 3:
                return new int[]{2, 4, 1, 2, 2, 2};
            case 4:
                return new int[]{0, 2, 0, 3, 2, 2};
            case 5:
            case 231:
                return new int[]{1, 1, 1, 1, 2, 2};
            case 6:
                return new int[]{2, 3, 2, 3, 2, 2};
            case 7:
                return new int[]{4, 4, 3, 2, 2, 2};
            case 8:
            case 62:
            case 188:
                return new int[]{4, 2, 2, 2, 2, 2};
            case 9:
            case 108:
            case 210:
            case 220:
                return new int[]{2, 1, 1, 1, 2, 2};
            case 10:
                return new int[]{2, 2, 3, 3, 2, 2};
            case 11:
                return new int[]{1, 0, 1, 1, 0, 0};
            case 12:
                return new int[]{0, 1, 1, 1, 2, 0};
            case 13:
                return new int[]{1, 3, 4, 4, 2, 2};
            case 14:
            case 121:
            case 144:
            case 171:
            case 192:
                return new int[]{0, 2, 2, 2, 2, 2};
            case 15:
            case 75:
            case 128:
            case 169:
            case 194:
            case 211:
                return new int[]{3, 2, 3, 3, 2, 2};
            case 16:
                return new int[]{1, 2, 1, 1, 2, 2};
            case 17:
            case 56:
            case 69:
            case 78:
                return new int[]{0, 2, 0, 0, 2, 2};
            case 18:
                return new int[]{2, 1, 3, 3, 2, 2};
            case 19:
                return new int[]{0, 1, 4, 4, 3, 2};
            case 20:
                return new int[]{4, 3, 4, 3, 2, 2};
            case 21:
            case 145:
            case 190:
                return new int[]{0, 0, 0, 0, 1, 2};
            case 22:
                return new int[]{1, 2, 1, 3, 4, 2};
            case 23:
            case 91:
            case 111:
            case 134:
            case 154:
            case 185:
            case 203:
            case 224:
            case 232:
                return new int[]{4, 4, 4, 4, 2, 2};
            case 24:
                return new int[]{4, 4, 3, 3, 2, 2};
            case 25:
            case 50:
            case 222:
                return new int[]{1, 2, 2, 2, 2, 2};
            case 27:
            case 49:
                return new int[]{2, 2, 0, 0, 2, 2};
            case 28:
                return new int[]{1, 2, 3, 2, 2, 2};
            case 30:
                return new int[]{4, 4, 2, 2, 2, 2};
            case 31:
                return new int[]{3, 1, 3, 2, 2, 2};
            case 32:
                return new int[]{3, 2, 1, 0, 2, 2};
            case 33:
                return new int[]{0, 1, 2, 3, 2, 2};
            case 34:
                return new int[]{2, 4, 2, 1, 2, 2};
            case 35:
                return new int[]{0, 2, 2, 2, 3, 2};
            case 36:
                return new int[]{4, 2, 3, 2, 2, 2};
            case 37:
            case 110:
                return new int[]{4, 2, 4, 2, 2, 2};
            case 38:
            case 61:
            case 87:
                return new int[]{3, 4, 3, 3, 2, 2};
            case 39:
                return new int[]{0, 0, 0, 1, 0, 2};
            case 40:
            case 58:
            case 123:
                return new int[]{3, 4, 4, 4, 2, 2};
            case 41:
            case 166:
                return new int[]{2, 2, 2, 1, 2, 2};
            case 42:
            case 95:
                return new int[]{1, 2, 2, 2, 3, 2};
            case 43:
                return new int[]{3, 3, 3, 3, 2, 2};
            case 44:
                return new int[]{2, 0, 1, 1, 3, 2};
            case 45:
                return new int[]{2, 3, 4, 3, 2, 2};
            case 46:
                return new int[]{2, 3, 4, 4, 2, 2};
            case 47:
            case 54:
            case 200:
            case 206:
            case 208:
                return new int[]{4, 3, 4, 4, 2, 2};
            case 48:
                return new int[]{2, 1, 0, 0, 2, 2};
            case 51:
            case 115:
                return new int[]{1, 0, 0, 0, 0, 2};
            case 52:
            case 158:
                return new int[]{0, 0, 2, 0, 1, 2};
            case 53:
                return new int[]{0, 1, 2, 2, 2, 3};
            case 55:
                return new int[]{0, 0, 3, 2, 0, 2};
            case 57:
                return new int[]{3, 4, 4, 4, 4, 2};
            case 59:
                return new int[]{2, 3, 2, 1, 2, 2};
            case 60:
            case 101:
            case 127:
            case 174:
            case 186:
            case 215:
                return new int[]{0, 0, 0, 0, 0, 2};
            case 63:
            case 94:
                return new int[]{0, 1, 1, 1, 2, 2};
            case 64:
                return new int[]{4, 3, 3, 1, 2, 2};
            case 65:
                return new int[]{0, 0, 0, 3, 0, 2};
            case 66:
                return new int[]{3, 1, 2, 2, 2, 2};
            case 67:
            case 107:
            case 113:
                return new int[]{3, 2, 2, 2, 2, 2};
            case 68:
                return new int[]{4, 2, 4, 1, 2, 2};
            case 70:
                return new int[]{1, 2, 3, 1, 0, 2};
            case 71:
            case 204:
                return new int[]{3, 4, 1, 0, 2, 2};
            case 72:
                return new int[]{0, 0, 1, 1, 1, 1};
            case 74:
                return new int[]{1, 1, 1, 2, 2, 2};
            case 76:
            case 226:
                return new int[]{0, 2, 0, 1, 2, 2};
            case 77:
            case 152:
            case 228:
                return new int[]{3, 3, 3, 2, 2, 2};
            case 81:
                return new int[]{4, 3, 4, 2, 2, 2};
            case 82:
            case 142:
                return new int[]{2, 1, 2, 3, 2, 2};
            case 83:
                return new int[]{4, 2, 1, 4, 2, 2};
            case 84:
            case 90:
            case 189:
                return new int[]{1, 0, 0, 0, 1, 2};
            case 85:
                return new int[]{2, 3, 2, 2, 2, 2};
            case 86:
            case 165:
                return new int[]{1, 2, 4, 4, 4, 2};
            case 88:
                return new int[]{3, 2, 2, 1, 2, 2};
            case 89:
                return new int[]{0, 1, 2, 3, 2, 0};
            case 92:
                return new int[]{0, 0, 0, 1, 3, 2};
            case 93:
                return new int[]{3, 1, 2, 2, 3, 2};
            case 96:
            case 217:
                return new int[]{0, 2, 1, 1, 2, 2};
            case 97:
                return new int[]{1, 1, 3, 2, 3, 3};
            case 98:
            case 135:
            case 214:
            case 229:
                return new int[]{4, 2, 2, 4, 2, 2};
            case 99:
                return new int[]{3, 2, 2, 3, 2, 2};
            case 100:
                return new int[]{3, 0, 1, 1, 4, 1};
            case 102:
                return new int[]{0, 0, 0, 1, 1, 2};
            case 103:
            case UnknownRecord.BITMAP_00E9 /* 233 */:
                return new int[]{4, 2, 2, 3, 2, 2};
            case 104:
                return new int[]{2, 4, 3, 2, 2, 2};
            case 105:
                return new int[]{2, 1, 1, 2, 2, 2};
            case 106:
                return new int[]{0, 1, 1, 2, 2, 4};
            case 109:
                return new int[]{2, 1, 4, 2, 2, 2};
            case 114:
                return new int[]{0, 1, 1, 3, 4, 4};
            case 117:
                return new int[]{2, 1, 2, 2, 2, 2};
            case 118:
                return new int[]{1, 2, 1, 3, 2, 2};
            case 119:
                return new int[]{3, 3, 2, 4, 2, 2};
            case 122:
                return new int[]{3, 1, 3, 3, 4, 2};
            case 124:
                return new int[]{3, 3, 2, 2, 2, 2};
            case 125:
                return new int[]{0, 0, 0, 0, 2, 2};
            case 126:
                return new int[]{1, 0, 3, 2, 1, 4};
            case 129:
                return new int[]{3, 3, 1, 1, 2, 2};
            case 130:
                return new int[]{0, 2, 2, 0, 2, 2};
            case 131:
            case 179:
                return new int[]{1, 0, 0, 0, 2, 2};
            case 132:
                return new int[]{2, 0, 0, 1, 2, 2};
            case 133:
            case 177:
                return new int[]{1, 2, 1, 2, 2, 2};
            case 136:
                return new int[]{1, 0, 0, 1, 3, 2};
            case 137:
            case 167:
                return new int[]{4, 3, 3, 2, 2, 2};
            case 138:
                return new int[]{2, 4, 2, 3, 2, 2};
            case 139:
                return new int[]{2, 0, 1, 2, 2, 2};
            case 140:
            case 141:
                return new int[]{0, 2, 4, 4, 2, 2};
            case 143:
            case 236:
                return new int[]{4, 2, 4, 4, 2, 2};
            case 146:
                return new int[]{3, 1, 1, 2, 2, 2};
            case 147:
                return new int[]{3, 4, 1, 4, 2, 2};
            case 148:
                return new int[]{4, 2, 3, 3, 2, 2};
            case 149:
                return new int[]{2, 4, 3, 4, 2, 2};
            case 150:
                return new int[]{1, 0, 3, 1, 3, 2};
            case 151:
                return new int[]{3, 1, 2, 1, 2, 2};
            case 153:
                return new int[]{3, 3, 4, 4, 2, 2};
            case 155:
                return new int[]{3, 4, 2, 1, 2, 2};
            case 156:
            case 164:
            case 198:
                return new int[]{2, 3, 3, 3, 2, 2};
            case 157:
                return new int[]{0, 2, 2, 3, 0, 3};
            case 159:
                return new int[]{2, 2, 4, 3, 2, 2};
            case 160:
            case 161:
                return new int[]{4, 2, 2, 1, 2, 2};
            case 162:
            case 170:
                return new int[]{1, 1, 2, 2, 4, 2};
            case 163:
                return new int[]{2, 3, 1, 3, 4, 2};
            case 168:
                return new int[]{2, 1, 3, 3, 3, 0};
            case 172:
                return new int[]{2, 0, 2, 1, 2, 1};
            case 173:
                return new int[]{3, 4, 1, 2, 2, 2};
            case 175:
                return new int[]{2, 2, 4, 1, 2, 2};
            case 176:
                return new int[]{2, 4, 4, 4, 4, 2};
            case 178:
                return new int[]{0, 0, 1, 2, 1, 2};
            case 180:
                return new int[]{1, 0, 0, 0, 4, 3};
            case 181:
                return new int[]{3, 4, 2, 0, 2, 2};
            case 182:
                return new int[]{3, 1, 1, 1, 2, 2};
            case 183:
                return new int[]{4, 2, 4, 3, 2, 2};
            case 184:
            case 209:
                return new int[]{4, 2, 1, 1, 2, 2};
            case 187:
                return new int[]{1, 1, 2, 2, 2, 1};
            case 191:
            case 218:
                return new int[]{3, 3, 4, 3, 2, 2};
            case 193:
                return new int[]{4, 4, 4, 3, 2, 2};
            case 195:
                return new int[]{2, 4, 3, 0, 2, 2};
            case 196:
                return new int[]{4, 3, 2, 3, 2, 2};
            case 197:
                return new int[]{2, 2, 1, 2, 2, 2};
            case 199:
            case 202:
                return new int[]{1, 2, 1, 0, 2, 2};
            case 201:
                return new int[]{3, 3, 3, 4, 2, 2};
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                return new int[]{0, 2, 2, 3, 3, 4};
            case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                return new int[]{2, 2, 2, 4, 2, 2};
            case 212:
                return new int[]{1, 1, 0, 0, 2, 2};
            case 213:
                return new int[]{1, 4, 1, 3, 2, 2};
            case 216:
                return new int[]{3, 4, 3, 2, 2, 2};
            case 219:
                return new int[]{1, 0, 2, 2, 3, 1};
            case 221:
                return new int[]{2, 2, 3, 4, 2, 2};
            case 225:
                return new int[]{2, 2, 1, 1, 2, 2};
            case 227:
                return new int[]{0, 3, 3, 4, 2, 2};
            case 230:
                return new int[]{3, 1, 3, 1, 2, 2};
            case 234:
                return new int[]{3, 2, 2, 1, 1, 2};
            case 235:
                return new int[]{3, 3, 4, 2, 2, 2};
            default:
                return new int[]{2, 2, 2, 2, 2, 2};
        }
    }

    private long getInitialBitrateEstimateForNetworkType(int i10) {
        Long l8 = this.initialBitrateEstimates.get(Integer.valueOf(i10));
        if (l8 == null) {
            l8 = this.initialBitrateEstimates.get(0);
        }
        if (l8 == null) {
            l8 = 1000000L;
        }
        return l8.longValue();
    }

    public static synchronized DefaultBandwidthMeter getSingletonInstance(Context context) {
        try {
            if (singletonInstance == null) {
                singletonInstance = new Builder(context).build();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return singletonInstance;
    }

    private static boolean isTransferAtFullNetworkSpeed(DataSpec dataSpec, boolean z4) {
        return z4 && !dataSpec.isFlagSet(8);
    }

    private void maybeNotifyBandwidthSample(int i10, long j10, long j11) {
        if (i10 == 0 && j10 == 0 && j11 == this.lastReportedBitrateEstimate) {
            return;
        }
        this.lastReportedBitrateEstimate = j11;
        this.eventDispatcher.bandwidthSample(i10, j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onNetworkTypeChanged(int i10) {
        int i11 = this.networkType;
        if (i11 == 0 || this.resetOnNetworkTypeChange) {
            if (this.networkTypeOverrideSet) {
                i10 = this.networkTypeOverride;
            }
            if (i11 == i10) {
                return;
            }
            this.networkType = i10;
            if (i10 != 1 && i10 != 0 && i10 != 8) {
                this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(i10);
                long jElapsedRealtime = this.clock.elapsedRealtime();
                maybeNotifyBandwidthSample(this.streamCount > 0 ? (int) (jElapsedRealtime - this.sampleStartTimeMs) : 0, this.sampleBytesTransferred, this.bitrateEstimate);
                this.sampleStartTimeMs = jElapsedRealtime;
                this.sampleBytesTransferred = 0L;
                this.totalBytesTransferred = 0L;
                this.totalElapsedTimeMs = 0L;
                this.slidingPercentile.reset();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void addEventListener(Handler handler, BandwidthMeter.EventListener eventListener) {
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(eventListener);
        this.eventDispatcher.addListener(handler, eventListener);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
        return this.bitrateEstimate;
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public TransferListener getTransferListener() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onBytesTransferred(DataSource dataSource, DataSpec dataSpec, boolean z4, int i10) {
        if (isTransferAtFullNetworkSpeed(dataSpec, z4)) {
            this.sampleBytesTransferred += (long) i10;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferEnd(DataSource dataSource, DataSpec dataSpec, boolean z4) {
        try {
            if (isTransferAtFullNetworkSpeed(dataSpec, z4)) {
                Assertions.checkState(this.streamCount > 0);
                long jElapsedRealtime = this.clock.elapsedRealtime();
                int i10 = (int) (jElapsedRealtime - this.sampleStartTimeMs);
                this.totalElapsedTimeMs += (long) i10;
                long j10 = this.totalBytesTransferred;
                long j11 = this.sampleBytesTransferred;
                this.totalBytesTransferred = j10 + j11;
                if (i10 > 0) {
                    this.slidingPercentile.addSample((int) Math.sqrt(j11), (j11 * 8000.0f) / i10);
                    if (this.totalElapsedTimeMs >= 2000 || this.totalBytesTransferred >= 524288) {
                        this.bitrateEstimate = (long) this.slidingPercentile.getPercentile(0.5f);
                    }
                    maybeNotifyBandwidthSample(i10, this.sampleBytesTransferred, this.bitrateEstimate);
                    this.sampleStartTimeMs = jElapsedRealtime;
                    this.sampleBytesTransferred = 0L;
                }
                this.streamCount--;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferInitializing(DataSource dataSource, DataSpec dataSpec, boolean z4) {
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferStart(DataSource dataSource, DataSpec dataSpec, boolean z4) {
        try {
            if (isTransferAtFullNetworkSpeed(dataSpec, z4)) {
                if (this.streamCount == 0) {
                    this.sampleStartTimeMs = this.clock.elapsedRealtime();
                }
                this.streamCount++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void removeEventListener(BandwidthMeter.EventListener eventListener) {
        this.eventDispatcher.removeListener(eventListener);
    }

    public synchronized void setNetworkTypeOverride(int i10) {
        this.networkTypeOverride = i10;
        this.networkTypeOverrideSet = true;
        onNetworkTypeChanged(i10);
    }

    public static final class Builder {
        private Clock clock;

        @Nullable
        private final Context context;
        private Map<Integer, Long> initialBitrateEstimates;
        private boolean resetOnNetworkTypeChange;
        private int slidingWindowMaxWeight;

        public Builder(Context context) {
            this.context = context == null ? null : context.getApplicationContext();
            this.initialBitrateEstimates = getInitialBitrateEstimatesForCountry(Util.getCountryCode(context));
            this.slidingWindowMaxWeight = 2000;
            this.clock = Clock.DEFAULT;
            this.resetOnNetworkTypeChange = true;
        }

        private static Map<Integer, Long> getInitialBitrateEstimatesForCountry(String str) {
            int[] initialBitrateCountryGroupAssignment = DefaultBandwidthMeter.getInitialBitrateCountryGroupAssignment(str);
            HashMap map = new HashMap(8);
            map.put(0, 1000000L);
            ImmutableList<Long> immutableList = DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI;
            map.put(2, immutableList.get(initialBitrateCountryGroupAssignment[0]));
            map.put(3, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G.get(initialBitrateCountryGroupAssignment[1]));
            map.put(4, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G.get(initialBitrateCountryGroupAssignment[2]));
            map.put(5, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G.get(initialBitrateCountryGroupAssignment[3]));
            map.put(10, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA.get(initialBitrateCountryGroupAssignment[4]));
            map.put(9, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_SA.get(initialBitrateCountryGroupAssignment[5]));
            map.put(7, immutableList.get(initialBitrateCountryGroupAssignment[0]));
            return map;
        }

        public DefaultBandwidthMeter build() {
            return new DefaultBandwidthMeter(this.context, this.initialBitrateEstimates, this.slidingWindowMaxWeight, this.clock, this.resetOnNetworkTypeChange);
        }

        public Builder setClock(Clock clock) {
            this.clock = clock;
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Builder setInitialBitrateEstimate(long j10) {
            Iterator<Integer> it = this.initialBitrateEstimates.keySet().iterator();
            while (it.hasNext()) {
                setInitialBitrateEstimate(it.next().intValue(), j10);
            }
            return this;
        }

        public Builder setResetOnNetworkTypeChange(boolean z4) {
            this.resetOnNetworkTypeChange = z4;
            return this;
        }

        public Builder setSlidingWindowMaxWeight(int i10) {
            this.slidingWindowMaxWeight = i10;
            return this;
        }

        public Builder setInitialBitrateEstimate(int i10, long j10) {
            this.initialBitrateEstimates.put(Integer.valueOf(i10), Long.valueOf(j10));
            return this;
        }

        public Builder setInitialBitrateEstimate(String str) {
            this.initialBitrateEstimates = getInitialBitrateEstimatesForCountry(Ascii.toUpperCase(str));
            return this;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Deprecated
    public DefaultBandwidthMeter() {
        this(null, ImmutableMap.of(), 2000, Clock.DEFAULT, false);
    }

    private DefaultBandwidthMeter(@Nullable Context context, Map<Integer, Long> map, int i10, Clock clock, boolean z4) {
        this.initialBitrateEstimates = ImmutableMap.copyOf((Map) map);
        this.eventDispatcher = new BandwidthMeter.EventListener.EventDispatcher();
        this.slidingPercentile = new SlidingPercentile(i10);
        this.clock = clock;
        this.resetOnNetworkTypeChange = z4;
        if (context != null) {
            NetworkTypeObserver networkTypeObserver = NetworkTypeObserver.getInstance(context);
            int networkType = networkTypeObserver.getNetworkType();
            this.networkType = networkType;
            this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(networkType);
            networkTypeObserver.register(new NetworkTypeObserver.Listener() { // from class: com.google.android.exoplayer2.upstream.b
                @Override // com.google.android.exoplayer2.util.NetworkTypeObserver.Listener
                public final void onNetworkTypeChanged(int i11) {
                    this.f17780a.onNetworkTypeChanged(i11);
                }
            });
            return;
        }
        this.networkType = 0;
        this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(0);
    }
}
