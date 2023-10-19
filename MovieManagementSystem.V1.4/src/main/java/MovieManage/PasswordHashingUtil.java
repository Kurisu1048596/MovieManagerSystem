package MovieManage;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.Base64;

public class PasswordHashingUtil {

    public static String hashPassword(String password) {
        // 生成随机的盐
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);

        // 设置迭代次数和密钥长度
        int iterations = 10000;
        int keyLength = 256;

        try {
            // 使用PBKDF2算法生成哈希值
            char[] passwordChars = password.toCharArray();
            KeySpec spec = new PBEKeySpec(passwordChars, salt, iterations, keyLength);
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hash = new byte[0];
            try {
                hash = factory.generateSecret(spec).getEncoded();
            } catch (InvalidKeySpecException e) {
                throw new RuntimeException(e);
            }

            // 将盐和哈希值存储在用户记录中，或者可以将它们合并为一个字符串返回
            String saltBase64 = Base64.getEncoder().encodeToString(salt);
            String hashBase64 = Base64.getEncoder().encodeToString(hash);

            // 返回加密后的密码（盐值和哈希值）
            return saltBase64 + "$" + hashBase64;
        } catch (NoSuchAlgorithmException e) {
            // 处理异常，通常需要记录错误日志或采取适当的措施
            e.printStackTrace();
            return null;
        }
    }
    public static boolean verifyPassword(String userInputPassword, String storedPasswordHash) {
        // 从数据库中获取的存储的密码哈希值（例如：从用户记录中获取）
        String[] parts = storedPasswordHash.split("\\$");
        if (parts.length != 2) {
            // 存储的密码哈希值格式不正确
            return false;
        }
        String storedSaltBase64 = parts[0];
        String storedHashBase64 = parts[1];

        // 将存储的盐和哈希值还原回字节数组
        byte[] storedSalt = Base64.getDecoder().decode(storedSaltBase64);
        byte[] storedHash = Base64.getDecoder().decode(storedHashBase64);

        // 使用存储的盐和用户输入的密码来计算哈希值
        try {
            int iterations = 10000;
            int keyLength = 256;
            char[] userInputPasswordChars = userInputPassword.toCharArray();
            KeySpec spec = new PBEKeySpec(userInputPasswordChars, storedSalt, iterations, keyLength);
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] computedHash = factory.generateSecret(spec).getEncoded();

            // 比较计算的哈希值和存储的哈希值是否一致
            return MessageDigest.isEqual(computedHash, storedHash);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            // 处理异常，通常需要记录错误日志或采取适当的措施
            e.printStackTrace();
            return false;
        }
    }
}