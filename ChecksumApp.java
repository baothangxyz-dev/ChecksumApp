import java.nio.charset.StandardCharsets;

public class ChecksumApp {

    public static void main(String[] args) {
        // 1. Kiểm tra xem người dùng có truyền tham số vào chương trình không
        if (args.length == 0) {
            System.out.println("Ошибка: не передана входная строка через параметры запуска.");
            System.out.println("Пример использования: java ChecksumApp \"Пример строки\"");
            return;
        }

        // 2. Nối các tham số thành một chuỗi hoàn chỉnh (phòng trường hợp nhập không có dấu ngoặc kép)
        String inputString = String.join(" ", args);

        // 3. Gọi phương thức tính toán mã kiểm tra tổng (Checksum)
        int checksum = calculateChecksum(inputString);

        // 4. In kết quả ra màn hình (hệ thập phân DEC và hệ thập lục phân HEX)
        System.out.println("Входная строка: " + inputString);
        System.out.println("Контрольная сумма (DEC): " + checksum);
        System.out.printf("Контрольная сумма (HEX): 0x%02X%n", checksum);
    }

    /**
     * Phương thức tính tổng kiểm tra (Checksum) của chuỗi theo modulo 256.
     *
     * @param data Chuỗi đầu vào
     * @return Giá trị checksum từ 0 đến 255
     */
    public static int calculateChecksum(String data) {
        // Chuyển chuỗi sang mảng byte theo chuẩn UTF-8
        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
        int sum = 0;

        for (byte b : bytes) {
            // Lưu ý quan trọng trong Java: kiểu byte có dấu (từ -128 đến 127).
            // Phép toán (b & 0xFF) giúp chuyển byte sang số nguyên không dấu (từ 0 đến 255).
            sum = (sum + (b & 0xFF)) % 256;
        }

        return sum;
    }
}
