package com.ggennady.rustoremvp.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.ggennady.rustoremvp.ScreenshotsAdapter
import com.ggennady.rustoremvp.data.FakeApps
import com.ggennady.rustoremvp.databinding.FragmentAppDetailBinding

class AppDetailFragment : Fragment() {

    private var _binding: FragmentAppDetailBinding? = null
    private val args: AppDetailFragmentArgs by navArgs()
    private val binding
        get() = _binding ?: throw IllegalStateException("Binding for FragmentAppDetail must be not null!")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAppDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val app = FakeApps.apps.first { it.id == args.appId }

        val adapter = ScreenshotsAdapter { screenshotRes ->
            Toast.makeText(
                requireContext(),
                "Открыть fullscreen",
                Toast.LENGTH_SHORT
            ).show()
        }

        with(binding) {
            rvScreenshots.layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            ivIcon.setImageResource(app.iconRes)
            tvName.text = app.name
            tvDeveloper.text = app.developer
            tvCategory.text = app.category
            tvAge.text = app.ageRating
            tvDescription.text = app.fullDescription

            btnBack.setOnClickListener {
                findNavController().popBackStack()
            }
            rvScreenshots.adapter = adapter
        }
        adapter.submitList(app.screenshots)
    }
}