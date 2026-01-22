package org.example;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import static org.example.gerarQRCode.gerarQRCode;
import java.util.Scanner;

public class Main {
    static void main() {

        Scanner index = new Scanner(System.in);

        String content;
        String filePath = "./src/main/results/QrCode.jpg";
        int largura = 300;
        int altura = 300;

        System.out.println("Insira o link que desejado: ");
        content = index.nextLine();

        gerarQRCode(content,filePath,altura,largura);
        System.out.println("QR Code gerado!");

        }
    }

