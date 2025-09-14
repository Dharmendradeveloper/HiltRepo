package com.aidl.test2

fun Current.getDayOrNightLabel(): String{
    return if(this.is_day == "1") "Day" else "Night"
}