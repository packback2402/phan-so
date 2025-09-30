import kotlin.math.abs

// Lớp Fraction đại diện cho một phân số
data class Fraction(var numerator: Int, var denominator: Int) {

    // Phương thức nhập phân số
    fun input() {
        do {
            println("Nhập tử số: ")
            numerator = readLine()?.toInt() ?: 0  // Xử lý nhập liệu và giá trị mặc định là 0
            println("Nhập mẫu số: ")
            denominator = readLine()?.toInt() ?: 0  // Xử lý nhập liệu và giá trị mặc định là 0

            if (denominator == 0) {
                println("Mẫu số không thể là 0, vui lòng nhập lại!")
            }
        } while (denominator == 0)
    }

    // Phương thức in phân số
    fun printFraction() {
        println("$numerator/$denominator")
    }

    // Phương thức tối giản phân số
    fun simplify() {
        val gcd = gcd(numerator, denominator)
        numerator /= gcd
        denominator /= gcd
    }

    // Phương thức tính ước chung lớn nhất (GCD)
    private fun gcd(a: Int, b: Int): Int {
        return if (b == 0) a else gcd(b, a % b)
    }

    // Phương thức so sánh phân số với phân số khác
    fun compareTo(other: Fraction): Int {
        val thisValue = numerator.toDouble() / denominator
        val otherValue = other.numerator.toDouble() / other.denominator

        return when {
            thisValue < otherValue -> -1
            thisValue > otherValue -> 1
            else -> 0
        }
    }

    // Phương thức tính tổng với phân số khác
    fun add(other: Fraction): Fraction {
        val newNumerator = this.numerator * other.denominator + other.numerator * this.denominator
        val newDenominator = this.denominator * other.denominator
        return Fraction(newNumerator, newDenominator)
    }

    // Phương thức tính giá trị phân số dưới dạng số thực
    fun getValue(): Double {
        return numerator.toDouble() / denominator
    }
}

// Hàm main để thực hiện các yêu cầu
fun main() {
    val fractions = mutableListOf<Fraction>()

    // Nhập mảng phân số
    println("Nhập số lượng phân số: ")
    val n = readLine()?.toInt() ?: 0

    for (i in 1..n) {
        println("Nhập phân số thứ $i:")
        val fraction = Fraction(0, 0)
        fraction.input()
        fractions.add(fraction)
    }

    // In mảng phân số vừa nhập
    println("Mảng phân số vừa nhập:")
    fractions.forEach { it.printFraction() }

    // Tối giản mảng phân số và in ra kết quả
    println("Mảng phân số sau khi tối giản:")
    fractions.forEach {
        it.simplify()
        it.printFraction()
    }

    // Tính tổng các phân số
    var total = Fraction(0, 1)
    fractions.forEach {
        total = total.add(it)
    }
    println("Tổng các phân số là: ${total.numerator}/${total.denominator}")
    total.simplify()
    total.printFraction()

    // Tìm phân số có giá trị lớn nhất
    val maxFraction = fractions.maxOfOrNull { it.getValue() }
    println("Phân số có giá trị lớn nhất: ")
    maxFraction?.printFraction()

    // Sắp xếp mảng phân số theo thứ tự giảm dần
    fractions.sortByDescending { it.getValue() }
    println("Mảng phân số sau khi sắp xếp giảm dần:")
    fractions.forEach { it.printFraction() }
}
