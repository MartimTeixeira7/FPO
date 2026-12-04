package com.mycompany.pp_fp11;

import java.util.Objects;

/**
 *
 * @author Utilizador
 */
public class File {

    private final String name;
    private final String extension;
    private final int sizeKB;
    private final int duration;

    
    public File(String name, String extension, int sizeKB, int duration) {
        this.name = Objects.requireNonNull(name, "O nome não pode ser null");
        this.extension = Objects.requireNonNull(extension, "A extensão não pode ser null");
        this.sizeKB = sizeKB;
        this.duration = duration;
    }

   
    public String getName() {
        return name;
    }

    
    public String getExtension() {
        return extension;
    }

    
    public int getSizeKB() {
        return sizeKB;
    }

    
    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return name + "." + extension + " [" + sizeKB + " KB, " + duration + " s]";
    }
}
