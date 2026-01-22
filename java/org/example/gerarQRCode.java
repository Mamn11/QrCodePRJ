package org.example;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;

public class gerarQRCode {

    public static void gerarQRCode(String texto, String caminho, int largura, int altura){

        try{

            BitMatrix matrix = new MultiFormatWriter().encode(texto, BarcodeFormat.QR_CODE,largura,altura);


            Path path = FileSystems.getDefault().getPath(caminho);
            MatrixToImageWriter.writeToPath(matrix,"PNG",path);

        }catch (Exception e){
            System.err.println("Erro ao Gerar QR code"+e.getMessage());
        }

    }
}
