import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.zayyancontactapp.Contact
import com.example.zayyancontactapp.databinding.ContactItemBinding

class ContactAdapter(
    private val contacts: List<Contact>,
    private val onEdit: (Contact) -> Unit,
    private val onDelete: (Contact) -> Unit
) : RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    inner class ContactViewHolder(val binding: ContactItemBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val binding = ContactItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ContactViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contacts[position]
        with(holder.binding) {
            contactName.text = contact.name
            contactPhone.text = contact.phone
            contactEmail.text = contact.email
            editButton.setOnClickListener { onEdit(contact) }
            deleteButton.setOnClickListener { onDelete(contact) }
        }
    }

    override fun getItemCount() = contacts.size
}
