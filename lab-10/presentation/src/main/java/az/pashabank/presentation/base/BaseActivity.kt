package az.pashabank.presentation.base

import android.content.Context
import android.content.Intent
import androidx.annotation.LayoutRes
import androidx.appcompat.app.AppCompatActivity
import org.koin.android.ext.android.inject

abstract class BaseActivity(@LayoutRes contentLayoutId: Int) : AppCompatActivity(contentLayoutId) {

    private val languageWrapper by inject<LanguageContextWrapper>()

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(languageWrapper.applyLanguage(base))
    }

    @Deprecated("This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      with the appropriate {@link ActivityResultContract} and handling the result in the\n      {@link ActivityResultCallback#onActivityResult(Object) callback}.")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        supportFragmentManager.fragments.forEach { fragment ->
            fragment.onActivityResult(requestCode, resultCode, data)
            fragment.childFragmentManager.fragments.forEach { childFragment ->
                childFragment.onActivityResult(requestCode, resultCode, data)
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)

        supportFragmentManager.fragments.forEach { fragment ->
            if (fragment is BaseFragment<*, *, *, *>) {
                fragment.onNewIntent(intent)
            }
            fragment.childFragmentManager.fragments.forEach { childFragment ->
                if (childFragment is BaseFragment<*, *, *, *>) {
                    childFragment.onNewIntent(intent)
                }
            }
        }
    }
}