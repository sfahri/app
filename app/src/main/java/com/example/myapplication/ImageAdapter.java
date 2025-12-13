package com.example.myapplication;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;

public class ImageAdapter extends BaseAdapter {
    private Context mContext;

    // Ganti dengan gambar sistem yang berwarna:
    public Integer[] mThumbIds = {
            android.R.drawable.ic_dialog_email,
            android.R.drawable.ic_dialog_info,
            android.R.drawable.ic_dialog_alert,
            android.R.drawable.ic_dialog_map,
            android.R.drawable.ic_input_add,
            android.R.drawable.ic_delete,
            android.R.drawable.ic_media_play,
            android.R.drawable.ic_media_pause,
            android.R.drawable.ic_media_next,
            android.R.drawable.ic_media_previous,
            android.R.drawable.star_big_on,
            android.R.drawable.star_big_off,
            android.R.drawable.btn_star,
            android.R.drawable.btn_star_big_on
    };

    public ImageAdapter(Context c) { mContext = c; }
    public int getCount() { return mThumbIds.length; }
    public Object getItem(int pos) { return mThumbIds[pos]; }
    public long getItemId(int pos) { return pos; }

    public View getView(int pos, View convertView, ViewGroup parent) {
        ImageView imageView;
        if (convertView == null) {
            imageView = new ImageView(mContext);
            imageView.setLayoutParams(new GridView.LayoutParams(85, 85));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(8, 8, 8, 8);
        } else {
            imageView = (ImageView) convertView;
        }
        imageView.setImageResource(mThumbIds[pos]);
        return imageView;
    }
}