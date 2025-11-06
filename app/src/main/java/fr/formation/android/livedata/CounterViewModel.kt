package fr.formation.android.livedata

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {

    private val _count = MutableLiveData<Int>(0) // Valeur initiale à 0
    val count: LiveData<Int>
        get() = _count

    fun incrementCounter() {
        _count.value = (_count.value ?: 0) + 1
    }
}