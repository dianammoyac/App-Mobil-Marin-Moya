package com.example.applicationlistview;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.example.applicationlistview.Util.Validator;

import org.junit.Test;

public class ValidatorTest {

    @Test
    public void notEmpty_conTexto_retornaTrue() {
        assertTrue(Validator.notEmpty("Hola"));
    }

    @Test
    public void notEmpty_vacio_retornaFalse() {
        assertFalse(Validator.notEmpty(""));
        assertFalse(Validator.notEmpty("   "));
        assertFalse(Validator.notEmpty(null));
    }

    @Test
    public void emailValido_retornaTrue() {
        assertTrue(Validator.isEmailValid("correo@dominio.com"));
    }

    @Test
    public void emailInvalido_retornaFalse() {
        assertFalse(Validator.isEmailValid("correo@"));
        assertFalse(Validator.isEmailValid("correo.com"));
        assertFalse(Validator.isEmailValid(null));
    }
}
