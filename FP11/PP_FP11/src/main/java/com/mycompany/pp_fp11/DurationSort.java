package com.mycompany.pp_fp11;

/**
 *
 * @author Utilizador
 */
public class DurationSort extends AbstractInsertionSort {

    @Override
    protected boolean comesBefore(File a, File b) {
        return a.getDuration() < b.getDuration();
    }
}
