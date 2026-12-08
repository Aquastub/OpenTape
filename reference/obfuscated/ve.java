package defpackage;

import android.content.Context;
import android.media.AudioRecord;
import android.media.ImageReader;
import android.util.Log;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ve extends Thread {
    public final /* synthetic */ int p = 1;
    public Object q;
    public final /* synthetic */ Object r;

    public ve(Context context, String str) {
        this.q = context;
        this.r = str;
    }

    public AudioRecord a() {
        AudioRecord audioRecord;
        ko0 ko0Var = (ko0) this.r;
        try {
            int minBufferSize = AudioRecord.getMinBufferSize(ko0Var.D, ko0Var.E, 2);
            if (minBufferSize > 0) {
                int i = minBufferSize * 4;
                int max = Math.max(i, (((ko0Var.D * ko0Var.F) * 2) / 1000) * 1000);
                for (int i2 : max > i ? new int[]{max, i} : new int[]{i}) {
                    int[] iArr = ko0.K;
                    for (int i3 = 0; i3 < 5; i3++) {
                        int i4 = iArr[i3];
                        try {
                            audioRecord = new AudioRecord(i4, ko0Var.D, ko0Var.E, 2, i2);
                        } catch (Exception e) {
                            Log.e("MediaAudioEncoder", "Init AudioRecord Error with source " + i4 + ": " + e.getMessage());
                        }
                        if (audioRecord.getState() == 1) {
                            Log.d("MediaAudioEncoder", "AudioRecord initialized: rate=" + ko0Var.D + ", channels=" + ko0Var.F + ", config=" + ko0Var.E + ", buffer=" + i2);
                            return audioRecord;
                        }
                        audioRecord.release();
                    }
                }
            }
        } catch (Exception e2) {
            Log.e("MediaAudioEncoder", "Init AudioRecord Error: " + Log.getStackTraceString(e2));
        }
        Log.e("MediaAudioEncoder", "Failed to initialize AudioRecord with required settings");
        return null;
    }

    public void b() {
        AudioRecord audioRecord = (AudioRecord) this.q;
        if (audioRecord == null) {
            return;
        }
        try {
            audioRecord.stop();
        } catch (Exception unused) {
        }
        try {
            ((AudioRecord) this.q).release();
        } catch (Exception unused2) {
        }
        this.q = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x04a2, code lost:
    
        if (r5 == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x04a4, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x04a8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x04a9, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x04b8, code lost:
    
        if (r5 != null) goto L300;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x010f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:312:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0096 A[Catch: all -> 0x006d, TryCatch #9 {all -> 0x006d, blocks: (B:8:0x0016, B:10:0x001e, B:11:0x0041, B:13:0x004f, B:15:0x0057, B:17:0x005f, B:22:0x0069, B:26:0x0071, B:28:0x007b, B:29:0x0080, B:31:0x0088, B:37:0x0096, B:38:0x00a7, B:40:0x00b3, B:41:0x00c2, B:43:0x00cc, B:46:0x00d9), top: B:7:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3 A[Catch: all -> 0x006d, TryCatch #9 {all -> 0x006d, blocks: (B:8:0x0016, B:10:0x001e, B:11:0x0041, B:13:0x004f, B:15:0x0057, B:17:0x005f, B:22:0x0069, B:26:0x0071, B:28:0x007b, B:29:0x0080, B:31:0x0088, B:37:0x0096, B:38:0x00a7, B:40:0x00b3, B:41:0x00c2, B:43:0x00cc, B:46:0x00d9), top: B:7:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b7 A[Catch: all -> 0x015f, TryCatch #27 {all -> 0x015f, blocks: (B:69:0x0147, B:71:0x0151, B:77:0x016d, B:79:0x0189, B:83:0x019c, B:88:0x01b7, B:90:0x01c2, B:92:0x01ca, B:93:0x01cd, B:97:0x017c, B:119:0x01eb), top: B:68:0x0147 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0178  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve.run():void");
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        switch (this.p) {
            case 2:
                synchronized (this) {
                    try {
                        try {
                            AudioRecord a = a();
                            this.q = a;
                            if (a != null) {
                                long currentTimeMillis = System.currentTimeMillis();
                                ((AudioRecord) this.q).startRecording();
                                ((ko0) this.r).I = System.nanoTime();
                                if (System.currentTimeMillis() - currentTimeMillis > 1500) {
                                    b();
                                    u70 u70Var = ((ko0) this.r).z;
                                    if (u70Var != null) {
                                        u70Var.l();
                                    }
                                } else if (((AudioRecord) this.q).getRecordingState() != 3) {
                                    Log.e("MediaAudioEncoder", "AudioRecord non partito (microfono occupato?)");
                                    b();
                                    u70 u70Var2 = ((ko0) this.r).z;
                                    if (u70Var2 != null) {
                                        u70Var2.l();
                                    }
                                } else {
                                    super.start();
                                }
                            } else {
                                Log.e("MediaAudioEncoder", "failed to initialize AudioRecord");
                            }
                        } catch (Exception e) {
                            Log.e("MediaAudioEncoder", "AudioThread#new", e);
                            b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                super.start();
                return;
        }
    }

    public ve(ko0 ko0Var) {
        this.r = ko0Var;
    }

    public ve(we weVar, ImageReader imageReader) {
        this.r = weVar;
        this.q = imageReader;
    }
}
