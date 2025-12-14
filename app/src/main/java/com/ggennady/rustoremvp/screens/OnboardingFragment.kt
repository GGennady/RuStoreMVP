package com.ggennady.rustoremvp.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.ggennady.rustoremvp.OnboardingPrefs
import com.ggennady.rustoremvp.R
import com.ggennady.rustoremvp.databinding.FragmentOnboardingBinding

class OnboardingFragment : Fragment() {

    private var _binding: FragmentOnboardingBinding? = null
    private val binding
        get() = _binding ?: throw IllegalStateException("Binding for FragmentOnboarding must be not null!")


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentOnboardingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val navController = findNavController()
        binding.btnStart.setOnClickListener {
            OnboardingPrefs.setShown(requireContext())
            navController.navigate(R.id.appListFragment)
        }
    }
}