package com.mycompany.pp_fp11;

/**
 *
 * @author Utilizador
 */
public class SizeSort extends AbstractInsertionSort {

    @Override
    protected boolean comesBefore(File a, File b) {
        return a.getSizeKB() > b.getSizeKB();
    }
}
