package com.example.apu_chipao_lamay;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.example.apuchipao_lamay.R;
import com.google.firebase.StartupTime;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import java.util.Objects;

public class LoginActivity extends AppCompatActivity {

    //declara los variables que se utelizaron en xml
    EditText login_user_name,login_password;
    Button login_button;
    TextView login_rederictionText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        //instanciar variables con sus IDs de XML
        login_user_name=findViewById(R.id.login_user_name);
        login_password=findViewById(R.id.login_password);
        login_button=findViewById(R.id.login_button);
        login_rederictionText=findViewById(R.id.login_rederictionText);

        //realizamos una accion al precionar el boto login
        login_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!validateUsername() | !validatePassword()){

                }else {
                    checkUser();
                }
            }
        });

        //redirecionamos logina a sing up
        login_rederictionText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(LoginActivity.this,SingupActivity.class);
                startActivity(intent);
            }
        });

    }
    //validar celda vacia de user name login
    public Boolean validateUsername(){
        String val=login_user_name.getText().toString();
        if (val.isEmpty()){
            login_user_name.setError("El nombre de usuario no puede estar vacío");
            return false;
        }else{
            login_user_name.setError(null);
            return true;
        }
    }

    //validar celda vacia de password login
    public Boolean validatePassword(){
        String val=login_password.getText().toString();
        if (val.isEmpty()){
            login_password.setError("La contraseña no puede estar vacío");
            return false;
        }else{
            login_user_name.setError(null);
            return true;
        }
    }

    //validacion los datos en BD firebase
    public void  checkUser(){
        String userName=login_user_name.getText().toString().trim();
        String userPasword= login_password.getText().toString().trim();

        //Apuntamos a la carpeta o tabla user dentro de Firebase json
        DatabaseReference reference=FirebaseDatabase.getInstance().getReference("users");
        Query checkUserDatabase=reference.orderByChild("username").equalTo(userName);


        //validar los datos en BD como el username y pasword
        checkUserDatabase.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            //Si la lectura es exitosa → el método onDataChange() recibe un snapshot con los datos.
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    login_user_name.setError(null);
                    String passwordFromDB=snapshot.child(userName).child("password").getValue(String.class);

                    if(!Objects.equals(passwordFromDB,userPasword)){
                        login_user_name.setError(null);
                        Intent intent=new Intent(LoginActivity.this,MainActivity.class);
                        startActivity(intent);

                    }else {
                        login_password.setError("datos incorrectos");
                        login_password.requestFocus();
                    }
                }else {
                    login_user_name.setError("usuario no existe");
                    login_user_name.requestFocus();
                }

            }

            @Override
            //Si ocurre un error → se ejecuta onCancelled() con la información del error
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}