package farmersystem.model;

/**
 * Farmer model: extended fields for richer profile
 */
public class Farmer {
    private int id;
    private String name;
    private String nationalId;
    private String phone;
    private String farmingTypes; // e.g. "Crops;Livestock"
    private double acreage;
    private String gender;
    private String valueChain;
    private String education;
    private int householdSize;
    private int experienceYears;
    private String dob; // text ISO date
    private String photoPath;
    private String registeredBy;
    private String dateRegistered;

    public Farmer() {}

    // getters & setters (only key ones shown for brevity, add as needed)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getNationalId() { return nationalId; }
    public void setNationalId(String nationalId) { this.nationalId = nationalId; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getFarmingTypes() { return farmingTypes; }
    public void setFarmingTypes(String farmingTypes) { this.farmingTypes = farmingTypes; }
    public double getAcreage() { return acreage; }
    public void setAcreage(double acreage) { this.acreage = acreage; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getValueChain() { return valueChain; }
    public void setValueChain(String valueChain) { this.valueChain = valueChain; }
    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }
    public int getHouseholdSize() { return householdSize; }
    public void setHouseholdSize(int householdSize) { this.householdSize = householdSize; }
    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }
    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }
    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }
    public String getRegisteredBy() { return registeredBy; }
    public void setRegisteredBy(String registeredBy) { this.registeredBy = registeredBy; }
    public String getDateRegistered() { return dateRegistered; }
    public void setDateRegistered(String dateRegistered) { this.dateRegistered = dateRegistered; }
}