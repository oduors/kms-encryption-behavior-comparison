import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.kms.KmsClient;
import software.amazon.awssdk.services.kms.model.EncryptRequest;
import software.amazon.awssdk.services.kms.model.EncryptResponse;
import software.amazon.awssdk.services.kms.model.DecryptRequest;
import software.amazon.awssdk.services.kms.model.DecryptResponse;

public class KmsEncryptTest {
    public static void main(String[] args) {
        KmsClient kmsClient = KmsClient.builder()
                .region(Region.US_EAST_1)  // Replace with your region
                .build();

        String keyId = "arn:aws:kms:<REGION>:<ACCOUNT_ID>:key/<KEY_ID>";
        String[] testStrings = {"test_string", "ABC123", "test"};

        for (String plaintext : testStrings) {
            try {
                EncryptRequest encryptRequest = EncryptRequest.builder()
                        .keyId(keyId)
                        .plaintext(SdkBytes.fromUtf8String(plaintext))
                        .encryptionAlgorithm("RSAES_OAEP_SHA_256")
                        .build();

                EncryptResponse encryptResponse = kmsClient.encrypt(encryptRequest);
                System.out.println("Encryption successful for: " + plaintext);
                System.out.println("Ciphertext size: " + encryptResponse.ciphertextBlob().asByteArray().length);

                DecryptRequest decryptRequest = DecryptRequest.builder()
                        .keyId(keyId)
                        .ciphertextBlob(encryptResponse.ciphertextBlob())
                        .encryptionAlgorithm("RSAES_OAEP_SHA_256")
                        .build();

                DecryptResponse decryptResponse = kmsClient.decrypt(decryptRequest);
                String decryptedText = decryptResponse.plaintext().asUtf8String();
                System.out.println("Decryption successful!");
                System.out.println("Decrypted text: " + decryptedText);
                System.out.println("Matches original: " + plaintext.equals(decryptedText));
                System.out.println();
            } catch (Exception e) {
                System.err.println("Operation failed for: " + plaintext);
                System.err.println("Error: " + e.getMessage());
                System.out.println();
            }
        }
    }
}
