package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.Statement;
import java.util.ArrayList;

import model.Amount;
import model.Product;

public class ProductDaoImplJDBC implements ProductDao {
	private static final String DEFAULT_DB_URL = "jdbc:h2:./data/computercenter_v1_starter;AUTO_SERVER=FALSE";
	private static final String DEFAULT_USER = "sa";
	private static final String DEFAULT_PASSWORD = "";

	private Connection conn;

	@Override
	public void connect() throws SQLException {
		String url = System.getProperty("computercenter.db.url", DEFAULT_DB_URL);
		String user = System.getProperty("computercenter.db.user", DEFAULT_USER);
		String password = System.getProperty("computercenter.db.password", DEFAULT_PASSWORD);

		conn = DriverManager.getConnection(url, user, password);
	}

	@Override
	public void disconnect() throws SQLException {
		if (conn != null && !conn.isClosed()) {
			conn.close();
		}
	}

	@Override
	public void initSchema() throws SQLException {
		try (Statement statement = requireConnection().createStatement()) {
			statement.executeUpdate("CREATE TABLE IF NOT EXISTS products ("
					+ "id IDENTITY PRIMARY KEY, "
					+ "name VARCHAR(80) NOT NULL UNIQUE, "
					+ "wholesaler_price DECIMAL(10,2) NOT NULL, "
					+ "available BOOLEAN NOT NULL, "
					+ "stock INT NOT NULL)");

			statement.executeUpdate("CREATE TABLE IF NOT EXISTS inventory_history ("
					+ "id IDENTITY PRIMARY KEY, "
					+ "product_id BIGINT NOT NULL, "
					+ "action VARCHAR(40) NOT NULL, "
					+ "quantity INT NOT NULL, "
					+ "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
					+ "FOREIGN KEY (product_id) REFERENCES products(id))");

			statement.executeUpdate("CREATE ALIAS IF NOT EXISTS STOCK_ALERT_LIMIT "
					+ "FOR 'dao.ProductDaoImplJDBC.stockAlertLimit'");

			boolean empty;
			try (ResultSet resultSet = statement.executeQuery("SELECT COUNT(*) FROM products")) {
				resultSet.next();
				empty = resultSet.getInt(1) == 0;
			}

			if (empty) {
				statement.executeUpdate("INSERT INTO products(name, wholesaler_price, available, stock) VALUES "
						+ "('SSD 1TB', 60.00, TRUE, 8), "
						+ "('RAM 32GB', 90.50, TRUE, 3), "
						+ "('Teclat mecanic', 45.00, TRUE, 6)");
			}
		}
	}

	@Override
	public ArrayList<Product> getInventory() throws SQLException {
		String sql = "SELECT id, name, wholesaler_price, available, stock FROM products ORDER BY name";
		ArrayList<Product> inventory = new ArrayList<>();
		try (PreparedStatement statement = requireConnection().prepareStatement(sql);
				ResultSet resultSet = statement.executeQuery()) {
			while (resultSet.next()) {
				inventory.add(mapProduct(resultSet));
			}
		}
		return inventory;
	}

	@Override
	public Product findProductByName(String name) throws SQLException {
		String sql = "SELECT id, name, wholesaler_price, available, stock FROM products WHERE name = ?";
		try (PreparedStatement statement = requireConnection().prepareStatement(sql)) {
			statement.setString(1, name);
			try (ResultSet resultSet = statement.executeQuery()) {
				return resultSet.next() ? mapProduct(resultSet) : null;
			}
		}
	}

	@Override
	public int insertProduct(Product product) throws SQLException {
		String sql = "INSERT INTO products(name, wholesaler_price, available, stock) VALUES (?, ?, ?, ?)";
		try (PreparedStatement statement = requireConnection().prepareStatement(sql)) {
			statement.setString(1, product.getName());
			statement.setDouble(2, product.getWholesalerPrice().getValue());
			statement.setBoolean(3, product.isAvailable());
			statement.setInt(4, product.getStock());
			return statement.executeUpdate();
		}
	}

	@Override
	public int updateStock(String name, int newStock) throws SQLException {
		String sql = "UPDATE products SET stock = ?, available = ? WHERE name = ?";
		try (PreparedStatement statement = requireConnection().prepareStatement(sql)) {
			statement.setInt(1, newStock);
			statement.setBoolean(2, newStock > 0);
			statement.setString(3, name);
			return statement.executeUpdate();
		}
	}

	@Override
	public int deleteProduct(String name) throws SQLException {
		String sql = "DELETE FROM products WHERE name = ?";
		try (PreparedStatement statement = requireConnection().prepareStatement(sql)) {
			statement.setString(1, name);
			return statement.executeUpdate();
		} catch (SQLException e) {
			if ("23503".equals(e.getSQLState())) {
				throw new SQLException("No es pot eliminar el producte '" + name
						+ "' perque te historial a inventory_history.", e.getSQLState(), e);
			}
			throw e;
		}
	}

	@Override
	public void registerStockChange(String name, int unitsToAdd) throws SQLException {
		Connection connection = requireConnection();
		boolean previousAutoCommit = connection.getAutoCommit();
		connection.setAutoCommit(false);
		try {
			Product product = findProductByName(name);
			if (product == null) {
				throw new SQLException("No existeix cap producte amb el nom '" + name + "'.");
			}

			int newStock = product.getStock() + unitsToAdd;
			if (newStock < 0) {
				throw new SQLException("L'estoc de '" + name + "' no pot quedar negatiu (estoc actual: "
						+ product.getStock() + ").");
			}

			String updateSql = "UPDATE products SET stock = ?, available = ? WHERE id = ?";
			try (PreparedStatement statement = connection.prepareStatement(updateSql)) {
				statement.setInt(1, newStock);
				statement.setBoolean(2, newStock > 0);
				statement.setInt(3, product.getId());
				statement.executeUpdate();
			}

			String historySql = "INSERT INTO inventory_history(product_id, action, quantity) VALUES (?, ?, ?)";
			try (PreparedStatement statement = connection.prepareStatement(historySql)) {
				statement.setInt(1, product.getId());
				statement.setString(2, unitsToAdd > 0 ? "ENTRADA" : "SORTIDA");
				statement.setInt(3, Math.abs(unitsToAdd));
				statement.executeUpdate();
			}

			connection.commit();
		} catch (SQLException | RuntimeException e) {
			connection.rollback();
			throw e;
		} finally {
			connection.setAutoCommit(previousAutoCommit);
		}
	}

	@Override
	public boolean evaluateStockAlertWithProcedure(int stock) throws SQLException {
		// TODO RA2-ISSUE-10: cridar STOCK_ALERT_LIMIT amb CallableStatement i parametre d'entrada.
		throw pending("RA2-ISSUE-10 pendent: implementa procediment o alias amb CallableStatement.");
	}

	public static int stockAlertLimit(int stock) {
		return stock < 5 ? 1 : 0;
	}

	private Product mapProduct(ResultSet resultSet) throws SQLException {
		Product product = new Product(resultSet.getString("name"),
				new Amount(resultSet.getDouble("wholesaler_price")),
				resultSet.getBoolean("available"), resultSet.getInt("stock"));
		product.setId(resultSet.getInt("id"));
		return product;
	}

	private SQLFeatureNotSupportedException pending(String message) {
		return new SQLFeatureNotSupportedException(message);
	}

	@SuppressWarnings("unused")
	private Connection requireConnection() throws SQLException {
		if (conn == null || conn.isClosed()) {
			throw new SQLException("Connexio no disponible. Revisa RA2-ISSUE-02.");
		}
		return conn;
	}
}
