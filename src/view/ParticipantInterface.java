
package view;
import dao.ParticipantDAO;
import util.DBConnection;
import javax.swing.*;
import java.sql.*;

public class ParticipantInterface extends javax.swing.JFrame 
{
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ParticipantInterface.class.getName());

    private int participantId;

    public ParticipantInterface(int participantId) 
    {
        
        initComponents();
         this.participantId = participantId;
        setLocationRelativeTo(null);
        loadData();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    }
    private int accountId = -1;
    private int cardId = -1;
    
    private void loadData() {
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

    try (Connection conn = DBConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setInt(1, participantId);
        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                jPartN.setText(rs.getString("full_name"));
                
                if (rs.getObject("account_id") != null) {
                    accountId = rs.getInt("account_id");
                    jNoAccount.setVisible(false);
                    
                    jAcc_type_name.setVisible(true);
                    jDescription.setVisible(true);
                    jBeginD.setVisible(true);
                    jIdentificator.setVisible(true);
                    
                    jAcc_type_name.setText(rs.getString("account_type_name"));
                    jDescription.setText(rs.getString("description"));
                    jBeginD.setText(rs.getString("begin_date"));
                    jIdentificator.setText(rs.getString("acc_status"));
                } else {
                    jNoAccount.setVisible(true);
                    jAcc_type_name.setVisible(false);
                    jDescription.setVisible(false);
                    jBeginD.setVisible(false);
                    jIdentificator.setVisible(false);
                    
                    jAcc_type_name.setText("");
                    jDescription.setText("");
                    jBeginD.setText("");
                    jIdentificator.setText("");
                }

                if (rs.getObject("card_id") != null) {
                    cardId = rs.getInt("card_id");
                    jNoCard.setVisible(false);
                    
                    jPan.setVisible(true);
                    jCvc.setVisible(true);
                    jExpiration_date.setVisible(true);
                    
                    jPan.setText(rs.getString("pan"));
                    jCvc.setText(rs.getString("cvc"));
                    jExpiration_date.setText(rs.getString("expiration_date"));
                } else {
                    jNoCard.setVisible(true);
                    jPan.setVisible(false);
                    jCvc.setVisible(false);
                    jExpiration_date.setVisible(false);
                    
                    jPan.setText("");
                    jCvc.setText("");
                    jExpiration_date.setText("");
                }
            }
        }
    } catch (SQLException e) {
        System.out.println("Ошибка загрузки данных формы: " + e.getMessage());
        e.printStackTrace();
    }
}



    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPan = new javax.swing.JLabel();
        jCvc = new javax.swing.JLabel();
        jExpiration_date = new javax.swing.JLabel();
        jNoCard = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jAcc_type_name = new javax.swing.JLabel();
        jDescription = new javax.swing.JLabel();
        jBeginD = new javax.swing.JLabel();
        jIdentificator = new javax.swing.JLabel();
        jNoAccount = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPartN = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Доброго времени суток, ");

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setForeground(java.awt.SystemColor.activeCaption);

        jPan.setText("jPan");

        jCvc.setText("jCvc");

        jExpiration_date.setText("jExpiration");

        jNoCard.setText("Нет карт");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPan)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jCvc)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 139, Short.MAX_VALUE)
                        .addComponent(jExpiration_date)
                        .addGap(18, 18, 18))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(94, 94, 94)
                .addComponent(jNoCard)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jPan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jNoCard)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCvc)
                    .addComponent(jExpiration_date))
                .addGap(26, 26, 26))
        );

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        jAcc_type_name.setText("jAcc_type_name");

        jDescription.setText("jDescription");

        jBeginD.setText("jBeginD");

        jIdentificator.setText("jIdentificator");

        jNoAccount.setText("Нет счетов");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jDescription, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jIdentificator, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                            .addComponent(jBeginD)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jNoAccount))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                            .addGap(199, 199, 199)
                            .addComponent(jAcc_type_name))))
                .addGap(79, 215, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jAcc_type_name)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jDescription)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jBeginD)
                    .addComponent(jNoAccount))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                .addComponent(jIdentificator)
                .addGap(22, 22, 22))
        );

        jLabel2.setText("Реквизиты карты:");

        jLabel3.setText("Реквизиты счета:");

        jPartN.setText("jPartN");

        jButton1.setText("Закрыть карту");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("Завести карту");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Закрыть счет");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jButton4.setText("Завести счет");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPartN))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jButton2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(46, 46, 46)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel3)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jPartN))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(jButton4))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        
        new ParticipantIntAccount(participantId).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        
    if (cardId != -1) {

        ParticipantDAO.closeCard(cardId);

        JOptionPane.showMessageDialog(this, "Карта закрыта");
        loadData();

    } else {

        JOptionPane.showMessageDialog(this, "Нет карты для закрытия");

    }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
       if (accountId != -1) {

        ParticipantDAO.closeAccount(accountId);

        JOptionPane.showMessageDialog(this, "Счет закрыт");
        loadData();

    } else {

        JOptionPane.showMessageDialog(this, "Нет счета для закрытия");

    }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

    if (cardId != -1) {
        JOptionPane.showMessageDialog(this, 
                "У вас уже есть карта");
        return;
    }

     if (accountId == -1) {
        JOptionPane.showMessageDialog(this, 
                "Вы не можете завести карту без счета!");
        return;
    }

    ParticipantDAO.createCardForParticipant(participantId);

    JOptionPane.showMessageDialog(this, 
            "Карта успешно создана и ожидает одобрения");


    loadData();
    }//GEN-LAST:event_jButton2ActionPerformed

    /**
     * @param args the command line arguments
     */

   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jAcc_type_name;
    private javax.swing.JLabel jBeginD;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jCvc;
    private javax.swing.JLabel jDescription;
    private javax.swing.JLabel jExpiration_date;
    private javax.swing.JLabel jIdentificator;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jNoAccount;
    private javax.swing.JLabel jNoCard;
    private javax.swing.JLabel jPan;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel jPartN;
    // End of variables declaration//GEN-END:variables
}
