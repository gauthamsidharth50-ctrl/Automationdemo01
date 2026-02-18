package oops;

class Candidates{
	private int candidateId;
	private String candidateName;
	
	public int getCandidateId() {
		return candidateId;
	}
	public void setCandidateId(int candidateId) {
		this.candidateId = candidateId;
	}
	public String getCandidateName() {
		return candidateName;
	}
	public void setCandidateName(String candidateName) {
		this.candidateName = candidateName;
	}
	
}
public class Encapsulation {
	public static void main(String[] args) {
		Candidates obj1=new Candidates();
		obj1.setCandidateId(101);
		obj1.setCandidateName("jaida");
		System.out.println(obj1.getCandidateId());
		System.out.println(obj1.getCandidateName());
	}
}
