package com.slideshow.maker.base.viewmodel

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.slideshow.maker.VideoMakerApp
import com.slideshow.maker.base.WorkingManager
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.coroutines.CoroutineContext

abstract class BaseViewModel : ViewModel(), DefaultLifecycleObserver, CoroutineScope {

    val isLoading by lazy { MutableLiveData<Boolean>() }
    private val viewModelJob = SupervisorJob()

    private var onError: ((err: String?) -> Unit)? = null

    override val coroutineContext: CoroutineContext
        get() = viewModelJob + Dispatchers.Main

    protected val context by lazy {
        VideoMakerApp.getInstance()
    }

    protected val activity by lazy {
        WorkingManager.getTopActivity()
    }

    protected fun getString(id: Int): String {
        return context.getString(id)
    }

    protected fun launchHandler(
        onError: ((err: String?) -> Unit)? = null,
        block: suspend CoroutineScope.() -> Unit,
    ) {
        this.onError = onError
        viewModelScope.launch(handler, block = block)
    }

    private val handler = CoroutineExceptionHandler { _, exception ->
        exception.printStackTrace()
        handleError(throwable = exception)
    }

    fun <T> flowOnIO(value: T) = flow {
        emit(value)
    }.flowOn(Dispatchers.Default)

    fun <T> Flow<T>.subscribe(
        onLoading: Boolean = true, onNext: (T) -> Unit
    ) {
        this@subscribe.onStart {
            isLoading.value = onLoading
        }.onEach {
            withContext(Dispatchers.Main) {
                onNext.invoke(it)
                hideLoading()
            }
        }.catch {
            Throwable(it).also { throwable ->
                throwable.printStackTrace()
                withContext(Dispatchers.Main) {
                    hideLoading()
                    handleError(throwable)
                }
            }
        }.launchIn(viewModelScope)
    }

    private fun handleError(
        throwable: Throwable? = null, error: String? = null
    ) {
        throwable?.printStackTrace()
        onError?.invoke(throwable?.message)
    }

    override fun onCleared() {
        super.onCleared()
        viewModelJob.cancel()
        viewModelScope.cancel()
    }

    protected fun showLoading() {
        isLoading.value = true
    }

    protected fun hideLoading() {
        isLoading.value = false
    }
}