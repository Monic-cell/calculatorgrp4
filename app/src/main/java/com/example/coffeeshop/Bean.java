package com.example.coffeeshop;

public class Bean {

    private String FIRSTNAME,LASTNAME,EMAIL,PHONEBUMBER;

    public Bean() {
    }

    public Bean(String FIRSTNAME, String LASTNAME, String EMAIL, String PHONEBUMBER) {
        this.FIRSTNAME = FIRSTNAME;
        this.LASTNAME = LASTNAME;
        this.EMAIL = EMAIL;
        this.PHONEBUMBER = PHONEBUMBER;
    }

    public Bean(String strFIRSTNAME, String strLASTNAME, String strEMAIL, String strPHONENUMBER, String strGENDER) {
    }

    public String getFIRSTNAME() {
        return FIRSTNAME;
    }

    public void setFIRSTNAME(String FIRSTNAME) {
        this.FIRSTNAME = FIRSTNAME;
    }

    public String getLASTNAME() {
        return LASTNAME;
    }

    public void setLASTNAME(String LASTNAME) {
        this.LASTNAME = LASTNAME;
    }

    public String getEMAIL() {
        return EMAIL;
    }

    public void setEMAIL(String EMAIL) {
        this.EMAIL = EMAIL;
    }

    public String getPHONEBUMBER() {
        return PHONEBUMBER;
    }

    public void setPHONEBUMBER(String PHONEBUMBER) {
        this.PHONEBUMBER = PHONEBUMBER;
    }
}
