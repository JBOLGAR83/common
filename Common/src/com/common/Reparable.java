package com.common;

public interface Reparable {
	void reparar();

	default void diagnosticar() {
		System.out.println("Diagnóstico general realizado.");
	}
}