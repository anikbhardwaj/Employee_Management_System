package MonClass;


public class EmployeeClass {
	private Integer id;
	private String name;
	private String job;
	private Double sal;
	private String mail;
	private String password;
	private Integer dno;
	
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getJob() {
		return job;
	}
	public void setJob(String job) {
		this.job = job;
	}
	public Double getSal() {
		return sal;
	}
	public void setSal(Double sal) {
		this.sal = sal;
	}
	public Integer getDno() {
		return dno;
	}
	public void setDno(Integer dno) {
		this.dno = dno;
	}
	@Override
	public String toString() {
		return "EmployeeClass [id=" + id + ", name=" + name + ", job=" + job + ", sal=" + sal + ", mail=" + mail
				+ ", password=" + password + ", dno=" + dno + "]";
	}
	

}
