package com.mycompany.pp_fp11;

/**
 *
 * @author Utilizador
 */
public class NameSort extends AbstractInsertionSort {

    @Override
    protected boolean comesBefore(File a, File b) {
        return a.getName().compareToIgnoreCase(b.getName()) < 0;
    }
}
