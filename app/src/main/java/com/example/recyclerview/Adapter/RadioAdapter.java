package com.example.recyclerview.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.squareup.picasso.Picasso;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recyclerview.Model.Radio;
import com.example.recyclerview.R;

import java.util.List;

public class RadioAdapter extends RecyclerView.Adapter<RadioAdapter.HeroViewHolder> {
    private List<Radio> mRadio;
    private onClickItemListener listener;

    public void setListener(onClickItemListener listener) {
        this.listener = listener;
    }

    public interface onClickItemListener{
        void onClickItem(Radio radio);
    }
    public RadioAdapter(List<Radio> mRadio) {
        this.mRadio = mRadio;
    }

    @NonNull
    @Override
    public RadioAdapter.HeroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View heroView = inflater.inflate(R.layout.item, parent, false);
        return new HeroViewHolder(heroView);
    }

    @Override
    public void onBindViewHolder(@NonNull RadioAdapter.HeroViewHolder holder, int position) {
        Radio radio = mRadio.get(position);
        Picasso.get().load(radio.getImg1()).into(holder.img1);
        Picasso.get().load(radio.getImg2()).into(holder.img2);
        Picasso.get().load(radio.getImg3()).into(holder.img3);
        holder.txt_name.setText(radio.getName());
        holder.txt_tacgia.setText(radio.getTacgia());
    }

    @Override
    public int getItemCount() {
        return mRadio.size();
    }

    public class HeroViewHolder extends RecyclerView.ViewHolder {
        private ImageView img1,img2,img3;
        private TextView txt_name, txt_tacgia;

        public HeroViewHolder(@NonNull View itemView) {
            super(itemView);
            img1 = itemView.findViewById(R.id.img_radio1);
            img2 = itemView.findViewById(R.id.img_radio2);
            img3 = itemView.findViewById(R.id.img_radio3);
            txt_name = itemView.findViewById(R.id.txt_name);
            txt_tacgia = itemView.findViewById(R.id.text_tacgia);
            itemView.setOnClickListener(radio ->{
                if(listener!=null)
                    if(getAbsoluteAdapterPosition() != RecyclerView.NO_POSITION)
                        listener.onClickItem(mRadio.get(getAbsoluteAdapterPosition()));
            });
        }
    }
}
