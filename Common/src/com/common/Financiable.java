package com.common;

public interface Financiable {
	void financiar(double cantidad, int meses);

	default void calcularCuota(double cantidad, int meses) {
		double cuota = cantidad / meses;
		System.out.println("Cuota mensual: " + cuota + " €");
	}
}