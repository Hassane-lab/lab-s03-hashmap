 public class Paire<K, V> {
	public final K cle;
	public V valeur;

	public Paire(K cle, V valeur) {
		this.cle = cle;
		this.valeur = valeur;
	}

	@Override
	public String toString() {
		return  cle + "=" + valeur;
	}
}
