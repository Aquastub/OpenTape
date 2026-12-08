package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class fj extends lj {
    public static List C0(Collection collection) {
        collection.getClass();
        int size = collection.size() - 1;
        if (size <= 0) {
            return xy.p;
        }
        if (size == 1) {
            return xc.I(N0(collection));
        }
        ArrayList arrayList = new ArrayList(size);
        if (!(collection instanceof List)) {
            int i = 0;
            for (Object obj : collection) {
                if (i >= 1) {
                    arrayList.add(obj);
                } else {
                    i++;
                }
            }
            return gj.t0(arrayList);
        }
        if (collection instanceof RandomAccess) {
            List list = (List) collection;
            int size2 = list.size();
            for (int i2 = 1; i2 < size2; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = ((List) collection).listIterator(1);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static List D0(List list) {
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return X0(size, list);
    }

    public static ArrayList E0(Iterable iterable) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object F0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return G0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        w31.k("Collection is empty.");
        return null;
    }

    public static Object G0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(0);
        }
        w31.k("List is empty.");
        return null;
    }

    public static Object H0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object I0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object J0(int i, List list) {
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static final void K0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, o80 o80Var) {
        iterable.getClass();
        sb.append(charSequence2);
        int i = 0;
        for (Object obj : iterable) {
            i++;
            if (i > 1) {
                sb.append(charSequence);
            }
            sc.f(sb, obj, o80Var);
        }
        sb.append(charSequence3);
    }

    public static String M0(Iterable iterable, String str, String str2, String str3, o80 o80Var, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            o80Var = null;
        }
        iterable.getClass();
        StringBuilder sb = new StringBuilder();
        K0(iterable, sb, str4, str5, str6, "...", o80Var);
        return sb.toString();
    }

    public static Object N0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return O0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            w31.k("Collection is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object O0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        w31.k("List is empty.");
        return null;
    }

    public static Object P0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Object Q0(List list, Comparator comparator) {
        list.getClass();
        comparator.getClass();
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    public static Comparable R0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static ArrayList S0(Object obj, Collection collection) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static ArrayList T0(Collection collection, List list) {
        collection.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList(list.size() + collection.size());
        arrayList.addAll(collection);
        arrayList.addAll(list);
        return arrayList;
    }

    public static List U0(List list) {
        list.getClass();
        if (list.size() <= 1) {
            return Z0(list);
        }
        List a1 = a1(list);
        Collections.reverse(a1);
        return a1;
    }

    public static List V0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List a1 = a1(iterable);
            if (((ArrayList) a1).size() > 1) {
                Collections.sort(a1);
            }
            return a1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return Z0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        comparableArr.getClass();
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        array.getClass();
        List asList = Arrays.asList(array);
        asList.getClass();
        return asList;
    }

    public static List W0(Iterable iterable, Comparator comparator) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List a1 = a1(iterable);
            kj.x0(a1, comparator);
            return a1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return Z0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        array.getClass();
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List asList = Arrays.asList(array);
        asList.getClass();
        return asList;
    }

    public static List X0(int i, List list) {
        if (i < 0) {
            t0.h(fo.i(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return xy.p;
        }
        if (i >= list.size()) {
            return Z0(list);
        }
        if (i == 1) {
            return xc.I(F0(list));
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return gj.t0(arrayList);
    }

    public static final void Y0(Iterable iterable, AbstractCollection abstractCollection) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static List Z0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return gj.t0(a1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return xy.p;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return xc.I(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static final List a1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        Y0(iterable, arrayList);
        return arrayList;
    }

    public static Set b1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Y0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set c1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return oi1.T(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(zn0.M(collection.size()));
                Y0(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Y0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : oi1.T(linkedHashSet2.iterator().next());
            }
        }
        return az.p;
    }
}
