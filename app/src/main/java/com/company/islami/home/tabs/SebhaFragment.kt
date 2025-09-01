package com.company.islami.home.tabs

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.company.islami.R
import com.company.islami.databinding.SebhaFragmentBinding

class SebhaFragment : Fragment() {
    lateinit var azkarList:MutableList<String>
    lateinit var viewBinding: SebhaFragmentBinding
    private var currentIndex=0
    private var counter=0
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        viewBinding= SebhaFragmentBinding.inflate(inflater,container,false)
        return viewBinding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        azkarList=resources.getStringArray(R.array.azkarList).toMutableList()
        initView()
        onSebhaClick()
    }

    private fun initView(){
        viewBinding.tvZekr.text=azkarList[currentIndex]
        viewBinding.tvCount.text="$counter"

    }

    private fun onSebhaClick() {
        viewBinding.sebhaBody.setOnClickListener {
            viewBinding.sebhaBody.rotation+=(360/33).toFloat()
            if (counter<33){
                counter++
            }else{
                counter=0
                currentIndex=if(currentIndex<azkarList.size-1) ++currentIndex else 0
                viewBinding.tvZekr.text= azkarList[currentIndex]
            }
            viewBinding.tvCount.text="$counter"
        }
    }

}