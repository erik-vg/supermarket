package code.erik.supermarket.exception;

public class ResourceNotFoundException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3937672804210539966L;

	public ResourceNotFoundException(String message) {
		super(message);
	}

}
