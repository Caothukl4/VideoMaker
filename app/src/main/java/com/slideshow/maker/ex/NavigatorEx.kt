package com.slideshow.maker.ex

import android.annotation.SuppressLint
import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.ResolveInfo
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Parcelable
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentTransaction
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import com.slideshow.maker.base.BaseActivity
import com.triple.photo.video.maker.BuildConfig
import java.io.Serializable
import java.lang.reflect.ParameterizedType


fun <KClass> Context.getGenericSuperclass(position: Int): Class<KClass> {
    return (javaClass.genericSuperclass as ParameterizedType).actualTypeArguments[position] as Class<KClass>
}

fun FragmentActivity.getBaseActivity(): BaseActivity<*, *>? {
    return if (this is BaseActivity<*, *>) {
        this
    } else null
}

//fun FragmentActivity.getBaseFragment(): BaseFragment<*, *>? {
//    return if (this is BaseFragment<*, *>) {
//        this
//    } else null
//}
//
//fun Fragment.getBaseFragment(): BaseFragment<*, *>? {
//    return if (this is BaseFragment<*, *>) {
//        this
//    } else null
//}

fun Activity.callResultActivity() {
    callResultActivity(null)
}

fun Activity.callResultActivity(bundle: Bundle?) {
    val returnIntent = Intent()
    if (bundle != null) returnIntent.putExtras(bundle)
    setResult(Activity.RESULT_OK, returnIntent)
    finish()
}


fun Context.openActivityForResult(
    pClass: Class<out Activity?>?,
    bundle: Bundle?,
    requestCode: Int,
) {
    val intent = Intent(this, pClass)
    if (bundle != null) {
        intent.putExtras(bundle)
    }
    (this as Activity).startActivityForResult(intent, requestCode)
}

fun Activity.openActivityForResult(pClass: Class<out Activity?>?, requestCode: Int) {
    openActivityForResult(pClass, null, requestCode)
}

fun <K : Serializable> pushParcelableBundle(k: K): Bundle {
    val bundle = Bundle()
    bundle.putSerializable(k.javaClass.name, k)
    return bundle
}

fun <K : Parcelable> pushParcelableBundle(k: K): Bundle {
    val bundle = Bundle()
    bundle.putParcelable(k.javaClass.name, k)
    return bundle
}

fun <K : Parcelable> AppCompatActivity.getParcelableBundle(key: String): K? {
    return when (intent != null && intent.extras!!.containsKey(key)) {
        true -> intent.extras?.getParcelable(key)
        else -> null
    }
}

//fun FragmentActivity.getCurrentFragment(id: Int): BaseFragment<*, *>? {
//    return supportFragmentManager?.findFragmentById(id) as? BaseFragment<*, *>?
//}
//
//fun FragmentActivity.getCurrentFragment(): BaseFragment<*, *>? {
//    return supportFragmentManager?.findFragmentById(idFragmentContainer()) as? BaseFragment<*, *>?
//}
//
//
//fun FragmentActivity.getFragment(): BaseFragment<*, *>? {
//    return supportFragmentManager?.findFragmentById(idFragmentContainer()) as? BaseFragment<*, *>?
//}

private fun FragmentActivity.idFragmentContainer(): Int =
    getBaseActivity()?.idFragmentContainer() ?: 0

//fun FragmentActivity.replaceFragment(
//    fragment: Fragment,
//    addToBackStack: Boolean? = false, transit: Int? = FragmentTransaction.TRANSIT_UNSET,
//) {
//    val transaction = supportFragmentManager.beginTransaction().setCustomAnimations(
//        R.anim.slide_enter, R.anim.slide_exit, R.anim.slide_pop_enter, R.anim.slide_pop_exit
//    ).setReorderingAllowed(true).replace(idFragmentContainer(), fragment, fragment::class.java.name)
//    addToBackStack?.let { if (it) transaction.addToBackStack(fragment::class.java.name) }
//    transit?.let { if (it != FragmentTransaction.TRANSIT_UNSET) transaction.setTransition(it) }
//    transaction.commit()
//}

fun FragmentActivity.replaceFragmentNoAnim(
    fragment: Fragment, addToBackStack: Boolean? = false
) {
    val transaction = supportFragmentManager.beginTransaction().setReorderingAllowed(true)
        .replace(idFragmentContainer(), fragment, fragment::class.java.name)
    addToBackStack?.let { if (it) transaction.addToBackStack(fragment::class.java.name) }
    transaction.commit()
}


//fun FragmentActivity.replaceAnimDownFragment(
//    fragment: Fragment,
//    addToBackStack: Boolean? = false, transit: Int? = FragmentTransaction.TRANSIT_UNSET,
//) {
//    val transaction = supportFragmentManager.beginTransaction()
//        .setCustomAnimations(R.anim.enter, R.anim.exit, R.anim.pop_enter, R.anim.pop_exit)
//        .setReorderingAllowed(true)
//        .replace(idFragmentContainer(), fragment, fragment::class.java.name)
//    addToBackStack?.let { if (it) transaction.addToBackStack(fragment::class.java.name) }
//    transit?.let { if (it != FragmentTransaction.TRANSIT_UNSET) transaction.setTransition(it) }
//    transaction.commit()
//}


fun FragmentActivity.replaceNoAnimFragment(
    fragment: Fragment,
    addToBackStack: Boolean? = false, transit: Int? = FragmentTransaction.TRANSIT_UNSET,
) {
    val transaction = supportFragmentManager.beginTransaction().setReorderingAllowed(true)
        .replace(idFragmentContainer(), fragment, fragment::class.java.name)
    addToBackStack?.let { if (it) transaction.addToBackStack(fragment::class.java.name) }
    transit?.let { if (it != FragmentTransaction.TRANSIT_UNSET) transaction.setTransition(it) }
    transaction.commit()
}

//fun FragmentActivity.replaceFragment(
//    fragment: Fragment,
//    container: Int,
//    addToBackStack: Boolean? = false,
//    transit: Int? = FragmentTransaction.TRANSIT_UNSET,
//) {
//    val transaction = supportFragmentManager.beginTransaction()
//        .setCustomAnimations(R.anim.enter, R.anim.exit, R.anim.pop_enter, R.anim.pop_exit)
//        .setReorderingAllowed(true).replace(container, fragment, fragment::class.java.name)
//    addToBackStack?.let { if (it) transaction.addToBackStack(fragment::class.java.name) }
//    transit?.let { if (it != FragmentTransaction.TRANSIT_UNSET) transaction.setTransition(it) }
//    transaction.commit()
//}


fun Fragment.replaceFragment(
    fragment: Fragment,
    container: Int,
    addToBackStack: Boolean? = false,
    transit: Int? = FragmentTransaction.TRANSIT_UNSET,
) {
    val transaction = childFragmentManager.beginTransaction().setReorderingAllowed(true)
        .replace(container, fragment, fragment::class.java.name)
    addToBackStack?.let { if (it) transaction.addToBackStack(fragment::class.java.name) }
    transit?.let { if (it != FragmentTransaction.TRANSIT_UNSET) transaction.setTransition(it) }
    transaction.commit()
}

@SuppressLint("WrongConstant")
private fun commitTransaction(
    transaction: FragmentTransaction, addToBackStack: Boolean = false,
    transit: Int = FragmentTransaction.TRANSIT_UNSET,
) {
    if (addToBackStack) transaction.addToBackStack(null)
    if (transit != FragmentTransaction.TRANSIT_UNSET) transaction.setTransition(transit)
    transaction.commit()
}

fun FragmentActivity.popFragment() {
    supportFragmentManager.popBackStack()
}

inline fun <reified T> pushBundle(data: T): Bundle {
    val bundle = Bundle()
    when (data) {
        is Long -> bundle.putLong(T::class.java.name, data)
        is Int -> bundle.putInt(T::class.java.name, data)
        is Float -> bundle.putFloat(T::class.java.name, data)
        is Boolean -> bundle.putBoolean(T::class.java.name, data)
        is String -> bundle.putString(T::class.java.name, data.toString())
        is Parcelable -> bundle.putParcelable(T::class.java.name, data)
        is Serializable -> bundle.putSerializable(T::class.java.name, data)
        else -> bundle.putString(T::class.java.name, data.toString())
    }
    return bundle
}

fun <T> pushBundle(key: String, data: T): Bundle {
    val bundle = Bundle()
    when (data) {
        is Long -> bundle.putLong(key, data)
        is Int -> bundle.putInt(key, data)
        is Float -> bundle.putFloat(key, data)
        is Boolean -> bundle.putBoolean(key, data)
        is String -> bundle.putString(key, data.toString())
        is Parcelable -> bundle.putParcelable(key, data)
        is Serializable -> bundle.putSerializable(key, data)
        else -> bundle.putString(key, data.toString())
    }
    return bundle
}

private fun <I, O> ComponentActivity.launchWithResult(
    input: I, contract: ActivityResultContract<I, O>, onResult: (O) -> Unit
) {
    val contractKey = "contract_${System.currentTimeMillis()}"
    var launcher: ActivityResultLauncher<I?>? = null
//    launcher = activityResultRegistry.register(contractKey, contract) { result ->
//        launcher?.unregister()
//        onResult(result)
//    }
//    launcher.launch(input)
    lifecycle.addObserver(object : DefaultLifecycleObserver {
        override fun onDestroy(owner: LifecycleOwner) {
            super.onDestroy(owner)
//            launcher.unregister()
        }
    })
}

fun ComponentActivity.startActivityWithResult(
    input: Intent, result: (ActivityResult) -> Unit
): Unit = launchWithResult(input, StartActivityForResult(), result)

fun openBrowser(context: Context, url: String) {
    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        context.startActivity(intent)
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

//fun Activity.shareApp(appId: String) {
//    try {
//        val shareIntent = Intent(Intent.ACTION_SEND)
//        shareIntent.type = "text/html"
//        shareIntent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name))
//        var shareMessage = getString(R.string.app_name)
//        shareMessage =
//            "${shareMessage}https://play.google.com/store/apps/details?id=" + appId.trimIndent()
//        shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage)
//        startActivity(Intent.createChooser(shareIntent, "Choose one"))
//    } catch (e: java.lang.Exception) {
//        e.printStackTrace()
//    }
//}


fun openPlayStore(context: Context?, link: String) {
    if (context == null) return
    if (!link.startsWith("http://play")) {
        openBrowser(context, link)
        return
    }
    val uri = Uri.parse(link)
    val goToMarket = Intent(Intent.ACTION_VIEW, uri)
    goToMarket.addFlags(
        Intent.FLAG_ACTIVITY_NO_HISTORY or Intent.FLAG_ACTIVITY_NEW_DOCUMENT or Intent.FLAG_ACTIVITY_MULTIPLE_TASK
    )
    try {
        context.startActivity(goToMarket)
    } catch (e: ActivityNotFoundException) {
        context.startActivity(
            Intent(
                Intent.ACTION_VIEW,
                Uri.parse("http://play.google.com/store/apps/details?id=" + context.packageName)
            )
        )
    }
}


fun Activity.rateApp() {
    val uri: Uri = Uri.parse("market://details?id=${BuildConfig.APPLICATION_ID}")
    val goToMarket = Intent(Intent.ACTION_VIEW, uri)
    goToMarket.addFlags(
        Intent.FLAG_ACTIVITY_NO_HISTORY or Intent.FLAG_ACTIVITY_NEW_DOCUMENT or Intent.FLAG_ACTIVITY_MULTIPLE_TASK
    )
    try {
        startActivity(goToMarket)
    } catch (e: ActivityNotFoundException) {
        startActivity(
            Intent(
                Intent.ACTION_VIEW,
                Uri.parse("http://play.google.com/store/apps/details?id=${BuildConfig.APPLICATION_ID}")
            )
        )
    }
}


fun launchGooglePhotosPicker(callingActivity: ComponentActivity, result: (ActivityResult) -> Unit) {
    if (!isGooglePhotosInstalled(callingActivity, "com.google.android.apps.photos")) {
        //showMessage(callingActivity, "Google Photos not installed!")
        return
    }
    val intent = Intent()
    intent.action = Intent.ACTION_PICK
    intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, false)
    intent.type = "image/*"
    val resolveInfoList: List<ResolveInfo> =
        callingActivity.packageManager.queryIntentActivities(intent, 0)
    resolveInfoList.forEach { resol ->
        val packageName = resol.activityInfo.packageName
        if ("com.google.android.apps.photos" == packageName) {
            intent.component = ComponentName(packageName, resol.activityInfo?.name ?: "")
            callingActivity.startActivityWithResult(intent, result)
            return
        }
    }
}


fun isGooglePhotosInstalled(context: Context?, str: String?): Boolean {
    if (!(context == null || str == null)) {
        try {
            val applicationEnabledSetting = context.packageManager.getApplicationEnabledSetting(str)
            return applicationEnabledSetting == 0 || applicationEnabledSetting == 1
        } catch (e: IllegalArgumentException) {
            e.printStackTrace()
        } catch (th: Throwable) {
            th.printStackTrace()
        }
    }
    return false
}

inline fun <reified T : Parcelable> Intent.parcelable(key: String): T? = when {
    Build.VERSION.SDK_INT >= 33 -> getParcelableExtra(key, T::class.java)
    else -> @Suppress("DEPRECATION") getParcelableExtra(key) as? T
}

inline fun <reified T : Parcelable> Bundle.parcelable(key: String): T? = when {
    Build.VERSION.SDK_INT >= 33 -> getParcelable(key, T::class.java)
    else -> @Suppress("DEPRECATION") getParcelable(key) as? T
}

inline fun <reified T : Parcelable> Activity.getParcelable(): T? = when {
    Build.VERSION.SDK_INT >= 33 -> intent?.extras?.getParcelable(T::class.java.name, T::class.java)
    else -> @Suppress("DEPRECATION") intent?.extras?.getParcelable(T::class.java.name) as? T
}

inline fun <reified T : Parcelable> Bundle.parcelableArrayList(key: String): ArrayList<T>? = when {
    Build.VERSION.SDK_INT >= 33 -> getParcelableArrayList(key, T::class.java)
    else -> @Suppress("DEPRECATION") getParcelableArrayList(key)
}

inline fun <reified T : Parcelable> Intent.parcelableArrayList(key: String): ArrayList<T>? = when {
    Build.VERSION.SDK_INT >= 33 -> getParcelableArrayListExtra(key, T::class.java)
    else -> @Suppress("DEPRECATION") getParcelableArrayListExtra(key)
}

