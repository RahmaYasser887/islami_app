package com.company.islami.home.tabs.quran

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.company.islami.home.tabs.chapterDetails.ChapterDetailsActivity
import com.company.islami.databinding.QuranFragmentBinding
import com.company.islami.home.AppConstants

class QuranFragment :Fragment() {
    lateinit var viewBinding : QuranFragmentBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        viewBinding=QuranFragmentBinding.inflate(
            inflater,
            container,
            false
        )

        return viewBinding.root
    }
    lateinit var adapter : ChaptersAdapter
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter=ChaptersAdapter(chapters)
        adapter.onItemClick= ChaptersAdapter.OnItemClick { position, chapter ->
         val intent=Intent(activity, ChapterDetailsActivity::class.java)
            intent.putExtra(AppConstants.EXTRA.EXTRA_CHAPTER,chapter)
            startActivity(intent)
        }
        viewBinding.chaptersRecycler.adapter = adapter
    }
    val chapters=AppConstants.getChapters()


}