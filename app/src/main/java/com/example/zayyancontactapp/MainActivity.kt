package com.example.zayyancontactapp

import ContactAdapter
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.zayyancontactapp.data.AppDatabase
import com.example.zayyancontactapp.data.Contact
import com.example.zayyancontactapp.databinding.ActivityMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ContactAdapter

    private val contactDao by lazy { AppDatabase.get(this).contactDao() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // === RecyclerView setup ===
        binding.contactList.layoutManager = LinearLayoutManager(this)
        adapter = ContactAdapter(
            onEdit = { contact -> showEditDialog(contact) },
            onDelete = { contact -> showConfirmDelete(contact)},
        )
        binding.contactList.adapter = adapter

        // === Tombol tambah kontak ===
        binding.fabAddContact.setOnClickListener {
            showAddContactDialog()
        }

        // === Bottom navigation ===

    }

    override fun onResume() {
        super.onResume()
        refreshList()
    }


    private fun refreshList(){
        lifecycleScope.launch {
            var items = withContext(Dispatchers.IO) { contactDao.getAll()}
            adapter.setItems(items)
         }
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
            if (nameInput.text.toString().isNotBlank() && phoneInput.text.toString().isNotBlank() && emailInput.text.toString().isNotBlank()) {
                val newContact = contact.copy(
                    name = nameInput.text.toString().trim(),
                    phone = phoneInput.text.toString().trim(),
                    email = emailInput.text.toString().trim()
                )
                lifecycleScope.launch(Dispatchers.IO) {
                    contactDao.update(newContact)

                    withContext(Dispatchers.Main) { refreshList() }
                }
                Toast.makeText(this, "Contact updated", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Cancel", null)
        builder.show()
    }

    private fun showConfirmDelete(contact: Contact) {
        val builder = AlertDialog.Builder(this@MainActivity)
        builder.setTitle("Delete ${contact.name}?")

        builder.setPositiveButton("Delete") { dialog, which ->
            lifecycleScope.launch(Dispatchers.IO) {
                contactDao.delete(contact)
                withContext(Dispatchers.Main) { refreshList() }
            }
            dialog.dismiss()
        }

        builder.setNeutralButton("Cancel") { dialog, _ ->
            dialog.dismiss()
        }

        val dialog = builder.create()
        dialog.show()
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
            val name = nameInput.text.toString().trim()
            val phone = phoneInput.text.toString().trim()
            val email = emailInput.text.toString().trim()

            if (name.isNotBlank() && phone.isNotBlank() && email.isNotBlank()) {
                lifecycleScope.launch(Dispatchers.IO) {
                    contactDao.insert(Contact(name = name, phone = phone, email = email))
                    withContext(Dispatchers.Main) { refreshList() }
                }
                Toast.makeText(this, "Contact added", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        builder.setNegativeButton("Cancel", null)
        builder.show()
    }
}
