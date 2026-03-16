package beldex;

import java.util.*;
import java.math.BigInteger;
import org.bouncycastle.crypto.digests.KeccakDigest;

public class address {

    public static final String NET_MAIN = "main";
    public static final String NET_DEV = "dev";
    public static final String NET_TEST = "test";
    
    public static final int[] MASTERADDR_NETBYTES = {0xd1, 53, 24};
    public static final int[] SUBADDR_NETBYTES = {42, 63, 36};
    public static final int[] INTADDR_NETBYTES = {19, 54, 25};

    public static final String ALPHABET =
            "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz";

    public static final Map<Character, Integer> alphabetMap = new HashMap<>();

    static {
        for (int i = 0; i < ALPHABET.length(); i++) {
            alphabetMap.put(ALPHABET.charAt(i), i);
        }
    }

    public static final int[] ENCODED_BLOCK_SIZES = {0, 2, 3, 5, 6, 7, 9, 10, 11};
    public static final int FULL_BLOCK_SIZE = 8;
    public static final int FULL_ENCODED_BLOCK_SIZE = 11;

    public byte[] cnFastHash(byte[] data) {
        KeccakDigest digest = new KeccakDigest(256);
        digest.update(data, 0, data.length);
        byte[] out = new byte[digest.getDigestSize()];
        digest.doFinal(out, 0);
        return out;
    }

    public byte[] decodeBlock(byte[] data, int size) {
        BigInteger num = BigInteger.ZERO;
        BigInteger base = BigInteger.valueOf(58);
        for (int i = 0; i < data.length; i++) {
            Integer val = alphabetMap.get((char) data[i]);
            if (val == null)
                throw new RuntimeException("Invalid Base58 char");
            num = num.multiply(base).add(BigInteger.valueOf(val));
        }
        byte[] res = new byte[size];
        BigInteger two56 = BigInteger.valueOf(256);
        for (int i = size - 1; i >= 0; i--) {
            res[i] = num.mod(two56).byteValue();
            num = num.divide(two56);
        }
        return res;
    }

    public byte[] cnBase58Decode(String input) {
        List<byte[]> out = new ArrayList<>();
        for (int i = 0; i < input.length();) {
            int remain = input.length() - i;
            if (remain >= FULL_ENCODED_BLOCK_SIZE) {
                out.add(decodeBlock(input.substring(i, i + FULL_ENCODED_BLOCK_SIZE).getBytes(), FULL_BLOCK_SIZE));
                i += FULL_ENCODED_BLOCK_SIZE;
            } else {
                int size = -1;
                for (int j = 0; j < ENCODED_BLOCK_SIZES.length; j++)
                    if (ENCODED_BLOCK_SIZES[j] == remain) size = j;
                if (size <= 0) throw new RuntimeException("Invalid block");
                out.add(decodeBlock(input.substring(i).getBytes(), size));
                break;
            }
        }
        int len = out.stream().mapToInt(a -> a.length).sum();
        byte[] res = new byte[len];
        int pos = 0;
        for (byte[] a : out) {
            System.arraycopy(a, 0, res, pos, a.length);
            pos += a.length;
        }
        return res;
    }

    public boolean validateAddress(String addr) {
        try {
            byte[] decoded = cnBase58Decode(addr);
            byte[] body = Arrays.copyOfRange(decoded, 0, decoded.length - 4);
            byte[] checksum = Arrays.copyOfRange(decoded, decoded.length - 4, decoded.length);
            byte[] hash = cnFastHash(body);
            for (int i = 0; i < 4; i++)
                if (hash[i] != checksum[i])
                    return false;
            int prefix = body[0] & 0xFF;
            for (int p : MASTERADDR_NETBYTES)
                if (prefix == p) return true;
            for (int p : SUBADDR_NETBYTES)
                if (prefix == p) return true;
            for (int p : INTADDR_NETBYTES)
                if (prefix == p) return true;
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public String getNetworkType(String addr) {
        try {
            byte[] decoded = cnBase58Decode(addr);
            int prefix = decoded[0] & 0xFF;
            for (int p : MASTERADDR_NETBYTES) if (prefix == p) return NET_MAIN;
            for (int p : SUBADDR_NETBYTES) if (prefix == p) return NET_TEST;
            for (int p : INTADDR_NETBYTES) if (prefix == p) return NET_DEV;
            return "Unknown";
        } catch (Exception e) {
            return "Invalid";
        }
    }
}