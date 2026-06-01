package com.jeremypedraza.tallerui

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView
import com.jeremypedraza.tallerui.data.Contacto

/**
 * Adapter que pinta cada [Contacto] como una fila del ListView del menú.
 * Cada fila expone los botones Editar y Eliminar, que disparan los callbacks
 * recibidos por constructor.
 */
class ContactoAdapter(
    private val context: Context,
    private val items: List<Contacto>,
    private val onEditar: (Contacto) -> Unit,
    private val onEliminar: (Contacto) -> Unit
) : BaseAdapter() {

    override fun getCount(): Int = items.size

    override fun getItem(position: Int): Contacto = items[position]

    override fun getItemId(position: Int): Long = items[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_contacto, parent, false)

        val contacto = items[position]
        view.findViewById<TextView>(R.id.tvNombre).text = contacto.nombre
        view.findViewById<TextView>(R.id.tvDetalle).text =
            context.getString(R.string.item_contacto_detalle, contacto.telefono, contacto.email)

        view.findViewById<Button>(R.id.btnEditar).setOnClickListener { onEditar(contacto) }
        view.findViewById<Button>(R.id.btnEliminar).setOnClickListener { onEliminar(contacto) }

        return view
    }
}
