package com.company.islami.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Chapter(
    val titleEn:String,
    val titleAr:String,
    val versesNum:String,
    val index:Int

):Parcelable
