package com.example.agenda26

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.collection.arraySetOf
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONException
import org.json.JSONObject

class Contacto : AppCompatActivity() {
    lateinit var txtnombre: EditText
    lateinit var  txtapellido: EditText
    lateinit var txttelefono: EditText
    lateinit var textcorreo: EditText
    lateinit var txtcodigo: EditText
    lateinit var btnnuevo: Button
    lateinit var btnguardar: Button
    lateinit var btncancelar: Button
    lateinit var btnactualizar: Button
    lateinit var btneliminar: Button
    lateinit var lista: ListView
    val codigo= ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contacto)
        /*declaracion de variable mapeo*/

        mapeo()
        txtcodigo.setText(intent.getStringExtra("cod_persona"))
        lcajas()
        bcajas()
        bbotones()
        btnnuevo.isEnabled=true
        consultar()


        btnnuevo.setOnClickListener { /*Accion del boton nuevo al dar clic en nuevo se activan los botones cancelar, guardar y las cajas de texto*/
            bbotones()
            btncancelar.isEnabled=true
            btnguardar.isEnabled=true
            lcajas()
            bcajas()
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun mapeo(){
        /*Declaracion de variable de las cajas de texto*/
        txtcodigo=findViewById<EditText>(R.id.txt_codigo)
        txtnombre=findViewById<EditText>(R.id.txt_nombre)
        txtapellido=findViewById<EditText>(R.id.txt_apellido)
        txttelefono=findViewById<EditText>(R.id.txt_telefono)
        textcorreo=findViewById<EditText>(R.id.txt_correo)
        /*Declaracion de variable de los botones*/
        btnnuevo=findViewById<Button>(R.id.btn_nuevo)
        btnguardar=findViewById<Button>(R.id.btn_guardar)
        btncancelar=findViewById<Button>(R.id.btn_cancelar)
        btnactualizar=findViewById<Button>(R.id.btn_actualizar)
        btneliminar=findViewById<Button>(R.id.btn_eliminar)

    }
    fun bbotones(){
        btnnuevo.isEnabled=false
        btnguardar.isEnabled=false
        btncancelar.isEnabled=false
        btnactualizar.isEnabled=false
        btneliminar.isEnabled=false
    }
    fun lcajas(){
        txtnombre.setText("")
        txtapellido.setText("")
        txttelefono.setText("")
        textcorreo.setText("")
    }
    fun bcajas(){
        txtcodigo.isEnabled=false
        txtapellido.isEnabled=false
        txttelefono.isEnabled=false
        textcorreo.isEnabled=false
    }
    fun acajas() {
        txtnombre.isEnabled = true
        txtapellido.isEnabled = true
        txttelefono.isEnabled = true
        textcorreo.isEnabled = true
    }

    fun consultar(){
        val al= ArrayList<String>()
          var url="http://10.0.2.2:8080/WSAGENDA26/datos/persona.php"
        val datos= JSONObject()
        datos.put("accion","loggin")
        /*datos.put("usuario", txtusu.text.toString())*/
        /*datos.put("clave",txtcla.text.toString())*/
        val rq= Volley.newRequestQueue(this)

        val jsor= JsonObjectRequest(Request.Method.POST,url,datos,
            {s->
                try {

                    val obj=(s)
                    if(obj.getBoolean("estado")){

                        /*for(i in 0 )*/
                    }
                    else
                    {
                        Toast.makeText(applicationContext, "Usuario o clave incorrecta", Toast.LENGTH_LONG).show()
                    }
                }
                catch (e: JSONException)
                {
                    Toast.makeText(applicationContext, e.toString(), Toast.LENGTH_LONG).show()
                }
            }, {
                    volleyError -> Toast.makeText(applicationContext, volleyError.message, Toast.LENGTH_LONG).show()

            })
        rq.add(jsor)
    }
}