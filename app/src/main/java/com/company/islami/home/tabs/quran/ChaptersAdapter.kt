package com.company.islami.home.tabs.quran


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.company.islami.databinding.ItemChapterBinding
import com.company.islami.model.Chapter

class ChaptersAdapter(val chapters:List<Chapter>) : RecyclerView.Adapter<ChaptersAdapter.ViewHolder>() {
    class ViewHolder(val itemBinding: ItemChapterBinding) :
        RecyclerView.ViewHolder(itemBinding.root){


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemBinding=ItemChapterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return  ViewHolder(itemBinding)
    }

    override fun getItemCount(): Int {
       return chapters.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val chapter=chapters[position]
        holder.itemBinding.englishTitleTv.text=chapter.titleEn
        holder.itemBinding.arabicTitleTv.text=chapter.titleAr
        holder.itemBinding.versesTitleTv.text=chapter.versesNum
        holder.itemBinding.chapterIndexTv.text="${chapter.index+1}"
        onItemClick?.let { onClick->
            holder.itemView.setOnClickListener {
                onClick.onItemClick(position,chapter)
            }
        }

    }
    var onItemClick : OnItemClick?=null
    fun interface OnItemClick{
        fun onItemClick(position:Int,chapter:Chapter)
    }

}