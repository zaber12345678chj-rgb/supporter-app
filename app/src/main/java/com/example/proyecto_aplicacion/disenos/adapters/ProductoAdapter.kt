package com.example.proyecto_aplicacion.disenos.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.proyecto_aplicacion.R
import com.example.proyecto_aplicacion.disenos.ProductoDetalleActivity

class ProductoAdapter(
    private val listaProductos: ArrayList<HashMap<String, String>>
) : RecyclerView.Adapter<ProductoAdapter.ViewHolder>() {

    class ViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val txtNombre: TextView =
            view.findViewById(R.id.txtItemNombre)

        val txtPrecio: TextView =
            view.findViewById(R.id.txtItemPrecio)

        val btnProducto: Button =
            view.findViewById(R.id.btnItemProducto)
    }






    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(
            parent.context
        ).inflate(
            R.layout.item_producto,
            parent,
            false
        )

        return ViewHolder(view)
    }






    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val producto =
            listaProductos[position]



        holder.txtNombre.text =
            producto["nombre"]

        holder.txtPrecio.text =
            "$ ${producto["precio"]}"






        holder.btnProducto.setOnClickListener {

            val intent = Intent(
                holder.itemView.context,
                ProductoDetalleActivity::class.java
            )



            intent.putExtra(
                "nombre",
                producto["nombre"]
            )

            intent.putExtra(
                "precio",
                producto["precio"]
            )

            intent.putExtra(
                "descripcion",
                producto["descripcion"]
            )



            holder.itemView.context
                .startActivity(intent)
        }
    }






    override fun getItemCount(): Int {

        return listaProductos.size
    }
}