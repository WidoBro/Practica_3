package mx.edu.itesca.operaciones

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val lado1 = findViewById<EditText>(R.id.etNum1)
        val lado2 = findViewById<EditText>(R.id.etNum2)
        val lado3 = findViewById<EditText>(R.id.etNum3)
        val tipo = findViewById<TextView>(R.id.tvTipo)
        val verificar = findViewById<Button>(R.id.btnCalcular)

        verificar.setOnClickListener {
            val A = lado1.text.toString().toDoubleOrNull()
            val B = lado2.text.toString().toDoubleOrNull()
            val C = lado3.text.toString().toDoubleOrNull()
            if(A == null || B == null || C == null) {
                tipo.text = "Verifique los valores"
                return@setOnClickListener
            }
            tipo.text = Triangulo(A, B, C)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

fun Triangulo(lado1: Double, lado2: Double, lado3: Double): String {
    if(lado1 > 0 && lado2 > 0 && lado3 > 0) {
        if (lado1 + lado2 > lado3 && lado1 + lado3 > lado2 && lado3 + lado2 > lado1) {
            if (lado1 == lado2 && lado2 == lado3) {
                return ("Equilatero")
            } else if (lado1 == lado2 || lado2 == lado3 || lado1 == lado3) {
                return ("Isóceles")
            } else {
                return ("Escaleno")
            }
        } else {
            return ("Triangulo imposible")
        }
    } else {
        return ("Triangulo imposible")
    }
}