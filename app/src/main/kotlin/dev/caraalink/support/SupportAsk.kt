package dev.caraalink.support

/** Where support goes, and when the monthly asks are due. */
object SupportAsk {
    const val KO_FI_URL = "https://ko-fi.com/freddqr"
    const val MERCADO_PAGO_URL = "https://mpago.la/1sTFcsQ"
    const val CLABE = "012840015115903219"
    const val INTERVAL_MS = 30L * 24 * 60 * 60 * 1000
    // Weekly on the car: drivers who never open the app only get asked there.
    const val CAR_PAGE_INTERVAL_MS = 7L * 24 * 60 * 60 * 1000

    /** A clock moved backwards counts as due, so a wrong date can't silence the ask for months. */
    fun isDue(helped: Boolean, supported: Boolean, lastShownAt: Long, now: Long, interval: Long = INTERVAL_MS): Boolean =
        helped && !supported && (lastShownAt == 0L || now < lastShownAt || now - lastShownAt >= interval)
}
