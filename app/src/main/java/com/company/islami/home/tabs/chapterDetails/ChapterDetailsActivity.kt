package com.company.islami.home.tabs.chapterDetails

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.company.islami.databinding.ActivityChapterDetailsBinding
import com.company.islami.home.AppConstants
import com.company.islami.model.Chapter

class ChapterDetailsActivity : AppCompatActivity() {
    lateinit var viewBinding: ActivityChapterDetailsBinding
     var chapter: Chapter?=null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewBinding = ActivityChapterDetailsBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)
        init()
        initRecyclerView()
    }
    lateinit var adapter :VersesAdapter
    private fun initRecyclerView() {
        adapter=VersesAdapter(versesList)
       viewBinding.content.versesRecycler.adapter = adapter
    }

    lateinit var versesList:List<String>
    fun init(){
        setSupportActionBar(viewBinding.toolBar.toolBar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        if(Build.VERSION.SDK_INT>=Build.VERSION_CODES.TIRAMISU) {
            chapter = intent.getParcelableExtra(
                AppConstants.EXTRA.EXTRA_CHAPTER,
                Chapter::class.java
            )
        }else{
            chapter = intent.getParcelableExtra(
                AppConstants.EXTRA.EXTRA_CHAPTER
            )
        }
        viewBinding.toolBar.toolbarTitle.text=chapter?.titleEn
        viewBinding.content.chapterTitleAr.text=chapter?.titleAr
       // if(chapter==null) return
        readChapterDetails(chapter!!.index)
    }
    fun readChapterDetails(chapterIndex:Int){
        val content= assets.open("quran/${chapterIndex+1}.txt").bufferedReader().use { it.readText()}
         versesList=content.split("\n")
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

}
