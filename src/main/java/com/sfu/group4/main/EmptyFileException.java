package com.sfu.group4.main;
/**
 * Represents an exception that is thrown when an attempt is made to
 * read from an empty file. This exception is used to signal errors in
 * file handling operations where the file is expected to contain data but
 * is found to be empty.
 */
class EmptyFileException extends Exception {

    /**
     * Constructs an {@code EmptyFileException} with a detailed message.
     * The message provides a description of the error encountered.
     *
     * @param s A {@link String} containing a message about the cause
     *          of the exception.
     */
    public EmptyFileException(String s) {
        super(s);
    }
}
