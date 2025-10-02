package com.example.coffeeshop;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class Adapter extends BaseAdapter {
    public Adapter(Context context) {
        this.allactors=allactors;
        this.context = context;
    }

    Context context;
    List<Bean> allactors;

    public Adapter(List<Bean> allactors, Context context) {
        this.context = context;
        this.allactors = allactors;
    }


    @Override
    public int getCount() {
        return 0;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Context Context;
        convertView= LayoutInflater.from(context).inflate(R.layout.bench,parent,false);

        TextView name=convertView.findViewById(R.id.name);
        TextView email=convertView.findViewById(R.id.email);
        TextView phone=convertView.findViewById(R.id.phone);


        String sname=allactors.get(position).getFIRSTNAME()+" "+allactors.get(position).getLASTNAME();
        String semail=allactors.get(position).getEMAIL()+" "+allactors.get(position).getPHONEBUMBER();
        String sphone=allactors.get(position).getPHONEBUMBER();

        name.setText(sname);
        email.setText(semail);
        phone.setText(sphone);

        return convertView;
    }
}
