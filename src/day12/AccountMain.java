package day12;

public class AccountMain {

	public static void main(String[] args) {

		Account acc = new Account();
		acc.setAccno(101);
		System.out.println(acc.getAccno());
		acc.setName("Dayanand");
		System.out.println(acc.getName());
		acc.setAmount(89921);
		System.out.println(acc.getAmount());

	}

}
