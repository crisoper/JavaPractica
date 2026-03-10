package com.practicajava;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceAutor {

	String nombre();
	String fecha();
	
}

