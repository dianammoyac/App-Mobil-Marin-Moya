package com.example.applicationlistview.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.applicationlistview.Models.Inmueble;
import com.example.applicationlistview.R;

import java.util.List;

public class InmuebleAdapter extends ArrayAdapter<Inmueble> {

    public InmuebleAdapter(@NonNull Context context, @NonNull List<Inmueble> objects) {
        super(context, 0, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.item_inmueble, parent, false);
        }

        Inmueble inmueble = getItem(position);

        TextView tvTitulo = view.findViewById(R.id.tvTitulo);
        TextView tvCiudad = view.findViewById(R.id.tvCiudad);
        TextView tvPrecioEstatus = view.findViewById(R.id.tvPrecioEstatus);

        if (inmueble != null) {
            tvTitulo.setText(inmueble.getTitulo());
            tvCiudad.setText(inmueble.getCiudad());
            tvPrecioEstatus.setText(inmueble.getPrecio() + " • " + inmueble.getEstatus());
        }

        return view;
    }
}

