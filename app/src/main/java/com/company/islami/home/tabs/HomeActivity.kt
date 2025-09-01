package com.company.islami.home

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.company.islami.R
import com.company.islami.databinding.ActivityHomeBinding
import com.company.islami.home.tabs.hadeth.HadethFragment
import com.company.islami.home.tabs.quran.QuranFragment
import com.company.islami.home.tabs.RadioFragment
import com.company.islami.home.tabs.SebhaFragment


class HomeActivity : AppCompatActivity() {
   lateinit var binding :ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       binding=ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.bottomNavBar.setOnItemSelectedListener{ menuItem->
           val fragment:Fragment= when(menuItem.itemId){
                R.id.quran_navigation ->{
                    QuranFragment()
                }
                R.id.hadeth_navigation ->{
                    HadethFragment()
                }
                R.id.sebha_navigation ->{
                   SebhaFragment()
                }
               else->{
                   RadioFragment()
               }
            }
            showFragment(fragment)
            return@setOnItemSelectedListener true
        }
        binding.bottomNavBar.selectedItemId=R.id.quran_navigation

    }
    fun showFragment(fragment: Fragment){
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container,fragment)
            .commit()
    }

//    private fun onBottomNavItemSelect(menuItem: MenuItem): Boolean {
//
//    }




}

