package com.outfit7.util;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class Scripts {
    public static final String PSF_STRING = "String ";

    public static void main(String[] args) {
        if (args.length == 3) {
            outputFileNames(args[0], Boolean.parseBoolean(args[1]), Boolean.parseBoolean(args[2]));
        } else {
            outputFileNames(args[0]);
        }
    }

    public static void outputFileNames(String pathToFiles) {
        outputFileNames(pathToFiles, false, false);
    }

    public static void outputFileNames(String pathToFiles, boolean dirsOnly, boolean filesOnly) {
        File fileList = new File(pathToFiles);
        if (!fileList.exists()) {
            System.out.println("The given path does not exist!");
            return;
        }
        for (File file : fileList.listFiles()) {
            if ((!dirsOnly || file.isDirectory()) && (!filesOnly || file.isFile())) {
                String filename = file.getName();
                StringBuffer stringBuffer = new StringBuffer(PSF_STRING);
                char previousChar = filename.charAt(0);
                stringBuffer.append(Character.toUpperCase(filename.charAt(0)));
                int filenameLength = file.isFile() ? filename.length() - 4 : filename.length();
                for (int i = 1; i < filenameLength; i++) {
                    char currentChar = filename.charAt(i);
                    if (Character.isLetter(previousChar) && Character.isDigit(currentChar)) {
                        stringBuffer.append("_");
                    } else if (Character.isLetter(currentChar) && Character.isLetter(previousChar) && Character.isUpperCase(currentChar)) {
                        stringBuffer.append("_");
                    }
                    stringBuffer.append(Character.toUpperCase(currentChar));
                    previousChar = currentChar;
                }
                stringBuffer.append(" = \"" + filename.substring(0, filenameLength) + "\";");
                System.out.println(stringBuffer.toString());
            }
        }
    }
}
