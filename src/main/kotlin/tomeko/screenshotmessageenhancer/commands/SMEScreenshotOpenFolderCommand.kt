package tomeko.screenshotmessageenhancer.commands

//? if ornithe {
/*import org.polyfrost.oneconfig.api.commands.v1.CommandManager.literal
import org.polyfrost.oneconfig.internal.legacy.command.ClientCommandRegistrationCallback
*///?}
import tomeko.screenshotmessageenhancer.screenshots.ScreenshotManager
import tomeko.screenshotmessageenhancer.utils.Constants

object SMEScreenshotOpenFolderCommand
{
    fun register() {
        //? if ornithe {
        /*ClientCommandRegistrationCallback.EVENT.register { dispatcher, _ ->
            dispatcher.register(
                literal(Constants.SCREENSHOT_OPEN_FOLDER_COMMAND)
                    .executes {
                        ScreenshotManager.openScreenshotFolder()
                        1
                    }
            )
        }
        *///?}
    }

}