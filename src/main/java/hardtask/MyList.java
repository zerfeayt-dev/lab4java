package hardtask;

import java.util.Collection;

public interface MyList<E> {
    void add(E e);

    void add(int index, E element);

    /** PECS: колекція є producer, тому ? extends E. */
    void addAll(Collection<? extends E> c);

    void addAll(int index, Collection<? extends E> c);

    E get(int index);

    E remove(int index);

    void set(int index, E element);

    int indexOf(Object o);

    int size();

    Object[] toArray();

    /** PECS: приймач є consumer, тому ? super E. */
    @SuppressWarnings("unchecked")
    default void copyTo(MyList<? super E> dest) {
        for (Object o : toArray()) {
            dest.add((E) o);
        }
    }
}
