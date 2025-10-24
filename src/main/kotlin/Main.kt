package ru.netology

import kotlin.math.roundToInt

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    /**
     * Задача №2. Разная комиссия
     * --------------------------
     *
     * В прошлый раз мы рассматривали упрощённый вариант вычисления комиссии.
     * Давайте усложним задачу.
     * Теперь сумма комиссии будет зависеть ещё и от типа карты,
     * с которой мы переводим средства.
     *
     * За переводы с карты Mastercard комиссия не взимается,
     * пока не превышен месячный лимит в 75 000 руб.
     *
     * Если лимит превышен, комиссия составит 0,6% + 20 руб.
     *
     * За переводы с карты Visa комиссия составит 0,75%,
     * минимальная сумма комиссии 35 руб.
     *
     * За переводы с карты Мир комиссия не взимается.
     *
     * Кроме того, введём лимиты на суммы перевода за сутки и за месяц.
     *
     * Максимальная сумма перевода с одной карты:     *
     * 150 000 руб. в сутки
     * 600 000 руб. в месяц
     * Комиссия в лимитах не учитывается.
     *
     * Т. е. если пользователь решит перевести матери 150 000 руб.
     * с карты Mastercard впервые за месяц,
     * то его мать получит всю сумму, а комиссия будет удержана сверх этого.
     * Сумма комиссии составит 75 000 * 0,006 + 20 = 470 руб.
     * (т. к. с первых 75 000 руб. комиссия не взимается).
     *
     * Напишите алгоритм расчёта в виде функции, передавая в функцию:
     *
     * тип карты (по умолчанию Мир);
     * сумму предыдущих переводов в этом месяце (по умолчанию 0 рублей);
     * сумму совершаемого перевода.
     *
     * В случае превышения какого-либо из лимитов операция должна блокироваться.
     *
     * Итог: у вас должен быть репозиторий на GitHub, в котором будет ваш Gradle-проект.
     */


    /**
     * Задача №1. Денежные переводы
     * -----------------------------
     *
     * Мы решили дать пользователям нашей социальной сети возможность
     * отправлять друг другу денежные переводы.
     * Система будет удерживать комиссию 0.75 %,
     * при этом минимальная комиссия составит 35 рублей.
     *
     */
    var amount: Int = 150_000
    var previousTransfers = 0
    var cardType = "Mastercard"
    var fee = cardFee(amount, previousTransfers, cardType)
    //println(fee)
    println("\nКомиссия по карте $cardType с суммы $amount руб., учитывая предыдущие переводы в $previousTransfers руб., составит ${fee.roundToInt()} руб.")


    amount = 60_000
    previousTransfers = 20_000
    fee = cardFee(amount, previousTransfers, cardType)
    if (fee >= 0) {
        println("\nКомиссия по карте $cardType с суммы $amount руб., учитывая предыдущие переводы в $previousTransfers руб., составит ${fee.roundToInt()} руб.")
    } else {
        println("Ошибка")
    }


    val feeError = cardFee(amount = 1_500_000)
    print("Ошибка. Функция вернула: $feeError")

}

fun cardFee(amount: Int, previousTransferSum: Int = 0, cardType: String = "MИР"): Float {
    // Теперь сумма комиссии будет зависеть ещё и от типа карты,
    // с которой мы переводим средства.
    // возможные варианты карт: Mastercard, Visa. По умолчанию - МИР
    val monthTransferSum = 600_000
    val dayTransferSum = 150_000
    val feeVisaPercent = 0.75f // комиссионный процент 0.75% для карт Visa
    val feeMastercardPercent = 0.6f // комиссионный процент 0.6% для карт Mastercard
    val feeThresholdMaster = 75_000 // порог, после которого начинается комиссия для Mastercard
    val minVisaFee = 35f // минимальная комиссия за перевод для карт Visa
    val feeVisa: Float = (amount * feeVisaPercent) / 100f// рассчёт суммы комиссии для Visa
    var transferFee = 0.0f

    if (!(previousTransferSum + amount > monthTransferSum)) {
        if (!(previousTransferSum + amount > dayTransferSum)) {
            when (cardType) {
                "МИР" ->  transferFee = 0.0f  // нет комиссии
                "Visa" -> transferFee = if (feeVisa > minVisaFee) feeVisa else minVisaFee
                "Mastercard" -> when {
                    (previousTransferSum + amount <= feeThresholdMaster) -> transferFee = 0.0f // нет комиссии
                    (previousTransferSum + amount > feeThresholdMaster) -> transferFee = (((previousTransferSum + amount) - feeThresholdMaster) * feeMastercardPercent) / 100 + 20
                    (previousTransferSum > feeThresholdMaster && amount > 0) -> transferFee = (amount * feeMastercardPercent) / 100 + 20
                }
            }
        } else {
            println("\nВы превысили дневную сумму переводов в $dayTransferSum руб. Комиссия не рассчитана")
            return -1.0f
        }
        //println("Комиссия с суммы $amount руб., учитывая предыдущие переводы в $previousTransferSum руб. составит ${transferFee.roundToInt()}")
        return transferFee
    } else {
        println("\nВы превысили месячную сумму переводов в $monthTransferSum руб. Комиссия не рассчитана.")
    }
    return -1.0f // в случае превышения лимитов выводим отрицательную комиссию. Это будет указанием об ошибке
}