package sb;

import A.C0644w3;
import A3.H2;
import K2.j;
import android.content.SharedPreferences;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.common.Scopes;
import com.xiaomi.camera.rcs.service.RemoteControlService;
import com.xiaomi.onetrack.api.al;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.BindException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nb.C3033e;
import nb.h;
import net.majorkernelpanic.streaming.Session;
import net.majorkernelpanic.streaming.SessionBuilder;
import net.majorkernelpanic.streaming.hw.EncoderDebugger;
import net.majorkernelpanic.streaming.mp4.MP4Config;
import net.majorkernelpanic.streaming.rtsp.UriParser;
import net.majorkernelpanic.streaming.video.VideoQuality;
import net.majorkernelpanic.streaming.video.VideoStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tb.C3377a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: renamed from: sb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3325a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f28309l = C3377a.a("StreamingServer");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final VideoQuality f28310m = new VideoQuality(1, 720, 1280, 30, 500000);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final boolean f28311n = Wb.f.c("camera.streaming.svc", true);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final boolean f28312o = Wb.f.c("camera.streaming.sac", false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28314c;
    public final boolean d;
    public c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RemoteControlService f28315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VideoQuality f28316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaCodec f28317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Surface f28318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HandlerThread f28319j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f28313a = new HashMap(4);
    public final LinkedList<e> b = new LinkedList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0401a f28320k = new C0401a();

    /* JADX INFO: renamed from: sb.a$a, reason: collision with other inner class name */
    public class C0401a extends MediaCodec.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MP4Config f28321a;
        public final HashSet b = new HashSet(4);

        public C0401a() {
        }

        public final void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            synchronized (C3325a.this.f28313a) {
                this.b.clear();
                this.b.addAll(C3325a.this.f28313a.values());
            }
            for (Session session : this.b) {
                try {
                    VideoStream videoTrack = session.getVideoTrack();
                    if (videoTrack == null || !videoTrack.isSharedMediaCodecMode()) {
                        Log.println(3, C3325a.f28309l, "dispatchMediaCodecBuffer: stream not shared: " + session);
                    } else {
                        videoTrack.queueBuffer(byteBuffer, bufferInfo);
                    }
                } catch (InterruptedIOException unused) {
                    Log.println(3, C3325a.f28309l, "Failed to dispatch codec output buffer to " + session);
                }
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) {
        }

        @Override // android.media.MediaCodec.Callback
        public final void onInputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10) {
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10, @NonNull MediaCodec.BufferInfo bufferInfo) {
            synchronized (C3325a.this) {
                if (C3325a.this.f28317h == null) {
                    return;
                }
                try {
                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i10);
                    if (outputBuffer != null) {
                        a(outputBuffer, bufferInfo);
                    }
                } finally {
                    mediaCodec.releaseOutputBuffer(i10, false);
                }
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull MediaFormat mediaFormat) {
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-0");
            int iCapacity = byteBuffer.capacity() - 4;
            byte[] bArr = new byte[iCapacity];
            byteBuffer.position(4);
            byteBuffer.get(bArr, 0, iCapacity);
            ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("csd-1");
            int iCapacity2 = byteBuffer2.capacity() - 4;
            byte[] bArr2 = new byte[iCapacity2];
            byteBuffer2.position(4);
            byteBuffer2.get(bArr2, 0, iCapacity2);
            this.f28321a = new MP4Config(bArr, bArr2, (byte[]) null);
            Log.println(3, C3325a.f28309l, "SPS: " + this.f28321a.getB64SPS() + ", PPS: " + this.f28321a.getB64PPS());
        }
    }

    /* JADX INFO: renamed from: sb.a$b */
    public static class b {
        public static final Pattern e = Pattern.compile("(\\w+) (\\S+) RTSP", 2);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Pattern f28323f = Pattern.compile("(\\S+):(.+)", 2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f28324a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public HashMap<String, String> f28325c;
        public String d;

        public static b a(BufferedReader bufferedReader) throws IllegalStateException, IOException {
            String line;
            int i10;
            b bVar = new b();
            bVar.f28325c = new HashMap<>();
            bVar.d = "";
            String str = C3325a.f28309l;
            Log.println(3, str, "-----------------------------------------------");
            String line2 = bufferedReader.readLine();
            if (line2 == null) {
                Log.println(3, str, "parseRequest: read null from input: method");
                throw new SocketException("Empty request, Client disconnected");
            }
            Log.println(3, str, "parseRequest: header E");
            Matcher matcher = e.matcher(line2);
            matcher.find();
            bVar.f28324a = matcher.group(1);
            bVar.b = matcher.group(2);
            while (true) {
                line = bufferedReader.readLine();
                if (line == null || line.length() <= 3) {
                    break;
                }
                Matcher matcher2 = f28323f.matcher(line);
                matcher2.find();
                bVar.f28325c.put(matcher2.group(1).toLowerCase(Locale.US), matcher2.group(2));
            }
            if (line == null) {
                Log.println(3, C3325a.f28309l, "parseRequest: read null from input: header");
                throw new SocketException("Empty header: Client disconnected");
            }
            String str2 = C3325a.f28309l;
            Log.println(3, str2, "parseRequest: header X");
            try {
                int i11 = Integer.parseInt(bVar.f28325c.getOrDefault("content-length", SessionDescription.SUPPORTED_SDP_VERSION).replace(" ", ""));
                String strReplace = bVar.f28325c.getOrDefault("content-type", "null").replace(" ", "");
                if (i11 > 0 && strReplace.equalsIgnoreCase("application/json")) {
                    Log.println(3, str2, "parseRequest: body E");
                    char[] cArr = new char[i11];
                    if (i11 > 0) {
                        int i12 = i11;
                        while (i12 > 0) {
                            int i13 = bufferedReader.read(cArr, i11 - i12, i12);
                            if (i13 < 0) {
                                break;
                            }
                            i12 -= i13;
                        }
                        i10 = i11 - i12;
                    } else {
                        i10 = 0;
                    }
                    if (i10 == i11) {
                        bVar.d = new String(cArr);
                    } else {
                        bVar.d = "content.truncated";
                    }
                    String str3 = C3325a.f28309l;
                    Log.println(3, str3, bVar.d + InternalFrame.ID);
                    Log.println(3, str3, "parseRequest: body X");
                }
            } catch (Exception e2) {
                C3377a.c(C3325a.f28309l, "Error parsing message body", e2);
            }
            C3377a.b(C3325a.f28309l, bVar.f28324a + " ->  origin: " + C3377a.d(bVar.b));
            return bVar;
        }
    }

    /* JADX INFO: renamed from: sb.a$c */
    public class c extends Thread implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedList f28326a = new LinkedList();
        public volatile boolean b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ServerSocket f28327c;

        public c() throws IOException {
            try {
                this.f28327c = new ServerSocket(C3325a.this.f28314c);
                start();
                Log.println(3, C3325a.f28309l, "ServerSocket created");
            } catch (BindException e) {
                C3377a.c(C3325a.f28309l, "Port already in use !", e);
                C3325a.this.e(1);
                throw e;
            }
        }

        public final void a() {
            boolean z4;
            if (isAlive()) {
                synchronized (this) {
                    z4 = false;
                    while (isAlive() && !this.b) {
                        try {
                            wait();
                        } catch (InterruptedException e) {
                            C3377a.b(C3325a.f28309l, "waitUntilReady() interrupted: " + e);
                            z4 = true;
                        }
                    }
                }
                if (z4) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            synchronized (this) {
                String str = "rtsp://" + pb.b.a() + ":" + this.f28327c.getLocalPort();
                Log.println(4, C3325a.f28309l, "Server started: " + C3377a.d(str));
                this.b = true;
                notifyAll();
            }
            this.f28326a.clear();
            while (!Thread.interrupted()) {
                try {
                    f fVar = C3325a.this.new f(this.f28327c.accept());
                    fVar.start();
                    this.f28326a.add(fVar);
                } catch (SocketException unused) {
                } catch (IOException e) {
                    C3377a.b(C3325a.f28309l, "Server listening failed: " + e);
                }
            }
            for (f fVar2 : this.f28326a) {
                try {
                    Log.println(3, C3325a.f28309l, "Say bye to " + C3377a.d(fVar2.e));
                    f.a(fVar2);
                } catch (IOException e2) {
                    C3377a.e(3, C3325a.f28309l, "'BYE' message was not sent properly", e2);
                }
            }
            this.f28326a.clear();
            Log.println(4, C3325a.f28309l, "Server stopped");
        }
    }

    /* JADX INFO: renamed from: sb.a$e */
    public interface e {
        void a(int i10, Bundle bundle);

        void b(int i10, Bundle bundle);
    }

    /* JADX INFO: renamed from: sb.a$f */
    public class f extends Thread implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f28330a;
        public final Socket b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final OutputStream f28331c;
        public final BufferedReader d;
        public Session e;

        public f(Socket socket) throws IOException {
            String hostAddress = socket.getInetAddress().getHostAddress();
            this.f28330a = C3377a.a("Session(" + C3377a.d(hostAddress) + ")");
            this.b = socket;
            socket.setSoTimeout(5000);
            this.d = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.f28331c = socket.getOutputStream();
            Session session = new Session();
            this.e = session;
            session.setDestination(hostAddress);
            C3377a.b(C3325a.f28309l, "New client created: " + C3377a.d(hostAddress));
        }

        public static void a(f fVar) {
            synchronized (fVar) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(TtmlNode.ATTR_ID, 0);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put("BYE");
                    jSONObject.put(al.f19774N, jSONArray);
                } catch (JSONException unused) {
                }
                String str = jSONObject + "\r\n";
                fVar.f28331c.write(("RTSP/1.0 200 OK\r\nServer: RCSS\r\nContent-Length: " + str.length() + "\r\nContent-Type: application/json\r\n\r\n" + str).getBytes());
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:133:0x04e4  */
        /* JADX WARN: Removed duplicated region for block: B:170:0x05d2  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0278  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final d b(b bVar) throws Exception {
            int i10;
            d dVar;
            d dVar2;
            String string;
            int iOptInt;
            String strOptString;
            JSONArray jSONArrayOptJSONArray;
            byte b;
            String str;
            int iOptInt2;
            int iF;
            int iF2;
            int iOptInt3;
            int i11;
            int i12;
            boolean z4;
            d dVar3 = new d(bVar);
            synchronized (C3325a.this.f28313a) {
                try {
                    Log.println(3, this.f28330a, "Current active clients:");
                    Iterator it = C3325a.this.f28313a.entrySet().iterator();
                    i10 = 0;
                    while (it.hasNext()) {
                        Session session = (Session) ((Map.Entry) it.next()).getValue();
                        Log.println(3, this.f28330a, "> Client: " + C3377a.d(session));
                        if (!this.e.getDestination().equals(session.getDestination())) {
                            i10++;
                        }
                    }
                } finally {
                }
            }
            if (i10 >= 4) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(TtmlNode.ATTR_ID, 0);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put("maximum connections reached");
                    jSONArray.put(i10);
                    jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, jSONArray);
                } catch (JSONException unused) {
                }
                dVar3.f28329c = "Content-Type: application/json\r\n";
                dVar3.b = jSONObject + "\r\n";
                dVar3.f28328a = "400 Bad Request";
                return dVar3;
            }
            bVar.f28325c.get("authorization");
            String str2 = C3325a.f28309l;
            C3325a.this.getClass();
            if (bVar.f28324a.equalsIgnoreCase("DESCRIBE")) {
                C3325a c3325a = C3325a.this;
                String str3 = bVar.b;
                Socket socket = this.b;
                c3325a.getClass();
                Session session2 = UriParser.parse(str3);
                session2.setOrigin(socket.getLocalAddress().getHostAddress());
                if (session2.getDestination() == null) {
                    session2.setDestination(socket.getInetAddress().getHostAddress());
                }
                this.e = session2;
                Log.println(3, this.f28330a, "New session created: " + C3377a.d(this.e));
                synchronized (C3325a.this.f28313a) {
                    C3325a.this.f28313a.put(this.e.getDestination(), this.e);
                }
                this.e.syncConfigure();
                String sessionDescription = this.e.getSessionDescription();
                dVar3.f28329c = "Content-Base: " + this.b.getLocalAddress().getHostAddress() + ":" + this.b.getLocalPort() + "/\r\nContent-Type: application/sdp\r\n";
                dVar3.b = sessionDescription;
                dVar3.f28328a = "200 OK";
            } else if (bVar.f28324a.equalsIgnoreCase("OPTIONS")) {
                dVar3.f28329c = "Public: DESCRIBE,SETUP,TEARDOWN,PLAY,PAUSE,SET_PARAMETER,GET_PARAMETER\r\n";
                dVar3.f28328a = "200 OK";
            } else if (bVar.f28324a.equalsIgnoreCase("SETUP")) {
                Matcher matcher = Pattern.compile("trackID=(\\w+)", 2).matcher(bVar.b);
                if (!matcher.find()) {
                    dVar3.f28328a = "400 Bad Request";
                    return dVar3;
                }
                int i13 = Integer.parseInt(matcher.group(1));
                if (!this.e.trackExists(i13)) {
                    dVar3.f28328a = "404 Not Found";
                    return dVar3;
                }
                Matcher matcher2 = Pattern.compile("client_port=(\\d+)(?:-(\\d+))?", 2).matcher(bVar.f28325c.get(NotificationCompat.CATEGORY_TRANSPORT));
                if (matcher2.find()) {
                    i11 = Integer.parseInt(matcher2.group(1));
                    i12 = matcher2.group(2) == null ? i11 + 1 : Integer.parseInt(matcher2.group(2));
                } else {
                    int[] destinationPorts = this.e.getTrack(i13).getDestinationPorts();
                    i11 = destinationPorts[0];
                    i12 = destinationPorts[1];
                }
                int ssrc = this.e.getTrack(i13).getSSRC();
                int[] localPorts = this.e.getTrack(i13).getLocalPorts();
                String destination = this.e.getDestination();
                this.e.getTrack(i13).setDestinationPorts(i11, i12);
                boolean zIsStreaming = this.e.isStreaming();
                Log.println(3, this.f28330a, "SETUP -> before: " + zIsStreaming);
                synchronized (C3325a.this) {
                    if (i13 == 1) {
                        try {
                            if (C3325a.f28311n) {
                                C3325a c3325a2 = C3325a.this;
                                if (c3325a2.f28317h == null) {
                                    Log.println(3, this.f28330a, "create shared video codec");
                                    C3325a.this.b(this.e.getVideoTrack().getPreferences(), this.e.getVideoTrack().getVideoQuality());
                                } else if (c3325a2.f28316g.equals(this.e.getVideoTrack().getVideoQuality())) {
                                    Log.println(3, this.f28330a, "video quality matched");
                                } else {
                                    Log.println(3, this.f28330a, "video quality does not match");
                                }
                                z4 = true;
                                this.e.getTrack(i13).setSharedMediaCodecMode(z4);
                            } else if (i13 == 0 && C3325a.f28312o) {
                                Log.println(3, this.f28330a, "shared audio codec not supported yet");
                            }
                            z4 = false;
                            this.e.getTrack(i13).setSharedMediaCodecMode(z4);
                        } finally {
                        }
                    }
                }
                this.e.syncStart(i13);
                Log.println(3, this.f28330a, "SETUP ->  after: " + this.e.isStreaming());
                if (!zIsStreaming && this.e.isStreaming()) {
                    Log.println(3, this.f28330a, "SETUP -> send STATE_STREAMING_STARTED");
                    C3325a.a(C3325a.this, this.e, 2);
                }
                boolean zIsMulticastAddress = InetAddress.getByName(destination).isMulticastAddress();
                StringBuilder sb2 = new StringBuilder("Transport: RTP/AVP/UDP;");
                sb2.append(zIsMulticastAddress ? "multicast" : "unicast");
                sb2.append(";destination=");
                sb2.append(this.e.getDestination());
                sb2.append(zIsMulticastAddress ? ";port=" : ";client_port=");
                sb2.append(i11);
                sb2.append("-");
                sb2.append(i12);
                sb2.append(";server_port=");
                sb2.append(localPorts[0]);
                sb2.append("-");
                sb2.append(localPorts[1]);
                sb2.append(";ssrc=");
                sb2.append(Integer.toHexString(ssrc));
                sb2.append(";mode=play\r\nSession: 1185d20035702ca\r\nCache-Control: no-cache\r\n");
                dVar3.f28329c = sb2.toString();
                dVar3.f28328a = "200 OK";
            } else if (bVar.f28324a.equalsIgnoreCase("PLAY")) {
                String string2 = this.e.trackExists(0) ? "RTP-Info: url=rtsp://" + this.b.getLocalAddress().getHostAddress() + ":" + this.b.getLocalPort() + "/trackID=0;seq=0," : "RTP-Info: ";
                if (this.e.trackExists(1)) {
                    StringBuilder sbI = H2.i(string2, "url=rtsp://");
                    sbI.append(this.b.getLocalAddress().getHostAddress());
                    sbI.append(":");
                    sbI.append(this.b.getLocalPort());
                    sbI.append("/trackID=1;seq=0,");
                    string2 = sbI.toString();
                }
                dVar3.f28329c = string2.substring(0, string2.length() - 1) + "\r\nSession: 1185d20035702ca\r\n";
                dVar3.f28328a = "200 OK";
            } else if (bVar.f28324a.equalsIgnoreCase("PAUSE")) {
                Log.println(3, this.f28330a, "PAUSE -> session: " + C3377a.d(this.e));
                dVar3.f28328a = "200 OK";
            } else if (bVar.f28324a.equalsIgnoreCase("TEARDOWN")) {
                Log.println(3, this.f28330a, "TEARDOWN -> session: " + C3377a.d(this.e));
                dVar3.f28328a = "200 OK";
            } else {
                if (!bVar.f28324a.equalsIgnoreCase("GET_PARAMETER")) {
                    if (!bVar.f28324a.equalsIgnoreCase("SET_PARAMETER")) {
                        C3377a.b(this.f28330a, "Command unknown: " + bVar);
                        dVar3.f28328a = "400 Bad Request";
                        return dVar3;
                    }
                    Log.println(3, this.f28330a, "SET_PARAMETER -> session: " + C3377a.d(this.e));
                    RemoteControlService remoteControlService = C3325a.this.f28315f;
                    if (remoteControlService != null) {
                        String str4 = bVar.d;
                        String str5 = RemoteControlService.f18551i;
                        JSONObject jSONObject2 = new JSONObject();
                        Bundle bundle = new Bundle();
                        try {
                            JSONObject jSONObject3 = new JSONObject(str4);
                            iOptInt = jSONObject3.optInt(TtmlNode.ATTR_ID, 0);
                            strOptString = jSONObject3.optString("method", "fallback-method");
                            jSONArrayOptJSONArray = jSONObject3.optJSONArray("params");
                            dVar2 = dVar3;
                            try {
                                jSONObject3.optString("extras", "fallback-extras");
                                switch (strOptString.hashCode()) {
                                    case -570885601:
                                        b = !strOptString.equals("get_remote_recoding_state") ? (byte) -1 : (byte) 2;
                                        break;
                                    case -532459822:
                                        if (strOptString.equals("set_layout_type")) {
                                            b = 1;
                                            break;
                                        }
                                        break;
                                    case 79543014:
                                        if (strOptString.equals("set_recording_state")) {
                                            b = 0;
                                            break;
                                        }
                                        break;
                                    case 570006941:
                                        if (strOptString.equals("get_remote_param")) {
                                            b = 3;
                                            break;
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            } catch (JSONException e) {
                                e = e;
                                C3377a.e(3, str5, "Unknown rpc message", e);
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            dVar2 = dVar3;
                        }
                        if (b != 0) {
                            str = TtmlNode.ATTR_ID;
                            iF2 = 1;
                            if (b != 1) {
                                if (b == 2) {
                                    iF2 = remoteControlService.f(bundle, "com.xiaomi.camera.rcs.onRequestRemoteState");
                                    Log.println(3, str5, "handleMessage: receive recording state request: " + iOptInt);
                                } else if (b != 3) {
                                    Log.println(3, str5, "handleMessage: unknown method: " + strOptString + ", id: " + iOptInt);
                                } else {
                                    iF2 = remoteControlService.f(bundle, "com.xiaomi.camera.rcs.onRequestRemoteCameraParam");
                                    Log.println(3, str5, "handleMessage: receive camera param request: " + iOptInt);
                                }
                                jSONObject2.put(str, iOptInt);
                                jSONObject2.put(al.f19774N, new JSONArray().put(iF2));
                                string = jSONObject2.toString();
                                if (string != null || string.length() <= 0) {
                                    dVar = dVar2;
                                } else {
                                    dVar = dVar2;
                                    dVar.f28329c = "Content-Type: application/json\r\n";
                                    dVar.b = string.concat("\r\n");
                                }
                            } else {
                                if (jSONArrayOptJSONArray != null) {
                                    iOptInt3 = jSONArrayOptJSONArray.optInt(0, -1);
                                    if (iOptInt3 != -1) {
                                        bundle.putInt("com.xiaomi.camera.rcs.layoutType", iOptInt3);
                                    }
                                } else {
                                    iOptInt3 = -1;
                                }
                                iF = remoteControlService.f(bundle, "com.xiaomi.camera.rcs.onVideoCastStateChanged");
                                Log.println(3, str5, "handleMessage: set_layout_type: " + iOptInt3 + ", id: " + iOptInt);
                            }
                        } else {
                            str = TtmlNode.ATTR_ID;
                            if (jSONArrayOptJSONArray != null) {
                                iOptInt2 = jSONArrayOptJSONArray.optInt(0, -1);
                                if (iOptInt2 != -1) {
                                    String str6 = h.f26751a;
                                    bundle.putInt("com.xiaomi.camera.rcs.recordingState", iOptInt2);
                                }
                            } else {
                                iOptInt2 = -1;
                            }
                            iF = remoteControlService.f(bundle, "com.xiaomi.camera.rcs.onVideoCastStateChanged");
                            Log.println(3, str5, "handleMessage: set_recording_state: " + iOptInt2 + ", id: " + iOptInt);
                        }
                        iF2 = iF;
                        jSONObject2.put(str, iOptInt);
                        jSONObject2.put(al.f19774N, new JSONArray().put(iF2));
                        string = jSONObject2.toString();
                        if (string != null) {
                            dVar = dVar2;
                        }
                    } else {
                        dVar = dVar3;
                    }
                    dVar.f28328a = "200 OK";
                    return dVar;
                }
                Log.println(3, this.f28330a, "GET_PARAMETER -> session: " + C3377a.d(this.e));
                dVar3.f28329c = "Content-Type: application/json\r\n";
                dVar3.b = "{\"result\":[0]}\r\n";
                dVar3.f28328a = "200 OK";
            }
            return dVar3;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() throws IOException {
            d dVar;
            int soTimeout;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (Thread.interrupted()) {
                    break;
                }
                b bVarA = null;
                try {
                    bVarA = b.a(this.d);
                    dVar = null;
                } catch (SocketException unused) {
                    String str = this.f28330a;
                    boolean z4 = C3377a.f28533a;
                    Log.println(3, str, "Client has left");
                } catch (SocketTimeoutException unused2) {
                    if (i10 > 0) {
                        i11++;
                        if (i11 >= i10) {
                            String str2 = this.f28330a;
                            String strG = j.g(i11, "Read timed out after ", " retries");
                            boolean z7 = C3377a.f28533a;
                            Log.println(3, str2, strG);
                            break;
                        }
                        String str3 = this.f28330a;
                        String strI = C0644w3.i("Read timed out ", i11);
                        boolean z10 = C3377a.f28533a;
                        Log.println(3, str3, strI);
                    } else {
                        continue;
                    }
                } catch (Exception unused3) {
                    String str4 = this.f28330a;
                    boolean z11 = C3377a.f28533a;
                    Log.println(3, str4, "Unknown request from client");
                    dVar = new d();
                    dVar.f28328a = "400 Bad Request";
                }
                if (bVarA != null) {
                    try {
                        dVar = b(bVarA);
                    } catch (Exception e) {
                        C3377a.b(this.f28330a, e.getMessage() != null ? e.getMessage() : "An error occurred");
                        C3325a.this.e(1);
                        dVar = new d(bVarA);
                    }
                }
                if (i10 <= 0 && (soTimeout = this.e.getSoTimeout()) > 0) {
                    int i12 = ((soTimeout + 4999) / 5000) + 1;
                    C3377a.b(this.f28330a, "SO_TIMEOUT gets updated to " + (i12 * 5000) + "ms");
                    i10 = i12;
                }
                try {
                    synchronized (this) {
                        dVar.a(this.f28331c);
                    }
                    i11 = 0;
                } catch (IOException unused4) {
                    C3377a.b(this.f28330a, "Response was not sent properly");
                }
            }
            boolean zIsStreaming = this.e.isStreaming();
            this.e.syncStop();
            if (zIsStreaming && !this.e.isStreaming()) {
                C3325a.a(C3325a.this, this.e, 3);
            }
            synchronized (C3325a.this.f28313a) {
                C3325a.this.f28313a.remove(this.e.getDestination());
            }
            this.e.release();
            try {
                this.b.close();
            } catch (IOException unused5) {
            }
            Log.println(4, this.f28330a, "Client disconnected");
        }
    }

    public C3325a(RemoteControlService remoteControlService, RemoteControlService remoteControlService2) {
        this.f28315f = remoteControlService2;
        this.f28314c = remoteControlService.getResources().getInteger(nb.f.camera_streaming_server_port);
        this.d = remoteControlService.getResources().getBoolean(C3033e.camera_streaming_server_enabled);
        SessionBuilder.getInstance().setContext(remoteControlService).setAudioEncoder(0).setVideoEncoder(1).setVideoQuality(f28310m);
    }

    public static void a(C3325a c3325a, Session session, int i10) {
        LinkedList<e> linkedList;
        int i11;
        int i12;
        int i13;
        Surface surface;
        synchronized (c3325a.b) {
            linkedList = new LinkedList(c3325a.b);
        }
        String destination = session.getDestination();
        String str = f28309l;
        Log.println(3, str, "postStreamingSessionState: " + C3377a.d(session) + ", State = " + i10);
        if (linkedList.isEmpty()) {
            Log.println(3, str, "no handle for " + i10);
            return;
        }
        Bundle bundle = new Bundle();
        String str2 = h.f26751a;
        bundle.putString("session_client_url", destination);
        if (i10 == 2) {
            if (session.getVideoTrack().isSharedMediaCodecMode()) {
                VideoQuality videoQuality = c3325a.f28316g;
                i11 = videoQuality.resX;
                i12 = videoQuality.resY;
                i13 = videoQuality.frameRate;
                surface = c3325a.f28318i;
            } else {
                i11 = session.getVideoTrack().getVideoQuality().resX;
                i12 = session.getVideoTrack().getVideoQuality().resY;
                int i14 = session.getVideoTrack().getVideoQuality().frameRate;
                Surface inputSurface = session.getVideoTrack().getInputSurface();
                i13 = i14;
                surface = inputSurface;
            }
            bundle.putInt("video_res_x", i11);
            bundle.putInt("video_res_y", i12);
            bundle.putInt("video_frame_rate", i13);
            bundle.putParcelable("codec_surface", surface);
            bundle.putInt("codec_surface_id", surface.hashCode());
        }
        for (e eVar : linkedList) {
            Log.println(3, f28309l, "Session state(" + i10 + ") -> " + eVar);
            eVar.b(i10, bundle);
        }
    }

    public static MediaFormat c(VideoQuality videoQuality) {
        MediaFormat mediaFormat = new MediaFormat();
        int i10 = videoQuality.encoder;
        if (i10 == 1) {
            mediaFormat.setString(IMediaFormat.KEY_MIME, MimeTypes.VIDEO_H264);
            mediaFormat.setInteger("width", videoQuality.resX);
            mediaFormat.setInteger("height", videoQuality.resY);
            mediaFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, videoQuality.bitRate);
            mediaFormat.setInteger("frame-rate", videoQuality.frameRate);
            mediaFormat.setInteger("color-format", 2130708361);
            mediaFormat.setFloat("i-frame-interval", 0.2f);
            mediaFormat.setInteger(Scopes.PROFILE, 2);
            mediaFormat.setInteger(com.xiaomi.onetrack.b.a.d, 512);
        } else {
            if (i10 != 2) {
                throw new UnsupportedOperationException("Unsupported: " + videoQuality);
            }
            mediaFormat.setString(IMediaFormat.KEY_MIME, MimeTypes.VIDEO_H265);
            mediaFormat.setInteger("width", videoQuality.resX);
            mediaFormat.setInteger("height", videoQuality.resY);
            mediaFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, videoQuality.bitRate);
            mediaFormat.setInteger("frame-rate", videoQuality.frameRate);
            mediaFormat.setInteger("color-format", 2130708361);
            mediaFormat.setFloat("i-frame-interval", 0.2f);
        }
        return mediaFormat;
    }

    public final synchronized void b(SharedPreferences sharedPreferences, VideoQuality videoQuality) {
        try {
            MediaFormat mediaFormatC = c(videoQuality);
            String str = f28309l;
            Log.println(3, str, "createVideoEncoder: " + mediaFormatC);
            String encoderName = EncoderDebugger.debug(sharedPreferences, videoQuality.resX, videoQuality.resY).getEncoderName();
            Log.println(3, str, "createVideoEncoder: " + encoderName);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(encoderName);
            this.f28317h = mediaCodecCreateByCodecName;
            mediaCodecCreateByCodecName.configure(mediaFormatC, (Surface) null, (MediaCrypto) null, 1);
            this.f28318i = this.f28317h.createInputSurface();
            HandlerThread handlerThread = new HandlerThread("libstreaming-SVC");
            this.f28319j = handlerThread;
            handlerThread.start();
            this.f28317h.setCallback(this.f28320k, new Handler(this.f28319j.getLooper()));
            this.f28317h.start();
            this.f28316g = VideoQuality.copyOf(videoQuality);
        } catch (IOException e2) {
            C3377a.e(3, f28309l, "failed to create shared video codec: " + this.f28316g, e2);
            f();
        }
    }

    public final Session d() {
        synchronized (this.f28313a) {
            try {
                Iterator it = this.f28313a.entrySet().iterator();
                while (it.hasNext()) {
                    Session session = (Session) ((Map.Entry) it.next()).getValue();
                    if (session != null && session.isStreaming()) {
                        Log.println(3, f28309l, "session " + session + " is streaming");
                        return session;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(int i10) {
        LinkedList<e> linkedList;
        synchronized (this.b) {
            linkedList = new LinkedList(this.b);
        }
        String str = f28309l;
        Log.println(3, str, "postStreamingServerState: " + i10);
        if (linkedList.isEmpty()) {
            Log.println(3, str, "no handle for " + i10);
            return;
        }
        Bundle bundle = new Bundle();
        int i11 = this.f28314c;
        String str2 = h.f26751a;
        bundle.putInt("rtsp_port", i11);
        for (e eVar : linkedList) {
            Log.println(3, f28309l, "Server state(" + i10 + ") -> " + eVar);
            eVar.a(i10, bundle);
        }
    }

    public final synchronized void f() {
        this.f28318i = null;
        this.f28316g = null;
        HandlerThread handlerThread = this.f28319j;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f28319j = null;
        }
        try {
            MediaCodec mediaCodec = this.f28317h;
            this.f28317h = null;
            if (mediaCodec != null) {
                mediaCodec.stop();
                mediaCodec.release();
            }
        } catch (Exception unused) {
        }
    }

    public final void g() {
        c cVar = this.e;
        if (cVar != null) {
            try {
                try {
                    cVar.f28327c.close();
                } catch (IOException unused) {
                }
                try {
                    cVar.join();
                } catch (InterruptedException unused2) {
                }
                synchronized (this.f28313a) {
                    try {
                        Iterator it = this.f28313a.entrySet().iterator();
                        while (it.hasNext()) {
                            Session session = (Session) ((Map.Entry) it.next()).getValue();
                            if (session != null && session.isStreaming()) {
                                session.stop();
                            }
                        }
                        this.f28313a.clear();
                    } finally {
                    }
                }
            } catch (Exception unused3) {
            } catch (Throwable th2) {
                this.e = null;
                throw th2;
            }
            this.e = null;
        }
        f();
        e(3);
    }

    /* JADX INFO: renamed from: sb.a$d */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f28328a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f28329c;
        public final b d;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public d(b bVar) {
            this.f28328a = "500 Internal Server Error";
            this.b = "";
            this.f28329c = "";
            this.d = bVar;
        }

        public final void a(OutputStream outputStream) throws IOException {
            int i10;
            String str = C3325a.f28309l;
            Log.println(3, str, "Send response:");
            Log.println(3, str, InternalFrame.ID);
            try {
                i10 = Integer.parseInt(this.d.f28325c.get("cseq").replace(" ", ""));
            } catch (Exception e) {
                String str2 = C3325a.f28309l;
                StringBuilder sb2 = new StringBuilder("Error parsing CSeq: ");
                sb2.append(e.getMessage() != null ? e.getMessage() : "");
                C3377a.b(str2, sb2.toString());
                i10 = -1;
            }
            StringBuilder sb3 = new StringBuilder("RTSP/1.0 ");
            sb3.append(this.f28328a);
            sb3.append("\r\nServer: RCSS\r\n");
            sb3.append(i10 >= 0 ? j.g(i10, "Cseq: ", "\r\n") : "");
            sb3.append("Content-Length: ");
            sb3.append(this.b.length());
            sb3.append("\r\n");
            sb3.append(this.f28329c);
            sb3.append("\r\n");
            sb3.append(this.b);
            String string = sb3.toString();
            if (C3377a.f28533a) {
                Log.println(3, C3325a.f28309l, string.replace("\r", ""));
            } else {
                String str3 = C3325a.f28309l;
                StringBuilder sb4 = new StringBuilder("RTSP/1.0 ");
                sb4.append(this.f28328a);
                sb4.append("\nServer: RCSS\n");
                sb4.append(i10 >= 0 ? j.g(i10, "Cseq: ", "\n") : "");
                sb4.append("...");
                Log.println(3, str3, sb4.toString());
            }
            outputStream.write(string.getBytes());
            Log.println(3, C3325a.f28309l, InternalFrame.ID);
        }

        public d() {
            this.f28328a = "500 Internal Server Error";
            this.b = "";
            this.f28329c = "";
            this.d = null;
        }
    }
}
