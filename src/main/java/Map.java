public interface Map<K, V> {

	V put(K cle, V valeur);

	V get(K cle);

	V remove(K cle);

	boolean containsKey(K cle);

	int size();

	default boolean isEmpty() {
		return size() == 0;
	}
}
