package dao;
import java.sql.*;
import util.DBConnection;
import java.util.ArrayList;
import java.util.List;
import model.ParticipantFullData;


public class ParticipantDAO 
{
    
    public static Integer loginP(String phone, String ppassword) {

    String sql = "SELECT participant_id FROM Participant WHERE phone = ? AND ppassword = ?";

    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, phone);
        pstmt.setString(2, ppassword);

        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            return rs.getInt("participant_id");
        }

    } catch (SQLException e) {
        System.out.println("Ошибка авторизации: " + e.getMessage());
    }

    return null;
    }
    
    public static boolean registerP(String fullName, String passportData,
                                String phone, String email, String password) {

    String sql = "INSERT INTO Participant (full_name, passport_data, phone, email, ppassword) " +
                 "VALUES (?, ?, ?, ?, ?)";

    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, fullName);
        pstmt.setString(2, passportData);
        pstmt.setString(3, phone);
        pstmt.setString(4, email);
        pstmt.setString(5, password);

        pstmt.executeUpdate();
        return true;

    } catch (SQLException e) {
        System.out.println("Ошибка регистрации: " + e.getMessage());
        return false;
    }
}
    public static List<ParticipantFullData> searchParticipant(String fullName) {
    List<ParticipantFullData> result = new ArrayList<>();
    String sql = """
        SELECT 
            p.participant_id,
            p.full_name,
            p.phone,
            p.email,
            ps.payment_system_name,
            b.bank_name,
            a.account_number,
            a.begin_date,
            c.pan,
            c.expiration_date
        FROM Participant p
        LEFT JOIN Account a ON p.participant_id = a.participant_id
        LEFT JOIN Bank b ON a.bank_id = b.bank_id
        LEFT JOIN Card c ON a.card_id = c.card_id
        LEFT JOIN Payment_system ps ON c.payment_system_id = ps.payment_system_id
        WHERE p.full_name = ?
        """;

    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, fullName);
        try (ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                ParticipantFullData data = new ParticipantFullData();
                data.setParticipantId(rs.getInt("participant_id"));
                data.setFullName(rs.getString("full_name"));
                data.setPhone(rs.getString("phone"));
                data.setEmail(rs.getString("email"));
                data.setPaymentSystemName(rs.getString("payment_system_name"));
                data.setBankName(rs.getString("bank_name"));
                data.setAccountNumber(rs.getString("account_number"));
                data.setBeginDate(rs.getString("begin_date"));
                data.setPan(rs.getString("pan"));
                data.setExpirationDate(rs.getString("expiration_date"));
                result.add(data);
            }
        }
    } catch (SQLException e) {
        System.out.println("Ошибка поиска: " + e.getMessage());
        e.printStackTrace();
    }
    return result;
}
    
    public static List<String> getAllParticipantNames() {
    List<String> names = new ArrayList<>();
    String sql = "SELECT full_name FROM Participant";

    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {
            names.add(rs.getString("full_name"));
        }

    } catch (SQLException e) {
        System.out.println("Ошибка загрузки ФИО: " + e.getMessage());
    }

    return names;
}
    

   public static List<ParticipantFullData> getAllParticipantsFullData() {
    String sql = "SELECT p.participant_id, p.full_name, p.phone, p.email, " +
                 "ps.payment_system_name, b.bank_name, " +
                 "a.account_number, a.begin_date, " +
                 "c.pan, c.expiration_date " +
                 "FROM participant p " +
                 "LEFT JOIN account a ON p.participant_id = a.participant_id " +
                 "LEFT JOIN card c ON a.card_id = c.card_id " +   // ИСПРАВЛЕНО
                 "LEFT JOIN payment_system ps ON c.payment_system_id = ps.payment_system_id " +
                 "LEFT JOIN bank b ON a.bank_id = b.bank_id";

    List<ParticipantFullData> list = new ArrayList<>();

    try (Connection conn = DBConnection.connect();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            ParticipantFullData data = new ParticipantFullData();            
            data.setParticipantId(rs.getInt("participant_id"));
            data.setFullName(rs.getString("full_name"));
            data.setPhone(rs.getString("phone"));
            data.setEmail(rs.getString("email"));
            data.setPaymentSystemName(rs.getString("payment_system_name"));
            data.setBankName(rs.getString("bank_name"));
            data.setAccountNumber(rs.getString("account_number"));
            data.setBeginDate(rs.getString("begin_date"));
            data.setPan(rs.getString("pan"));
            data.setExpirationDate(rs.getString("expiration_date"));
            list.add(data);
        }
    } catch (Exception e) {
        e.printStackTrace();
        // Покажем сообщение об ошибке (можно заменить на логирование)
        javax.swing.JOptionPane.showMessageDialog(null,
            "Ошибка загрузки данных: " + e.getMessage(),
            "Ошибка БД",
            javax.swing.JOptionPane.ERROR_MESSAGE);
    }
    return list;
}
    public static ResultSet getParticipantFullData(int participantId) {

    String sql = """
        SELECT 
            p.full_name,

            a.account_id,
            a.account_number,
            a.begin_date,
            at.account_type_name,
            at.description,
            ai.identificator_name AS acc_status,
            a.identificator_id AS acc_ident_id,

            c.card_id,
            c.pan,
            c.cvc,
            c.expiration_date,
            ci.identificator_name AS card_status,
            c.identificator_id AS card_ident_id

        FROM Participant p
        LEFT JOIN Account a ON p.participant_id = a.participant_id
        LEFT JOIN Account_type at ON a.account_type_id = at.account_type_id
        LEFT JOIN Identificator ai ON a.identificator_id = ai.identificator_id

        LEFT JOIN Card c ON a.card_id = c.card_id
        LEFT JOIN Identificator ci ON c.identificator_id = ci.identificator_id

        WHERE p.participant_id = ?
        """;

    Connection conn = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    
    try {
        conn = DBConnection.connect();
        pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, participantId);
        rs = pstmt.executeQuery();
        return rs; 
    } catch (SQLException e) {
        System.out.println("Ошибка загрузки данных: " + e.getMessage());
        try {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
    public static void closeCard(int cardId) {

    String sql = "UPDATE Card SET identificator_id = 2 WHERE card_id = ?";

    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, cardId);
        pstmt.executeUpdate();

    } catch (SQLException e) {
        System.out.println("Ошибка закрытия карты: " + e.getMessage());
    }
}
    public static void closeAccount(int accountId) {

    String sql = "UPDATE Account SET identificator_id = 2 WHERE account_id = ?";

    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, accountId);
        pstmt.executeUpdate();

    } catch (SQLException e) {
        System.out.println("Ошибка закрытия счета: " + e.getMessage());
    }
}
   public static boolean createCardForParticipant(int participantId) {
   String insertCard = """
        INSERT INTO Card (pan, cvc, expiration_date, identificator_id, payment_system_id)
        VALUES (?, ?, ?, 4, 1)
    """;

    String updateAccount = """
        UPDATE Account
        SET card_id = ?
        WHERE account_id = ?
    """;

    Connection conn = null;

    try {
        conn = DBConnection.connect();
        if (conn == null) {
            throw new SQLException("Не удалось подключиться к базе данных");
        }

        conn.setAutoCommit(false);

   
        int accountId = -1;
        try (PreparedStatement accCheck = conn.prepareStatement("SELECT account_id FROM Account WHERE participant_id = ?")) {
            accCheck.setInt(1, participantId);
            try (ResultSet rs = accCheck.executeQuery()) {
                if (rs.next()) {
                    accountId = rs.getInt("account_id");
                } else {
                    throw new SQLException("У пользователя нет активного счета");
                }
            }
        }

        String pan = generatePan();
        int cvc = (int)(Math.random() * 900 + 100);
        String exp = generateExpirationDate();

        int cardId;
        try (PreparedStatement cardStmt = conn.prepareStatement(insertCard, Statement.RETURN_GENERATED_KEYS)) {
            cardStmt.setString(1, pan);
            cardStmt.setInt(2, cvc);
            cardStmt.setString(3, exp);
            int inserted = cardStmt.executeUpdate();
            if (inserted == 0) throw new SQLException("Не удалось вставить карту");

            try (ResultSet keys = cardStmt.getGeneratedKeys()) {
                if (keys.next()) {
                    cardId = keys.getInt(1);
                } else {
                    throw new SQLException("Не удалось получить ID карты");
                }
            }
        }

        try (PreparedStatement accStmt = conn.prepareStatement(updateAccount)) {
            accStmt.setInt(1, cardId);
            accStmt.setInt(2, accountId);
            int updated = accStmt.executeUpdate();
            if (updated == 0) throw new SQLException("Не удалось привязать карту к счету");
        }

        conn.commit();
        System.out.println("Карта успешно создана: PAN=" + pan + ", ID=" + cardId);
        return true;

    } catch (SQLException e) {
        try {
            if (conn != null) conn.rollback();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        System.out.println("Ошибка создания карты: " + e.getMessage());
        e.printStackTrace();
        return false;
    } finally {
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

    private static String generatePan() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < 16; i++) {
        sb.append((int)(Math.random() * 10));
        if ((i + 1) % 4 == 0 && i != 15)
            sb.append(" ");
    }
    return sb.toString();
}
    private static String generateExpirationDate() {
    int month = (int)(Math.random() * 12 + 1);
    int year = 26 + (int)(Math.random() * 5);
    return String.format("%02d/%02d", month, year);
}
    public static List<String> getAccountTypes() {
    List<String> types = new ArrayList<>();
    String sql = "SELECT account_type_name FROM Account_type";

    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {
            types.add(rs.getString("account_type_name"));
        }

    } catch (SQLException e) {
        System.out.println("Ошибка загрузки типов счетов: " + e.getMessage());
    }

    return types;
}
    
    public static boolean createAccountRequest(int participantId,
                                           String accountTypeName,
                                           String bankName) {

    String getTypeId = "SELECT account_type_id FROM Account_type WHERE account_type_name = ?";
    String getBankId = "SELECT bank_id FROM Bank WHERE bank_name = ?";

    String insertAccount = """
        INSERT INTO Account 
        (account_number, begin_date, participant_id, account_type_id, identificator_id, bank_id)
        VALUES (?, ?, ?, ?, 4, ?)
    """;
    try (Connection conn = DBConnection.connect()) {

        conn.setAutoCommit(false);

        int accountTypeId;
        int bankId;

        try (PreparedStatement pstmt = conn.prepareStatement(getTypeId)) {
            pstmt.setString(1, accountTypeName);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                accountTypeId = rs.getInt("account_type_id");
            } else {
                throw new SQLException("Тип счета не найден");
            }
        }

        try (PreparedStatement pstmt = conn.prepareStatement(getBankId)) {
            pstmt.setString(1, bankName);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                bankId = rs.getInt("bank_id");
            } else {
                throw new SQLException("Банк не найден");
            }
        }

        String accountNumber = generateAccountNumber();
        Date beginDate = new Date(System.currentTimeMillis());

        try (PreparedStatement pstmt = conn.prepareStatement(insertAccount)) {
        pstmt.setString(1, accountNumber);
        pstmt.setDate(2, beginDate);
        pstmt.setInt(3, participantId);
        pstmt.setInt(4, accountTypeId);
        pstmt.setInt(5, bankId);

        pstmt.executeUpdate();
    }

        conn.commit();
        return true;

    } catch (SQLException e) {
        System.out.println("Ошибка создания счета: " + e.getMessage());
        return false;
    }
}
   
    private static String generateAccountNumber() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < 20; i++) {
        sb.append((int)(Math.random() * 10));
    }
    return sb.toString();
}
        public static List<String> getBanks() {
    List<String> banks = new ArrayList<>();
    String sql = "SELECT bank_name FROM Bank";

    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {
            banks.add(rs.getString("bank_name"));
        }

    } catch (SQLException e) {
        System.out.println("Ошибка загрузки банков: " + e.getMessage());
    }

    return banks;
}
        
public static class ClientDetails {
     private String fullName;
    private int accountId = -1;
    private String accountNumber;
    private String accountStatus;
    private int cardId = -1;
    private String pan;
    private String cardStatus;

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public int getAccountId() { return accountId; }
    public void setAccountId(int accountId) { this.accountId = accountId; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getAccountStatus() { return accountStatus; }
    public void setAccountStatus(String accountStatus) { this.accountStatus = accountStatus; }

    public int getCardId() { return cardId; }
    public void setCardId(int cardId) { this.cardId = cardId; }

    public String getPan() { return pan; }
    public void setPan(String pan) { this.pan = pan; }

    public String getCardStatus() { return cardStatus; }
    public void setCardStatus(String cardStatus) { this.cardStatus = cardStatus; }
}

public static ClientDetails getClientDetails(int participantId) {
    String sql = """
        SELECT 
            p.full_name,
            a.account_id,
            a.account_number,
            ai.identificator_name AS acc_status,
            c.card_id,
            c.pan,
            ci.identificator_name AS card_status
        FROM Participant p
        LEFT JOIN Account a ON p.participant_id = a.participant_id
        LEFT JOIN Identificator ai ON a.identificator_id = ai.identificator_id
        LEFT JOIN Card c ON a.card_id = c.card_id
        LEFT JOIN Identificator ci ON c.identificator_id = ci.identificator_id
        WHERE p.participant_id = ?
        """;

    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, participantId);
        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                ClientDetails details = new ClientDetails();
                details.setFullName(rs.getString("full_name"));

                int accountId = rs.getInt("account_id");
                if (rs.wasNull()) {
                    details.setAccountId(-1);
                } else {
                    details.setAccountId(accountId);
                }
                details.setAccountNumber(rs.getString("account_number"));
                details.setAccountStatus(rs.getString("acc_status"));

                int cardId = rs.getInt("card_id");
                if (rs.wasNull()) {
                    details.setCardId(-1);
                } else {
                    details.setCardId(cardId);
                }
                details.setPan(rs.getString("pan"));
                details.setCardStatus(rs.getString("card_status"));

                return details;
            }
        }
    } catch (SQLException e) {
        System.out.println("Ошибка загрузки данных клиента: " + e.getMessage());
        e.printStackTrace();
    }
    return null;
}

public static void approveCard(int cardId) {
    String sql = "UPDATE Card SET identificator_id = 1 WHERE card_id = ?";
    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, cardId);
        int updated = pstmt.executeUpdate();
        if (updated == 0) {
            System.out.println("Карта с ID " + cardId + " не найдена");
        }
    } catch (SQLException e) {
        System.out.println("Ошибка одобрения карты: " + e.getMessage());
    }
}

public static void approveAccount(int accountId) {
    String sql = "UPDATE Account SET identificator_id = 1 WHERE account_id = ?";
    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, accountId);
        pstmt.executeUpdate();
    } catch (SQLException e) {
        System.out.println("Ошибка одобрения счета: " + e.getMessage());
    }
}

public static boolean blockCard(int cardId) {
    String sql = "UPDATE Card SET identificator_id = 3 WHERE card_id = ?";
    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, cardId);
        int updated = pstmt.executeUpdate();
        return updated > 0;
    } catch (SQLException e) {
        System.out.println("Ошибка блокировки карты: " + e.getMessage());
        return false;
    }
}

public static boolean blockAccount(int accountId) {
    String sql = "UPDATE Account SET identificator_id = 3 WHERE account_id = ?";
    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, accountId);
        int updated = pstmt.executeUpdate();
        return updated > 0;
    } catch (SQLException e) {
        System.out.println("Ошибка блокировки счета: " + e.getMessage());
        return false;
    }
}
}

//формы все должны появляться в центре, главная форма должна уходить, на нее можно
//будет вернуться, у сотрудника должен быть раздел управления над картами и счетами 
//клиента, может заблокировать, также клиент может закрыть свой счет или карту
//