package com.example.pm2e0052;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public EditText serialNumber, nombre, descripcion, especificaciones;

    public ImageView imgHerramienta;

    public Button btb_foto, btn_tecnico, btn_guardar, btn_asignar;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        inicializarComponentes();
        mostrarMensajeBienvenida();

    }


    private void mostrarMensajeBienvenida() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("BIENVENIDO");
        builder.setMessage("Empezemos a ver el proyecto");

        // Botón positivo
        builder.setPositiveButton("OKey", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

            }
        });

        /*
        builder.setNegativeButton("Okey", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

                dialog.dismiss();
            }
        });*/

        AlertDialog dialog = builder.create();
        dialog.show();
    }


    private void inicializarComponentes() {

        //EDIT TEXT
        serialNumber = (EditText) findViewById(R.id.txt_SN);
        nombre = (EditText) findViewById(R.id.txt_nombre);
        descripcion = (EditText) findViewById(R.id.txt_descripcion);
        especificaciones = (EditText) findViewById(R.id.txt_especificaciones);


        //Imagen
        imgHerramienta = (ImageView) findViewById(R.id.img_herramienta);

        //Botones
        btb_foto = (Button) findViewById(R.id.btn_tomarFoto);
        btn_tecnico = (Button) findViewById(R.id.btn_tecnico);
        btn_guardar = (Button) findViewById(R.id.btn_guardar);
        btn_asignar = (Button) findViewById(R.id.btn_asignar);
    }

    private void validarVacios(EditText serial, EditText nombre, EditText descripcion, EditText especificaciones) {

        if (serial.toString().isEmpty() || nombre.toString().isEmpty() ||
                descripcion.toString().isEmpty() || especificaciones.toString().isEmpty()){

        }
    }


}