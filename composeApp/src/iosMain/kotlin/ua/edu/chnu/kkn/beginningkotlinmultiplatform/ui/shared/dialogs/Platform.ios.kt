package ua.edu.chnu.kkn.beginningkotlinmultiplatform.ui.shared.dialogs

import platform.UIKit.UIDevice
import ua.edu.chnu.kkn.beginningkotlinmultiplatform.Platform

class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

actual fun getPlatform(): Platform = IOSPlatform()