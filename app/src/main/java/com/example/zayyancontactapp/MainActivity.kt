package com.example.zayyancontactapp

import ContactAdapter
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.zayyancontactapp.databinding.ActivityMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ContactAdapter

    private val contacts = mutableListOf(
        Contact("Eden Hazard", "123-456-7890", "hazard@google.com"),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // === RecyclerView setup ===
        binding.contactList.layoutManager = LinearLayoutManager(this)
        adapter = ContactAdapter(
            contacts,
            onEdit = { contact -> showEditDialog(contact) },
            onDelete = { contact ->
                contacts.remove(contact)
                adapter.notifyDataSetChanged()
                Toast.makeText(this, "Contact deleted", Toast.LENGTH_SHORT).show()
            }
        )
        binding.contactList.adapter = adapter

        // === Tombol tambah kontak ===
        binding.fabAddContact.setOnClickListener {
            showAddContactDialog()
        }

        // === Bottom navigation ===

    }

    // === Dialog Edit Contact ===
    private fun showEditDialog(contact: Contact) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Edit Contact")

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val nameInput = EditText(this)
        nameInput.setText(contact.name)
        layout.addView(nameInput)

        val phoneInput = EditText(this)
        phoneInput.setText(contact.phone)
        layout.addView(phoneInput)

        val emailInput = EditText(this)
        emailInput.setText(contact.email)
        layout.addView(emailInput)

        builder.setView(layout)

        builder.setPositiveButton("Save") { _, _ ->
            val newContact = contact.copy(
                name = nameInput.text.toString(),
                phone = phoneInput.text.toString(),
                email = emailInput.text.toString()
            )
            val index = contacts.indexOf(contact)
            if (index != -1) {
                contacts[index] = newContact
                adapter.notifyItemChanged(index)
                Toast.makeText(this, "Contact updated", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Cancel", null)
        builder.show()
    }

    // === Dialog Tambah Contact ===
    private fun showAddContactDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Add New Contact")

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val nameInput = EditText(this)
        nameInput.hint = "Name"
        layout.addView(nameInput)

        val phoneInput = EditText(this)
        phoneInput.hint = "Phone"
        layout.addView(phoneInput)

        val emailInput = EditText(this)
        emailInput.hint = "Email"
        layout.addView(emailInput)

        builder.setView(layout)

        builder.setPositiveButton("Add") { _, _ ->
            val name = nameInput.text.toString()
            val phone = phoneInput.text.toString()
            val email = emailInput.text.toString()

            if (name.isNotBlank() && phone.isNotBlank() && email.isNotBlank()) {
                val newContact = Contact(name, phone, email)
                contacts.add(newContact)
                adapter.notifyItemInserted(contacts.size - 1)
                Toast.makeText(this, "Contact added", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        builder.setNegativeButton("Cancel", null)
        builder.show()
    }
}
