package com.sorald;

import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;

import javax.crypto.KeyAgreement;
import javax.crypto.spec.SecretKeySpec;

public class AESKeGenFromRSA {
    public static void main(String[] args) {
        try {
            KeyPairGenerator aliceGen = KeyPairGenerator.getInstance("RSA");
            KeyPair alicePair = aliceGen.generateKeyPair();
            PublicKey alicePub = alicePair.getPublic();
            PrivateKey alicePvt = alicePair.getPrivate();

            System.out.println();
            System.out.println("Alice Public: " + alicePub);
            System.out.println();
            System.out.println("Alice Private: " + alicePvt);

            KeyPairGenerator bobGen = KeyPairGenerator.getInstance("RSA");
            KeyPair bobPair = bobGen.generateKeyPair();
            PublicKey bobPub = bobPair.getPublic();
            PrivateKey bobPvt = bobPair.getPrivate();

            System.out.println();
            System.out.println("Bob Public: " + bobPub);
            System.out.println();
            System.out.println("Bob Private: " + bobPvt);

            KeyAgreement aliceAgreement = KeyAgreement.getInstance("DiffieHellman");
            aliceAgreement.init(alicePvt);
            aliceAgreement.doPhase(bobPub, true);
            byte[] aliceSecret = aliceAgreement.generateSecret();
            SecretKeySpec aliceAes = new SecretKeySpec(aliceSecret, "AES");

            KeyAgreement bobAgreement = KeyAgreement.getInstance("DiffieHellman");
            bobAgreement.init(bobPvt);
            bobAgreement.doPhase(alicePub, true);
            byte[] bobSecret = bobAgreement.generateSecret();
            SecretKeySpec bobAes = new SecretKeySpec(bobSecret, "AES");

            System.out.println();
            System.out.println(aliceAes.equals(bobAes));
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            e.printStackTrace();
        }
    }
}