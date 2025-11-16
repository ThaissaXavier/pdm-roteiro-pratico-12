package com.example.meudecimosegundoapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;
public class DestinosAdapter extends BaseAdapter {

    private Context context;
    private List<Destino> lista;

    public DestinosAdapter(Context context, List<Destino> lista) {
        this.context = context;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    private static class ViewHolder {
        ImageView img;
        TextView nome;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null) {

            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_lista_destino, parent, false);

            holder = new ViewHolder();
            holder.img = convertView.findViewById(R.id.imgDestino);
            holder.nome = convertView.findViewById(R.id.txtNomeDestino);

            convertView.setTag(holder);

        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Destino d = lista.get(position);

        holder.img.setImageResource(d.getImagem());
        holder.nome.setText(d.getNome());

        return convertView;
    }
}