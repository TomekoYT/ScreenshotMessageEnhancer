package tomeko.screenshotmessageenhancer.config

import org.polyfrost.oneconfig.api.config.v1.Config
import org.polyfrost.oneconfig.api.config.v1.annotations.Info
import org.polyfrost.oneconfig.api.config.v1.annotations.MultiSelectDropdown
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch
import tomeko.screenshotmessageenhancer.utils.Constants

object ScreenshotMessageEnhancerConfig : Config(
    "${Constants.MOD_ID}.json",
    Constants.MOD_ICON,
    Constants.MOD_NAME,
    Category.QOL
) {
    fun register() {
        preload()
    }

    private const val CATEGORY_GENERAL = "General"

    private const val SUBCATEGORY_SCREENSHOT_MESSAGE = "Screenshot Message"

    @Switch(
        title =
            "Show Name",
        description = "Show screenshot name in the screenshot message",
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_SCREENSHOT_MESSAGE
    )
    var showName = false

    @Switch(
        title =
            "Show Copy Button",
        description = "Show copy button in the screenshot message",
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_SCREENSHOT_MESSAGE
    )
    var showCopyButton = true

    @Switch(
        title =
            "Show Open Button",
        description = "Show open button in the screenshot message",
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_SCREENSHOT_MESSAGE
    )
    var showOpenButton = true

    @Switch(
        title =
            "Show Open Folder Button",
        description = "Show open folder button in the screenshot message",
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_SCREENSHOT_MESSAGE
    )
    var showOpenFolderButton = true

    @Switch(
        title =
            "Show Delete Button",
        description = "Show delete button in the screenshot message",
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_SCREENSHOT_MESSAGE
    )
    var showDeleteButton = true

    @Switch(
        title =
            "Show Upload Button",
        description = "Show upload button in the screenshot message",
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_SCREENSHOT_MESSAGE
    )
    var showUploadButton = true

    private const val SUBCATEGORY_MISC = "Misc"

    @Switch(
        title =
            "Automatically Copy Screenshot",
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_MISC
    )
    var autoCopyScreenshot = false

    @Switch(
        title =
            "Screenshot Compression",
        description = "Compress screenshots without any quality loss",
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_MISC
    )
    var compressScreenshots = true


    private const val CATEGORY_DEBUG = "Debug"

    @Info(
        title =
            "Probably should stay disabled",
        category = CATEGORY_DEBUG
    )
    var debugModeInfo: Nothing? = null

    @Switch(
        title =
            "Debug Mode",
        category = CATEGORY_DEBUG
    )
    var debugModeEnabled: Boolean = false
}