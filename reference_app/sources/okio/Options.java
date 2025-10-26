package okio;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public final class Options extends AbstractList<ByteString> implements RandomAccess {
    final ByteString[] byteStrings;
    final int[] trie;

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    private static void buildTrieRecursive(long j, Buffer buffer, int i, List<ByteString> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        Buffer buffer2 = buffer;
        int i6 = i;
        List<ByteString> list3 = list;
        int i7 = i2;
        int i8 = i3;
        List<Integer> list4 = list2;
        if (i7 >= i8) {
            throw new AssertionError();
        }
        for (int i9 = i7; i9 < i8; i9++) {
            if (list3.get(i9).size() < i6) {
                throw new AssertionError();
            }
        }
        ByteString byteString = list.get(i2);
        ByteString byteString2 = list3.get(i8 - 1);
        int i10 = -1;
        if (i6 == byteString.size()) {
            i10 = list4.get(i7).intValue();
            i7++;
            byteString = list3.get(i7);
        }
        int i11 = i7;
        if (byteString.getByte(i6) != byteString2.getByte(i6)) {
            int i12 = 1;
            for (int i13 = i11 + 1; i13 < i8; i13++) {
                if (list3.get(i13 - 1).getByte(i6) != list3.get(i13).getByte(i6)) {
                    i12++;
                }
            }
            long intCount = j + ((long) intCount(buffer)) + 2 + ((long) (i12 * 2));
            buffer2.writeInt(i12);
            buffer2.writeInt(i10);
            for (int i14 = i11; i14 < i8; i14++) {
                byte b = list3.get(i14).getByte(i6);
                if (i14 == i11 || b != list3.get(i14 - 1).getByte(i6)) {
                    buffer2.writeInt((int) b & 255);
                }
            }
            Buffer buffer3 = new Buffer();
            int i15 = i11;
            while (i15 < i8) {
                byte b2 = list3.get(i15).getByte(i6);
                int i16 = i15 + 1;
                int i17 = i16;
                while (true) {
                    if (i17 >= i8) {
                        i5 = i8;
                        break;
                    } else if (b2 != list3.get(i17).getByte(i6)) {
                        i5 = i17;
                        break;
                    } else {
                        i17++;
                    }
                }
                if (i16 == i5 && i6 + 1 == list3.get(i15).size()) {
                    buffer2.writeInt(list2.get(i15).intValue());
                } else {
                    List<Integer> list5 = list2;
                    buffer2.writeInt((int) ((((long) intCount(buffer3)) + intCount) * -1));
                    buildTrieRecursive(intCount, buffer3, i6 + 1, list3, i15, i5, list2);
                }
                i15 = i5;
            }
            buffer2.write(buffer3, buffer3.size());
            return;
        }
        int min = Math.min(byteString.size(), byteString2.size());
        int i18 = 0;
        int i19 = i6;
        while (i19 < min && byteString.getByte(i19) == byteString2.getByte(i19)) {
            i18++;
            i19++;
        }
        long intCount2 = j + ((long) intCount(buffer)) + 2 + ((long) i18) + 1;
        buffer2.writeInt(-i18);
        buffer2.writeInt(i10);
        int i20 = i6;
        while (true) {
            i4 = i6 + i18;
            if (i20 >= i4) {
                break;
            }
            buffer2.writeInt((int) byteString.getByte(i20) & 255);
            i20++;
        }
        if (i11 + 1 != i8) {
            Buffer buffer4 = new Buffer();
            buffer2.writeInt((int) ((((long) intCount(buffer4)) + intCount2) * -1));
            buildTrieRecursive(intCount2, buffer4, i4, list3, i11, i8, list2);
            buffer2.write(buffer4, buffer4.size());
        } else if (i4 != list3.get(i11).size()) {
            throw new AssertionError();
        } else {
            buffer2.writeInt(list2.get(i11).intValue());
        }
    }

    private static int intCount(Buffer buffer) {
        return (int) (buffer.size() / 4);
    }

    public static Options of(ByteString... byteStringArr) {
        if (byteStringArr.length == 0) {
            return new Options(new ByteString[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(byteStringArr));
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(-1);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.set(Collections.binarySearch(arrayList, byteStringArr[i2]), Integer.valueOf(i2));
        }
        if (((ByteString) arrayList.get(0)).size() == 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            ByteString byteString = (ByteString) arrayList.get(i3);
            int i4 = i3 + 1;
            int i5 = i4;
            while (i5 < arrayList.size()) {
                ByteString byteString2 = (ByteString) arrayList.get(i5);
                if (!byteString2.startsWith(byteString)) {
                    continue;
                    break;
                } else if (byteString2.size() == byteString.size()) {
                    throw new IllegalArgumentException("duplicate option: " + byteString2);
                } else if (((Integer) arrayList2.get(i5)).intValue() > ((Integer) arrayList2.get(i3)).intValue()) {
                    arrayList.remove(i5);
                    arrayList2.remove(i5);
                } else {
                    i5++;
                }
            }
            i3 = i4;
        }
        Buffer buffer = new Buffer();
        buildTrieRecursive(0, buffer, 0, arrayList, 0, arrayList.size(), arrayList2);
        int[] iArr = new int[intCount(buffer)];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            iArr[i6] = buffer.readInt();
        }
        if (buffer.exhausted()) {
            return new Options((ByteString[]) byteStringArr.clone(), iArr);
        }
        throw new AssertionError();
    }

    public ByteString get(int i) {
        return this.byteStrings[i];
    }

    public final int size() {
        return this.byteStrings.length;
    }
}
