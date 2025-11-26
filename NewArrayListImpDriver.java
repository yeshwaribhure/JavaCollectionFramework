package CollectionImplementation;

public class NewArrayListImpDriver {
	public static void main(String[] args) {
		NewArrayListImp<Integer> ar = new NewArrayListImp<>();
		ar.add(10);
		ar.add(20);
		ar.add(10);
		ar.add(30);

//		System.out.println(ar.unique());
		ar.shuffle();
		System.out.println(ar);
		
	}
	
}
