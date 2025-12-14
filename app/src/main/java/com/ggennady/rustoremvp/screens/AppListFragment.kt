package com.ggennady.rustoremvp.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.ggennady.rustoremvp.AppListAdapter
import com.ggennady.rustoremvp.data.FakeApps
import com.ggennady.rustoremvp.databinding.FragmentAppListBinding

class AppListFragment : Fragment() {

    private var _binding: FragmentAppListBinding? = null
    private val binding
        get() = _binding ?: throw IllegalStateException("Binding for FragmentAppList must be not null!")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAppListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = AppListAdapter { app ->
            val action = AppListFragmentDirections
                .actionAppListFragmentToAppDetailFragment(app.id)
            findNavController().navigate(action)
        }

        binding.rvAppList.adapter = adapter
        adapter.submitList(FakeApps.apps)

        binding.btnCategories.setOnClickListener {
            Toast.makeText(requireContext(), "Экран в разработке!", Toast.LENGTH_SHORT).show()
        }
    }
}