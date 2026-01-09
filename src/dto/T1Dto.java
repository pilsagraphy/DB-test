package dto;

public class T1Dto {
  private String TID;
  private String TName;
  private String THO;
  private String TPHONE;
  
  public  T1Dto() {}
  public T1Dto(String TID, String TName, String THO, String TPHONE) {
    this.TID = TID;
    this.TName = TName;
    this.THO = THO;
    this.TPHONE = TPHONE;
  }
  
  @Override
  public String toString() {
    return "T1Dto{" +
        "TID='" + TID + '\'' +
        ", TName='" + TName + '\'' +
        ", THO='" + THO + '\'' +
        ", TPHONE='" + TPHONE + '\'' +
        '}';
  }
  
  public String getTID() {
    return TID;
  }
  
  public void setTID(String TID) {
    this.TID = TID;
  }
  
  public String getTName() {
    return TName;
  }
  
  public void setTName(String TName) {
    this.TName = TName;
  }
  
  public String getTHO() {
    return THO;
  }
  
  public void setTHO(String THO) {
    this.THO = THO;
  }
  
  public String getTPHONE() {
    return TPHONE;
  }
  
  public void setTPHONE(String TPHONE) {
    this.TPHONE = TPHONE;
  }
}
