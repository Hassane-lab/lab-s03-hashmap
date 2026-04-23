import java.util.LinkedList;

public class ChainedHashMap<K, V> implements Map<K, V> {
	private LinkedList<Paire<K, V>>[] table;
	private int m;
	private int n;
	private static final int CAPACITE_INITIALE = 8;
	private static final double SEUIL_REHASH = 0.75;

	 @SuppressWarnings("unchecked")
	 public ChainedHashMap() {
		 m = CAPACITE_INITIALE;
		 n = 0;
		table = new LinkedList[m];
		 for (int i = 0; i < m; i++) {
			 table[i] = new LinkedList<>();
		}
	
	}

	 private void rehash() {
                LinkedList<Paire<K, V>>[] ancienneTable = table;
                m = 2 * m;
                table = new LinkedList[m];
                for (int i = 0; i < m; i++) {
                         table[i] = new LinkedList<>();
                }
                n=0;
                for (LinkedList<Paire<K, V>> seau : ancienneTable) {
                        for (Paire<K, V> p : seau) {
                                put(p.cle, p.valeur);
                        }
                }
        }

	
	private int hash(K cle) {
		 return Math.abs(cle.hashCode()) % m;
	}

	public int size() { return n; }

	public int capacity() { return m; }

	 public double loadFactor() {
		return (double) n / m;
	}


 public V get(K cle) {
	int i = hash(cle);
	 for (Paire<K, V> p : table[i]) {
		if (p.cle.equals(cle)) return p.valeur;
	}
	return null;
}

public V put(K cle, V valeur) {
	int i = hash(cle);
	for (Paire<K, V> p : table[i]) {
		if (p.cle.equals(cle)) {
			V ancienne = p.valeur;
			p.valeur = valeur;
			return ancienne;
		}
	}

	table[i].add(new Paire<>(cle, valeur));
	n++;
	if ((double) n / m > SEUIL_REHASH) {
		rehash();
	}
	return null;
}

public V remove(K cle) {
	int i = hash(cle);
	var it = table[i].iterator();
	while (it.hasNext()) {
		Paire<K, V> p = it.next();
		if (p.cle.equals(cle)) {
			it.remove();
			n--;
			return p.valeur;
		}
	}
	return null;
}
public boolean containsKey(K cle) {
	int i = hash(cle);
	 for (Paire<K, V> p : table[i]) {
		if (p.cle.equals(cle)) return true;
	}
	return false;
}
public int[] bucketSizes() {
	int[] tailles = new int[m];
	for (int i = 0; i < m; i++) {
		 tailles[i] = table[i].size();
	}
	return tailles;
}
}
