package com.example.apu_chipao_lamay;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.example.apuchipao_lamay.R;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class SingupActivity extends AppCompatActivity {


    //declara los variable utelizados en xml sing up
    EditText singup_name,singup_gmail,singup_user, singup_password;
    Button singup_button;
    TextView singup_rederictionText;

    //tambien declarar la BD que se va utelizar;//
    FirebaseDatabase database;
    DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_singup);

        //instanciar a un variables de los IDs de XML

        singup_name=findViewById(R.id.singup_name);
        singup_gmail=findViewById(R.id.singup_gmail);
        singup_user=findViewById(R.id.singup_user);
        singup_password=findViewById(R.id.singup_password);
        singup_button=findViewById(R.id.singup_button);
        singup_rederictionText=findViewById(R.id.singup_rederictionText);


        //realizar una accion al precionar el boton
        singup_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //realizar la conexion con bd y referencia al BD usuarios
                database=FirebaseDatabase.getInstance();
                reference=database.getReference("users");

                //Llamamos al método EditText que devuelve el texto que el usuario escribió Convierte ese objeto Editable
                String name=singup_name.getText().toString();
                String gmail=singup_gmail.getText().toString();
                String user=singup_user.getText().toString();
                String password=singup_password.getText().toString();

                //creamos una nueva objeto para huardar los valores que escribio
                HelperClass helperClass=new HelperClass(name, gmail,user,password);
                //guardar ese objeto en un nodo hijo en firebase  referenciado
                reference.child(name).setValue(helperClass);

                //mostramos un mensaj etemporal con toast
                Toast.makeText(SingupActivity.this,"Te has registrado exitosamente", Toast.LENGTH_SHORT).show();
                Intent intent=new Intent(SingupActivity.this,LoginActivity.class);//realizamos una instacia de pasar a otro
                startActivity(intent);//finalmente  ejecutamos el intent


            }
        });

        //rediriccionamos a otro pantalla
        singup_rederictionText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(SingupActivity.this,LoginActivity.class);
                startActivity(intent);

            }
        });


    }
}