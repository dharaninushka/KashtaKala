package com.kashtakala.app.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.kashtakala.app.R;
import com.kashtakala.app.models.Design;

import java.util.List;

public class DesignAdapter extends RecyclerView.Adapter<DesignAdapter.DesignViewHolder> {

    private Context context;
    private List<Design> designs;

    public DesignAdapter(Context context, List<Design> designs) {
        this.context = context;
        this.designs = designs;
    }

    @NonNull
    @Override
    public DesignViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_design, parent, false);
        return new DesignViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DesignViewHolder holder, int position) {
        Design design = designs.get(position);

        holder.tvName.setText(design.getName());
        holder.tvCategory.setText(design.getCategory());

        // Load image with Glide
        Glide.with(context)
                .load(design.getImageResId())
                .centerCrop()
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.ivDesign);

        // Favourite toggle
        holder.ivFavourite.setImageResource(
                design.isFavourite() ? R.drawable.ic_heart_filled : R.drawable.ic_heart_outline
        );

        holder.ivFavourite.setOnClickListener(v -> {
            design.setFavourite(!design.isFavourite());
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return designs.size();
    }

    public static class DesignViewHolder extends RecyclerView.ViewHolder {
        ImageView ivDesign, ivFavourite;
        TextView tvName, tvCategory;

        public DesignViewHolder(@NonNull View itemView) {
            super(itemView);
            ivDesign = itemView.findViewById(R.id.iv_design);
            ivFavourite = itemView.findViewById(R.id.iv_favourite);
            tvName = itemView.findViewById(R.id.tv_design_name);
            tvCategory = itemView.findViewById(R.id.tv_design_category);
        }
    }
}
