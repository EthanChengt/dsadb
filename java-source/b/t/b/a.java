package b.t.b;

import androidx.recyclerview.widget.RecyclerView;
import b.t.b.q;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class a implements q.a {
    public final InterfaceC0039a d;

    /* renamed from: a, reason: collision with root package name */
    public b.h.i.c<b> f1062a = new b.h.i.d(30);

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f1063b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f1064c = new ArrayList<>();
    public int f = 0;
    public final q e = new q(this);

    /* renamed from: b.t.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0039a {
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f1065a;

        /* renamed from: b, reason: collision with root package name */
        public int f1066b;

        /* renamed from: c, reason: collision with root package name */
        public Object f1067c;
        public int d;

        public b(int i, int i2, int i3, Object obj) {
            this.f1065a = i;
            this.f1066b = i2;
            this.d = i3;
            this.f1067c = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i = this.f1065a;
            if (i != bVar.f1065a) {
                return false;
            }
            if (i == 8 && Math.abs(this.d - this.f1066b) == 1 && this.d == bVar.f1066b && this.f1066b == bVar.d) {
                return true;
            }
            if (this.d != bVar.d || this.f1066b != bVar.f1066b) {
                return false;
            }
            Object obj2 = this.f1067c;
            Object obj3 = bVar.f1067c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f1065a * 31) + this.f1066b) * 31) + this.d;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i = this.f1065a;
            sb.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add");
            sb.append(",s:");
            sb.append(this.f1066b);
            sb.append("c:");
            sb.append(this.d);
            sb.append(",p:");
            sb.append(this.f1067c);
            sb.append("]");
            return sb.toString();
        }
    }

    public a(InterfaceC0039a interfaceC0039a) {
        this.d = interfaceC0039a;
    }

    public final boolean a(int i) {
        int size = this.f1064c.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f1064c.get(i2);
            int i3 = bVar.f1065a;
            if (i3 == 8) {
                if (f(bVar.d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = bVar.f1066b;
                int i5 = bVar.d + i4;
                while (i4 < i5) {
                    if (f(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public void b() {
        int size = this.f1064c.size();
        for (int i = 0; i < size; i++) {
            ((RecyclerView.f) this.d).a(this.f1064c.get(i));
        }
        l(this.f1064c);
        this.f = 0;
    }

    public void c() {
        b();
        int size = this.f1063b.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f1063b.get(i);
            int i2 = bVar.f1065a;
            if (i2 == 1) {
                ((RecyclerView.f) this.d).a(bVar);
                RecyclerView.f fVar = (RecyclerView.f) this.d;
                RecyclerView.this.offsetPositionRecordsForInsert(bVar.f1066b, bVar.d);
                RecyclerView.this.mItemsAddedOrRemoved = true;
            } else if (i2 == 2) {
                ((RecyclerView.f) this.d).a(bVar);
                InterfaceC0039a interfaceC0039a = this.d;
                int i3 = bVar.f1066b;
                int i4 = bVar.d;
                RecyclerView.f fVar2 = (RecyclerView.f) interfaceC0039a;
                RecyclerView.this.offsetPositionRecordsForRemove(i3, i4, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mItemsAddedOrRemoved = true;
                recyclerView.mState.f200c += i4;
            } else if (i2 == 4) {
                ((RecyclerView.f) this.d).a(bVar);
                ((RecyclerView.f) this.d).c(bVar.f1066b, bVar.d, bVar.f1067c);
            } else if (i2 == 8) {
                ((RecyclerView.f) this.d).a(bVar);
                RecyclerView.f fVar3 = (RecyclerView.f) this.d;
                RecyclerView.this.offsetPositionRecordsForMove(bVar.f1066b, bVar.d);
                RecyclerView.this.mItemsAddedOrRemoved = true;
            }
        }
        l(this.f1063b);
        this.f = 0;
    }

    public final void d(b bVar) {
        int i;
        int i2 = bVar.f1065a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m = m(bVar.f1066b, i2);
        int i3 = bVar.f1066b;
        int i4 = bVar.f1065a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < bVar.d; i6++) {
            int m2 = m((i * i6) + bVar.f1066b, bVar.f1065a);
            int i7 = bVar.f1065a;
            if (i7 == 2 ? m2 == m : i7 == 4 && m2 == m + 1) {
                i5++;
            } else {
                b h = h(i7, m, i5, bVar.f1067c);
                e(h, i3);
                k(h);
                if (bVar.f1065a == 4) {
                    i3 += i5;
                }
                m = m2;
                i5 = 1;
            }
        }
        Object obj = bVar.f1067c;
        k(bVar);
        if (i5 > 0) {
            b h2 = h(bVar.f1065a, m, i5, obj);
            e(h2, i3);
            k(h2);
        }
    }

    public void e(b bVar, int i) {
        ((RecyclerView.f) this.d).a(bVar);
        int i2 = bVar.f1065a;
        if (i2 != 2) {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            RecyclerView.f fVar = (RecyclerView.f) this.d;
            RecyclerView.this.viewRangeUpdate(i, bVar.d, bVar.f1067c);
            RecyclerView.this.mItemsChanged = true;
            return;
        }
        InterfaceC0039a interfaceC0039a = this.d;
        int i3 = bVar.d;
        RecyclerView.f fVar2 = (RecyclerView.f) interfaceC0039a;
        RecyclerView.this.offsetPositionRecordsForRemove(i, i3, true);
        RecyclerView recyclerView = RecyclerView.this;
        recyclerView.mItemsAddedOrRemoved = true;
        recyclerView.mState.f200c += i3;
    }

    public int f(int i, int i2) {
        int size = this.f1064c.size();
        while (i2 < size) {
            b bVar = this.f1064c.get(i2);
            int i3 = bVar.f1065a;
            if (i3 == 8) {
                int i4 = bVar.f1066b;
                if (i4 == i) {
                    i = bVar.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (bVar.d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = bVar.f1066b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = bVar.d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += bVar.d;
                }
            }
            i2++;
        }
        return i;
    }

    public boolean g() {
        return this.f1063b.size() > 0;
    }

    public b h(int i, int i2, int i3, Object obj) {
        b b2 = this.f1062a.b();
        if (b2 == null) {
            return new b(i, i2, i3, obj);
        }
        b2.f1065a = i;
        b2.f1066b = i2;
        b2.d = i3;
        b2.f1067c = obj;
        return b2;
    }

    public final void i(b bVar) {
        this.f1064c.add(bVar);
        int i = bVar.f1065a;
        if (i == 1) {
            RecyclerView.f fVar = (RecyclerView.f) this.d;
            RecyclerView.this.offsetPositionRecordsForInsert(bVar.f1066b, bVar.d);
            RecyclerView.this.mItemsAddedOrRemoved = true;
            return;
        }
        if (i == 2) {
            RecyclerView.f fVar2 = (RecyclerView.f) this.d;
            RecyclerView.this.offsetPositionRecordsForRemove(bVar.f1066b, bVar.d, false);
            RecyclerView.this.mItemsAddedOrRemoved = true;
            return;
        }
        if (i == 4) {
            ((RecyclerView.f) this.d).c(bVar.f1066b, bVar.d, bVar.f1067c);
        } else {
            if (i != 8) {
                throw new IllegalArgumentException("Unknown update op type for " + bVar);
            }
            RecyclerView.f fVar3 = (RecyclerView.f) this.d;
            RecyclerView.this.offsetPositionRecordsForMove(bVar.f1066b, bVar.d);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x014c, code lost:
    
        if (r4 > r12.f1066b) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x017d, code lost:
    
        r2.set(r3, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0184, code lost:
    
        if (r11.f1066b == r11.d) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0186, code lost:
    
        r2.set(r7, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x018d, code lost:
    
        if (r6 == null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018f, code lost:
    
        r2.add(r3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018a, code lost:
    
        r2.remove(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0178, code lost:
    
        r11.d = r4 - r12.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0176, code lost:
    
        if (r4 >= r12.f1066b) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ce A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j() {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.t.b.a.j():void");
    }

    public void k(b bVar) {
        bVar.f1067c = null;
        this.f1062a.a(bVar);
    }

    public void l(List<b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            k(list.get(i));
        }
        list.clear();
    }

    public final int m(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        for (int size = this.f1064c.size() - 1; size >= 0; size--) {
            b bVar = this.f1064c.get(size);
            int i9 = bVar.f1065a;
            if (i9 == 8) {
                int i10 = bVar.f1066b;
                int i11 = bVar.d;
                if (i10 < i11) {
                    i5 = i10;
                    i4 = i11;
                } else {
                    i4 = i10;
                    i5 = i11;
                }
                if (i < i5 || i > i4) {
                    if (i < i10) {
                        if (i2 == 1) {
                            bVar.f1066b = i10 + 1;
                            i6 = i11 + 1;
                        } else if (i2 == 2) {
                            bVar.f1066b = i10 - 1;
                            i6 = i11 - 1;
                        }
                        bVar.d = i6;
                    }
                } else if (i5 == i10) {
                    if (i2 == 1) {
                        i8 = i11 + 1;
                    } else {
                        if (i2 == 2) {
                            i8 = i11 - 1;
                        }
                        i++;
                    }
                    bVar.d = i8;
                    i++;
                } else {
                    if (i2 == 1) {
                        i7 = i10 + 1;
                    } else {
                        if (i2 == 2) {
                            i7 = i10 - 1;
                        }
                        i--;
                    }
                    bVar.f1066b = i7;
                    i--;
                }
            } else {
                int i12 = bVar.f1066b;
                if (i12 > i) {
                    if (i2 == 1) {
                        i3 = i12 + 1;
                    } else if (i2 == 2) {
                        i3 = i12 - 1;
                    }
                    bVar.f1066b = i3;
                } else if (i9 == 1) {
                    i -= bVar.d;
                } else if (i9 == 2) {
                    i += bVar.d;
                }
            }
        }
        for (int size2 = this.f1064c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f1064c.get(size2);
            if (bVar2.f1065a == 8) {
                int i13 = bVar2.d;
                if (i13 != bVar2.f1066b && i13 >= 0) {
                }
                this.f1064c.remove(size2);
                k(bVar2);
            } else {
                if (bVar2.d > 0) {
                }
                this.f1064c.remove(size2);
                k(bVar2);
            }
        }
        return i;
    }
}
