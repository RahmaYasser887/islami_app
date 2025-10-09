package com.company.islami.home.tabs.radio


import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModelProvider
import com.company.islami.databinding.FragmentRadioBinding
import com.company.islami.utils.Constants.Companion.AUDIO_URL

class RadioFragment:Fragment() {

    private lateinit var radioViewModel:RadioViewModel
    private lateinit var binding:FragmentRadioBinding



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        radioViewModel = ViewModelProvider(this)[RadioViewModel::class.java]

    }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentRadioBinding.inflate(inflater,container,false)
        return  binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeLiveData()
    }

    private fun observeLiveData() {

        radioViewModel.loadingLiveData.observe(viewLifecycleOwner) { isLoading ->
            if (isLoading) {
                binding.radiosList.visibility = View.GONE
                binding.progress.visibility = View.VISIBLE
            } else {
                binding.radiosList.visibility = View.VISIBLE
                binding.progress.visibility = View.GONE
            }
        }

        radioViewModel.radioLiveData.observe(viewLifecycleOwner) { list ->
            if (list.isNullOrEmpty()) {
                Toast.makeText(requireContext(), "No Data", Toast.LENGTH_LONG).show()
            } else {
                val adapter = RadioAdapter(list)
                binding.radiosList.adapter = adapter
                adapter.onRadioClickListener = { radio ->
                    radio.url?.let { audio ->
                        setUpMediaPlayer(audio)
                    }
                }
            }
        }

        radioViewModel.errorLiveData.observe(viewLifecycleOwner) { errorMessage ->
            Toast.makeText(requireContext(), errorMessage, Toast.LENGTH_LONG).show()
        }
    }
    private fun setUpMediaPlayer(streamUrl: String) {
        try {
            val intent = Intent(requireContext(), RadioService::class.java)
            intent.putExtra(AUDIO_URL, streamUrl)
            requireContext().startService(intent)
            // ContextCompat.startForegroundService(requireContext(),intent)
        } catch (e: Exception) {
            Toast.makeText(requireContext(), "Error in stream media", Toast.LENGTH_LONG).show()
        }
    }




}