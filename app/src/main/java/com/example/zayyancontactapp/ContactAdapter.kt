import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.zayyancontactapp.data.Contact
import com.example.zayyancontactapp.databinding.ContactItemBinding

class ContactAdapter(

    private val onEdit: (Contact) -> Unit,
    private val onDelete: (Contact) -> Unit
) : RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {
    private val contacts = mutableListOf<Contact>()
    inner class ContactViewHolder(val binding: ContactItemBinding)
        : RecyclerView.ViewHolder(binding.root) {
        fun binding(contact: Contact){
            with(binding){
                contactName.setText(contact.name)
                contactEmail.setText(contact.email)
                contactPhone.setText(contact.phone)

                editButton.setOnClickListener { onEdit(contact) }
                deleteButton.setOnClickListener { onDelete(contact) }
            }
        }
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val binding = ContactItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ContactViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contacts[position]
        holder.binding(contact)
    }

    override fun getItemCount(): Int {
        return contacts.count()
    }

    fun setItems(newData: List<Contact>){
        contacts.clear()
        contacts.addAll(newData)
        notifyDataSetChanged()
    }
}
