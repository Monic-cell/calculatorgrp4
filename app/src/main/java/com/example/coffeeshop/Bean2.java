package com.example.coffeeshop;

import android.widget.CheckBox;
import android.widget.EditText;

public class Bean2 {

    CheckBox tablet,iphone,laptop;

    public Bean2(CheckBox tablet, CheckBox iphone, CheckBox laptop) {
        this.tablet = tablet;
        this.iphone = iphone;
        this.laptop = laptop;
    }

    public Bean2(EditText firstname, EditText lastname, EditText email, EditText phone, EditText address) {
    }

    public CheckBox getTablet() {
        return tablet;
    }

    public void setTablet(CheckBox tablet) {
        this.tablet = tablet;
    }

    public CheckBox getIphone() {
        return iphone;
    }

    public void setIphone(CheckBox iphone) {
        this.iphone = iphone;
    }

    public CheckBox getLaptop() {
        return laptop;
    }

    public void setLaptop(CheckBox laptop) {
        this.laptop = laptop;
    }
}
