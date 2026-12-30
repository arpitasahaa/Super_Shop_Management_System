package GUI;

/** Shared checks for text typed into the forms. */
class InputCheck{
	// Text that can be saved: not empty, and no ';' (the field separator in the data files)
	static boolean isText(String s){
		return !s.trim().isEmpty() && !s.contains(";");
	}
	// Returns the number, or -1 if it is not a whole number of 0 or more
	static int wholeNumber(String s){
		try{
			int n = Integer.parseInt(s.trim());
			return n >= 0 ? n : -1;
		}
		catch(NumberFormatException e){
			return -1;
		}
	}
	// Returns the amount, or -1 if it is not a number greater than 0
	static double amount(String s){
		try{
			double d = Double.parseDouble(s.trim());
			return d > 0 && !Double.isInfinite(d) ? d : -1;
		}
		catch(NumberFormatException e){
			return -1;
		}
	}
}
