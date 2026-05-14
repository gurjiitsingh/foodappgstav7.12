package com.it10x.foodappgstav7_12.ui.settings

import com.it10x.foodappgstav7_12.data.PrinterConfig
import com.it10x.foodappgstav7_12.data.PrinterRole

data class PrinterSettingsState(
    val printers: Map<PrinterRole, PrinterConfig> = emptyMap()
)
