package controller;

public class RecursividadeL204Controller {
	
	public int FatDuplo(int n) {
		if (n == 1) {
			return 1;
		}
		else {
			return n * FatDuplo(n - 2);
		}
	}

}
