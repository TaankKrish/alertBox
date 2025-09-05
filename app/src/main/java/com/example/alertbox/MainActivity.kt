package com.example.alertbox

import android.content.DialogInterface
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.alertbox.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button.setOnClickListener {
            val builder1 = AlertDialog.Builder(this)
            builder1.setTitle("Alert box type 1")
            builder1.setMessage("This is the type 1 alert box, Simple alert box..!")
            builder1.setPositiveButton("Exit", DialogInterface.OnClickListener{ DialogInterfaceface, i ->
                //what to do after clicking on yes
                finish()
            })

            builder1.setNegativeButton("Go back", DialogInterface.OnClickListener{ DialogInterface, i ->

            })

            builder1.show()
        }

        binding.button2.setOnClickListener {
            val options = arrayOf("Option 1", "Option 2", "Option 3")
            var selectedItem = 0

            val builder2 = AlertDialog.Builder(this)
            builder2.setTitle("Select option you prefer")
            // Don't use setMessage here!

            builder2.setSingleChoiceItems(options, selectedItem) { _, which ->
                selectedItem = which
            }

            builder2.setPositiveButton("OK") { dialog, _ ->
                Toast.makeText(this, "Selected: ${options[selectedItem]}", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }

            builder2.setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }

            builder2.show()
        }

        binding.button3.setOnClickListener {
            val options = arrayOf("Option 1", "Option 2", "Option 3")
            val selectedItems = ArrayList<Int>()

            val builder3 = AlertDialog.Builder(this)
            builder3.setTitle("Select options you prefer")

            builder3.setMultiChoiceItems(options, null) { _, which, isChecked ->
                if (isChecked) {
                    // Add selected item
                    selectedItems.add(which)
                } else {
                    // Remove unselected item
                    selectedItems.remove(which)
                }
            }

            builder3.setPositiveButton("OK") { dialog, _ ->
                val selectedText = selectedItems.joinToString { options[it] }
                Toast.makeText(this, "Selected: $selectedText", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }

            builder3.setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }

            builder3.show()
        }
    }
}