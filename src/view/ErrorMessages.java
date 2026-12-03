package view;

import java.sql.SQLException;

final class ErrorMessages {
	private ErrorMessages() {
	}

	static String describe(Exception e) {
		if (e instanceof NumberFormatException) {
			return "Error de dades: cal escriure un numero valid (" + e.getMessage() + ").";
		}
		if (e instanceof IllegalArgumentException) {
			return "Error de dades: " + e.getMessage();
		}
		if (e instanceof SQLException sqlException) {
			if (sqlException.getSQLState() == null) {
				return "Error en l'operacio: " + e.getMessage();
			}
			String type = isConnectionError(sqlException) ? "Error de connexio" : "Error SQL";
			return type + ": " + sqlException.getMessage() + " [SQLState " + sqlException.getSQLState() + "]";
		}
		return "Error en l'operacio: " + e.getMessage();
	}

	private static boolean isConnectionError(SQLException e) {
		String state = e.getSQLState();
		if (state != null && (state.startsWith("08") || state.startsWith("28"))) {
			return true;
		}
		return e.getErrorCode() == 90020 || e.getErrorCode() == 90146;
	}
}
