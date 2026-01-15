package getset;

public class GetSet {
	int id;
	String ime;
	int godini;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getIme() {
		return ime;
	}
	public void setIme(String ime) {
		this.ime = ime;
	}
	public int getGodine( ) {
		return godini;
	}
	public void setGodine(int godine) {
		this.godini = godine;
	}
		public static void main(String[]args) {
			GetSet marko = new GetSet();
			marko.setId(1);
			marko.setIme("Marko");
			marko.setGodine(18);
			System.out.println("Reden broj " +marko.getId()+ " e studentot " +marko.getIme() +" star " +marko.getGodine()+" godini ");
			
		}
			}