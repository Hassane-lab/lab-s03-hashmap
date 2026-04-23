import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ChainedHashMapTest {
	
	@Test
	void testPutGet() {
		 Map<String, String> carnet = new ChainedHashMap<>();
		 carnet.put("Awa Diop", "+221 77 555 01 23");
		 assertEquals("+221 77 555 01 23", carnet.get("Awa Diop"));
	}

	@Test
	 void testUpdate() {
		 Map<String, String> carnet = new ChainedHashMap<>();
		 carnet.put("Awa Diop", "+221 77 555 01 23");
		 String ancien = carnet.put("Awa Diop", "+221 77 999 00 00");
		 assertEquals("+221 77 555 01 23", ancien);
		 assertEquals("+221 77 999 00 00", carnet.get("Awa Diop"));
		 assertEquals(1, carnet.size());
	}

	@Test
	 void testMissingKey() {
		 Map<String, String> carnet = new ChainedHashMap<>();
		 assertNull(carnet.get("Fatou Sall"));
		 assertFalse(carnet.containsKey("Fatou Sall"));
	}

	@Test
	 void testRemove() {
		 Map<String, String> carnet = new ChainedHashMap<>();
		 carnet.put("Awa Diop", "+221 77 555 01 23");
		 String supprimee = carnet.remove("Awa Diop");
		assertEquals("+221 77 555 01 23", supprimee);
		assertFalse(carnet.containsKey("Awa Diop"));
		 assertEquals(0, carnet.size());
	}

	@Test
	 void testForcerUneCollision() {
		 Map<ClePerso, String> map = new ChainedHashMap<>();
		 ClePerso k1 = new ClePerso("Awa", 42);
		 ClePerso k2 = new ClePerso("Moussa", 42);
		 map.put(k1, "contact A");
		 map.put(k2, "contact B");
		 assertEquals("contact A", map.get(k1));
		 assertEquals("contact B", map.get(k2));
		  assertEquals(2, map.size());
	}

	@Test
	void  testRehashAutomatique() {
		ChainedHashMap<Integer, String> map = new ChainedHashMap<>();
		assertEquals(8, map.capacity());
		
		for (int i = 0; i < 7; i++) {
			map.put(i, "v" + i);
		}
		assertEquals(16, map.capacity(), "m doit avoir double");
		assertEquals(7, map.size(), "n doit rester a 7");

		for  (int i = 0; i < 7; i++) {
			assertEquals("v" + i, map.get(i));
		}
	}
	static class ClePerso {
		final String nom;
		 final int h;
		 ClePerso(String nom, int h) { this.nom = nom; this.h = h; }
		 @Override public int hashCode() { return h; }
		 @Override public boolean equals(Object o) {
			 if (!(o instanceof ClePerso)) return false;
			 ClePerso other = (ClePerso) o;
			 return this.nom.equals(other.nom) && this.h == other.h;
		}
	}
}
