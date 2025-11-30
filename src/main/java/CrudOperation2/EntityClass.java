package CrudOperation2;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EntityClass {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String name;
	private String  Mobilenumber;
	public EntityClass(int id, String name, String mobilenumber) {
		super();
		this.id = id;
		this.name = name;
		Mobilenumber = mobilenumber;
	}
	public EntityClass() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMobilenumber() {
		return Mobilenumber;
	}
	public void setMobilenumber(String mobilenumber) {
		Mobilenumber = mobilenumber;
	}
	@Override
	public String toString() {
		return "EnityClass [id=" + id + ", name=" + name + ", Mobilenumber=" + Mobilenumber + "]";
	}
	
	
	
	
	
}
