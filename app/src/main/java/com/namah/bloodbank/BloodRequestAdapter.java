package com.namah.bloodbank;

import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;


public class BloodRequestAdapter extends RecyclerView.Adapter<BloodRequestAdapter.PostHolder> {


    private List<CustomUserData> postLists;

    public class PostHolder extends RecyclerView.ViewHolder
    {
        TextView Name, bloodgroup, Address, contact, posted;

        public PostHolder(@NonNull View itemView) {
            super(itemView);

            Name = itemView.findViewById(R.id.reqstUser);
            contact = itemView.findViewById(R.id.targetCN);
            bloodgroup = itemView.findViewById(R.id.targetBG);
            Address = itemView.findViewById(R.id.reqstLocation);
            posted = itemView.findViewById(R.id.posted);

        }
    }

    public BloodRequestAdapter(List<CustomUserData> postLists)
    {
        this.postLists = postLists;
    }

    @Override
    public PostHolder onCreateViewHolder(ViewGroup viewGroup, int i) {

        View listitem = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.request_list_item, viewGroup, false);

        return new PostHolder(listitem);
    }

//    @Override
//    public void onBindViewHolder(PostHolder postHolder, int i) {
//
////        if(i%2==0)
////        {
////            postHolder.itemView.setBackgroundColor(Color.parseColor("#C13F31"));
////        }
////        else
////        {
////            postHolder.itemView.setBackgroundColor(Color.parseColor("#FFFFFF"));
////        }
//
//        CustomUserData customUserData = postLists.get(i);
//        postHolder.Name.setText("Posted by: "+customUserData.getName());
//        postHolder.Address.setText("From: "+customUserData.getAddress()+", "+customUserData.getDivision());
//        postHolder.bloodgroup.setText("Needs "+customUserData.getBloodGroup());
//        postHolder.posted.setText("Posted on:"+customUserData.getTime()+", "+customUserData.getDate());
//        postHolder.contact.setText(customUserData.getContact());
//
//    }

    @Override
    public void onBindViewHolder(PostHolder postHolder, int i) {
        CustomUserData customUserData = postLists.get(i);
        postHolder.Name.setText("Posted by: "+customUserData.getName());
        postHolder.Address.setText("From: "+customUserData.getAddress()+", "+customUserData.getDivision());
        postHolder.bloodgroup.setText("Needs "+customUserData.getBloodGroup());
        postHolder.posted.setText("Posted on:"+customUserData.getTime()+", "+customUserData.getDate());
        postHolder.contact.setText(customUserData.getContact());

        postHolder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), BloodRequestDetailActivity.class);
            intent.putExtra("name", customUserData.getName());
            intent.putExtra("bloodGroup", customUserData.getBloodGroup());
            intent.putExtra("address", customUserData.getAddress());
            intent.putExtra("division", customUserData.getDivision());
            intent.putExtra("time", customUserData.getTime());
            intent.putExtra("date", customUserData.getDate());
            intent.putExtra("contact", customUserData.getContact());
            v.getContext().startActivity(intent);
        });
    }


    @Override
    public int getItemCount() {
        return postLists.size();
    }
}
