package hn.ucenm.registrocontactos;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

final class ContactoAdapter extends RecyclerView.Adapter<ContactoAdapter.Fila> {
    private final List<Contacto> contactos;

    ContactoAdapter(List<Contacto> contactos) {
        this.contactos = contactos;
    }

    @Override public Fila onCreateViewHolder(ViewGroup padre, int tipo) {
        View vista = LayoutInflater.from(padre.getContext()).inflate(R.layout.item_contacto, padre, false);
        return new Fila(vista);
    }

    @Override public void onBindViewHolder(Fila fila, int posicion) {
        Contacto contacto = contactos.get(posicion);
        fila.nombre.setText(contacto.nombre);
        fila.detalle.setText(fila.itemView.getContext().getString(R.string.detalle_fila,
                contacto.correo, contacto.telefono, contacto.categoria));
    }

    @Override public int getItemCount() {
        return contactos.size();
    }

    static class Fila extends RecyclerView.ViewHolder {
        final TextView nombre;
        final TextView detalle;

        Fila(View vista) {
            super(vista);
            nombre = vista.findViewById(R.id.fila_nombre);
            detalle = vista.findViewById(R.id.fila_detalle);
        }
    }
}
