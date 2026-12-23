package Blc;
public class Patient {

	private Integer patient;
	private String patientName;
	private Integer patientage;
	private String disease;
	private Double billAmount;
	
	public Patient(Integer patient, String patientName, Integer patientage, String disease, Double billAmount) {
		super();
		this.patient = patient;
		this.patientName = patientName;
		this.patientage = patientage;
		this.disease = disease;
		this.billAmount = billAmount;
	}

	
	public Integer getPatient() {
		return patient;
	}

	public void setPatient(Integer patient) {
		this.patient = patient;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public Integer getPatientage() {
		return patientage;
	}

	public void setPatientage(Integer patientage) {
		this.patientage = patientage;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public Double getBillAmount1() {
		return billAmount;
	}

	public void setBillAmount(Double billAmount) {
		this.billAmount = billAmount;
	}

	@Override
	public String toString() {
		return "Patient [patient=" + patient + ", patientName=" + patientName + ", patientage=" + patientage
				+ ", disease=" + disease + ", billAmount=" + billAmount + "]";
	}


	
	
	
}
