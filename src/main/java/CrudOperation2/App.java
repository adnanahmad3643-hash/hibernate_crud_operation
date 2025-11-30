package CrudOperation2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
	static SessionFactory s = new Configuration().configure("hibernate.xml").buildSessionFactory();
	static EntityClass ent = new EntityClass();
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

//..............INSERT ELEMENT ..........
	void insert() throws IOException {
		Session con = s.openSession();
		Transaction tr = con.beginTransaction();

		System.out.print("ENTER NAME ");
		String name = br.readLine();
		System.out.print("ENTER MOBILE NUMBER :");
		String mob = br.readLine();
		ent.setName(name);
		ent.setMobilenumber(mob);
		con.save(ent);
		tr.commit();
		con.evict(ent);
	}

	void update() throws NumberFormatException, IOException {
		System.out.print("ENTER ID : ");
		int id = Integer.parseInt(br.readLine());
		Session con = s.openSession();
		Transaction tr = con.beginTransaction();
		EntityClass check = con.get(EntityClass.class, id);
		if (check == null) {
			System.out.println("SORRY ELEMENT IS NOT FOUND");
		} else {
			System.out.println(check.getId() + "" + check.getName() + "  " + check.getMobilenumber()
					+ " YOUR ARE TRYING TO UPDATE THIS ELEMTN");
			System.out.print("ENTER NAME ");
			String name = br.readLine();
			System.out.print("ENTER MOBILE NUMBER :");
			String mob = br.readLine();
			check.setName(name);
			check.setMobilenumber(mob);
			con.save(check);
			tr.commit();
			con.evict(check);

		}

	}

//...........DELETE ELEMENT....
	void delete() throws NumberFormatException, IOException {
		System.out.print("ENTER ID : ");
		int id = Integer.parseInt(br.readLine());
		Session con = s.openSession();
		EntityClass check = con.get(EntityClass.class, id);
		Transaction tr = con.beginTransaction();
		if (check == null) {
			System.out.println("SORRY ELEMENT IS NOT FOUND");
		} else {
			con.delete(check);
			System.out.println(" DELETED SUCCESSFULLY..." + check);
			tr.commit();
		}
	}

//............SEARCH.............
	void search() throws NumberFormatException, IOException {
		Session con = s.openSession();
		System.out.print("ENTER ID : ");
		int id = Integer.parseInt(br.readLine());
		EntityClass check = con.get(EntityClass.class, id);
		if (check == null) {
			System.out.println("SORRY ID IS NOT FOUND");
		} else {
			System.out.println("SEARCHING ELEMENT : " + check);
		}
	}

//..............SHOW ALL....................
	void showAll() {
		System.out.println("start");
		Session con = s.openSession();
		List<EntityClass> query = (List<EntityClass>) con.createQuery("from EntityClass", EntityClass.class)
				.getResultList();
		if (query.isEmpty()) {
			System.out.println("TABLE IS EMPTY");
			return;
		}
		for (EntityClass l : query) {
			System.out.println(
					"ID : " + l.getId() + "\t NAME : " + l.getName() + "\t MOBILE-NO : " + l.getMobilenumber());
			
		}
	}

	public static void main(String[] args) throws IOException, NumberFormatException {
		System.out.println("Hello World!");
		App app = new App();
		int choice = 0;
		
		do {
			System.out.print("\n 1 : INSERT" + "\n 2 : UPDATE " + "\n3 : DELETE " + " \n4 : SEARCH "
					+ " \n 5 : SHOW ALL" + "\n ENTER YOUR CHOICE : ");
			choice=Integer.parseInt(br.readLine());
			switch (choice) {
			case 1:
				app.insert();
				break;
			case 2:
				app.update();
				break;
			case 3:
				app.delete();
				break;
			case 4:
				app.search();
				break;
			case 5:
				app.showAll();
				break;
			default:
				System.out.println("YOUR CHOCIE IS INVALID...");
				break;
			}
		} while (choice != 0);
	}
}
