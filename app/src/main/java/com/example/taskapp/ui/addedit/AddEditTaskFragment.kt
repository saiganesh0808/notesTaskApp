package com.example.taskapp.ui.addedit

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.taskapp.R
import com.example.taskapp.TaskApp
import com.example.taskapp.viewmodel.TaskViewModel
import com.example.taskapp.viewmodel.TaskViewModelFactory
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class AddEditTaskFragment : Fragment() {

    private val viewModel: TaskViewModel by activityViewModels {
        val app = requireActivity().application as TaskApp
        TaskViewModelFactory(app.repository)
    }

    private lateinit var etTitle: TextInputEditText
    private lateinit var etDescription: TextInputEditText
    private lateinit var etAmount: TextInputEditText
    private lateinit var btnSave: MaterialButton

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_edit_task, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        requireActivity().title = "Add Task"
        etTitle = view.findViewById(R.id.etTitle)
        etDescription = view.findViewById(R.id.etDescription)
        etAmount = view.findViewById(R.id.etAmount)
        btnSave = view.findViewById(R.id.btnSave)

        btnSave.setOnClickListener {
            val title = etTitle.text?.toString().orEmpty()
            val description = etDescription.text?.toString().orEmpty()
            val amountText = etAmount.text?.toString()

            if (title.isBlank()) {
                Toast.makeText(requireContext(), "Title is required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.addTask(title, description, amountText)

            Toast.makeText(requireContext(), "Task saved", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
        }
    }
}
