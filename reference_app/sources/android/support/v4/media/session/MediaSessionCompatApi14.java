package android.support.v4.media.session;

import android.annotation.TargetApi;
import android.app.PendingIntent;
import android.content.Context;
import android.media.AudioManager;
import android.media.RemoteControlClient;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import org.webrtc.MediaStreamTrack;

@TargetApi(14)
@RequiresApi(14)
class MediaSessionCompatApi14 {
    private static final long ACTION_FAST_FORWARD = 64;
    private static final long ACTION_PAUSE = 2;
    private static final long ACTION_PLAY = 4;
    private static final long ACTION_PLAY_PAUSE = 512;
    private static final long ACTION_REWIND = 8;
    private static final long ACTION_SKIP_TO_NEXT = 32;
    private static final long ACTION_SKIP_TO_PREVIOUS = 16;
    private static final long ACTION_STOP = 1;
    private static final String METADATA_KEY_ALBUM = "android.media.metadata.ALBUM";
    private static final String METADATA_KEY_ALBUM_ART = "android.media.metadata.ALBUM_ART";
    private static final String METADATA_KEY_ALBUM_ARTIST = "android.media.metadata.ALBUM_ARTIST";
    private static final String METADATA_KEY_ART = "android.media.metadata.ART";
    private static final String METADATA_KEY_ARTIST = "android.media.metadata.ARTIST";
    private static final String METADATA_KEY_AUTHOR = "android.media.metadata.AUTHOR";
    private static final String METADATA_KEY_COMPILATION = "android.media.metadata.COMPILATION";
    private static final String METADATA_KEY_COMPOSER = "android.media.metadata.COMPOSER";
    private static final String METADATA_KEY_DATE = "android.media.metadata.DATE";
    private static final String METADATA_KEY_DISC_NUMBER = "android.media.metadata.DISC_NUMBER";
    private static final String METADATA_KEY_DURATION = "android.media.metadata.DURATION";
    private static final String METADATA_KEY_GENRE = "android.media.metadata.GENRE";
    private static final String METADATA_KEY_TITLE = "android.media.metadata.TITLE";
    private static final String METADATA_KEY_TRACK_NUMBER = "android.media.metadata.TRACK_NUMBER";
    private static final String METADATA_KEY_WRITER = "android.media.metadata.WRITER";
    static final int RCC_PLAYSTATE_NONE = 0;
    static final int STATE_BUFFERING = 6;
    static final int STATE_CONNECTING = 8;
    static final int STATE_ERROR = 7;
    static final int STATE_FAST_FORWARDING = 4;
    static final int STATE_NONE = 0;
    static final int STATE_PAUSED = 2;
    static final int STATE_PLAYING = 3;
    static final int STATE_REWINDING = 5;
    static final int STATE_SKIPPING_TO_NEXT = 10;
    static final int STATE_SKIPPING_TO_PREVIOUS = 9;
    static final int STATE_SKIPPING_TO_QUEUE_ITEM = 11;
    static final int STATE_STOPPED = 1;

    MediaSessionCompatApi14() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void buildOldMetadata(android.os.Bundle r3, android.media.RemoteControlClient.MetadataEditor r4) {
        /*
            if (r3 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.String r0 = "android.media.metadata.ART"
            boolean r0 = r3.containsKey(r0)
            r1 = 100
            if (r0 == 0) goto L_0x0019
            java.lang.String r0 = "android.media.metadata.ART"
        L_0x000f:
            android.os.Parcelable r0 = r3.getParcelable(r0)
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r4.putBitmap(r1, r0)
            goto L_0x0024
        L_0x0019:
            java.lang.String r0 = "android.media.metadata.ALBUM_ART"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x0024
            java.lang.String r0 = "android.media.metadata.ALBUM_ART"
            goto L_0x000f
        L_0x0024:
            java.lang.String r0 = "android.media.metadata.ALBUM"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x0036
            r0 = 1
            java.lang.String r1 = "android.media.metadata.ALBUM"
            java.lang.String r1 = r3.getString(r1)
            r4.putString(r0, r1)
        L_0x0036:
            java.lang.String r0 = "android.media.metadata.ALBUM_ARTIST"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x0049
            r0 = 13
            java.lang.String r1 = "android.media.metadata.ALBUM_ARTIST"
            java.lang.String r1 = r3.getString(r1)
            r4.putString(r0, r1)
        L_0x0049:
            java.lang.String r0 = "android.media.metadata.ARTIST"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x005b
            r0 = 2
            java.lang.String r1 = "android.media.metadata.ARTIST"
            java.lang.String r1 = r3.getString(r1)
            r4.putString(r0, r1)
        L_0x005b:
            java.lang.String r0 = "android.media.metadata.AUTHOR"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x006d
            r0 = 3
            java.lang.String r1 = "android.media.metadata.AUTHOR"
            java.lang.String r1 = r3.getString(r1)
            r4.putString(r0, r1)
        L_0x006d:
            java.lang.String r0 = "android.media.metadata.COMPILATION"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x0080
            r0 = 15
            java.lang.String r1 = "android.media.metadata.COMPILATION"
            java.lang.String r1 = r3.getString(r1)
            r4.putString(r0, r1)
        L_0x0080:
            java.lang.String r0 = "android.media.metadata.COMPOSER"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x0092
            r0 = 4
            java.lang.String r1 = "android.media.metadata.COMPOSER"
            java.lang.String r1 = r3.getString(r1)
            r4.putString(r0, r1)
        L_0x0092:
            java.lang.String r0 = "android.media.metadata.DATE"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x00a4
            r0 = 5
            java.lang.String r1 = "android.media.metadata.DATE"
            java.lang.String r1 = r3.getString(r1)
            r4.putString(r0, r1)
        L_0x00a4:
            java.lang.String r0 = "android.media.metadata.DISC_NUMBER"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = 14
            java.lang.String r1 = "android.media.metadata.DISC_NUMBER"
            long r1 = r3.getLong(r1)
            r4.putLong(r0, r1)
        L_0x00b7:
            java.lang.String r0 = "android.media.metadata.DURATION"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x00ca
            r0 = 9
            java.lang.String r1 = "android.media.metadata.DURATION"
            long r1 = r3.getLong(r1)
            r4.putLong(r0, r1)
        L_0x00ca:
            java.lang.String r0 = "android.media.metadata.GENRE"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x00dc
            r0 = 6
            java.lang.String r1 = "android.media.metadata.GENRE"
            java.lang.String r1 = r3.getString(r1)
            r4.putString(r0, r1)
        L_0x00dc:
            java.lang.String r0 = "android.media.metadata.TITLE"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x00ee
            r0 = 7
            java.lang.String r1 = "android.media.metadata.TITLE"
            java.lang.String r1 = r3.getString(r1)
            r4.putString(r0, r1)
        L_0x00ee:
            java.lang.String r0 = "android.media.metadata.TRACK_NUMBER"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x0100
            r0 = 0
            java.lang.String r1 = "android.media.metadata.TRACK_NUMBER"
            long r1 = r3.getLong(r1)
            r4.putLong(r0, r1)
        L_0x0100:
            java.lang.String r0 = "android.media.metadata.WRITER"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L_0x0113
            r0 = 11
            java.lang.String r1 = "android.media.metadata.WRITER"
            java.lang.String r3 = r3.getString(r1)
            r4.putString(r0, r3)
        L_0x0113:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompatApi14.buildOldMetadata(android.os.Bundle, android.media.RemoteControlClient$MetadataEditor):void");
    }

    public static Object createRemoteControlClient(PendingIntent pendingIntent) {
        return new RemoteControlClient(pendingIntent);
    }

    static int getRccStateFromState(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
            case 8:
                return 8;
            case 7:
                return 9;
            case 9:
                return 7;
            case 10:
            case 11:
                return 6;
            default:
                return -1;
        }
    }

    static int getRccTransportControlFlagsFromActions(long j) {
        int i = (1 & j) != 0 ? 32 : 0;
        if ((2 & j) != 0) {
            i |= 16;
        }
        if ((4 & j) != 0) {
            i |= 4;
        }
        if ((8 & j) != 0) {
            i |= 2;
        }
        if ((16 & j) != 0) {
            i |= 1;
        }
        if ((32 & j) != 0) {
            i |= 128;
        }
        if ((64 & j) != 0) {
            i |= 64;
        }
        return (j & 512) != 0 ? i | 8 : i;
    }

    public static void registerRemoteControlClient(Context context, Object obj) {
        ((AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).registerRemoteControlClient((RemoteControlClient) obj);
    }

    public static void setMetadata(Object obj, Bundle bundle) {
        RemoteControlClient.MetadataEditor editMetadata = ((RemoteControlClient) obj).editMetadata(true);
        buildOldMetadata(bundle, editMetadata);
        editMetadata.apply();
    }

    public static void setState(Object obj, int i) {
        ((RemoteControlClient) obj).setPlaybackState(getRccStateFromState(i));
    }

    public static void setTransportControlFlags(Object obj, long j) {
        ((RemoteControlClient) obj).setTransportControlFlags(getRccTransportControlFlagsFromActions(j));
    }

    public static void unregisterRemoteControlClient(Context context, Object obj) {
        ((AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).unregisterRemoteControlClient((RemoteControlClient) obj);
    }
}
