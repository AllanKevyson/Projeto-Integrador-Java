/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import static com.mysql.cj.conf.PropertyKey.logger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import dao.ModuloConexao;
import java.awt.HeadlessException;
import java.sql.SQLException;


/**
 *
 * @author Pichau
 */
public class TelaCadAluno extends javax.swing.JFrame {
    
    // Variáveis globais para conexão e manipulação de dados
    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    
    private final String turmaRecebida;
    private String idAlunoSendoEditado; // Guarda o ID para o futuro UPDATE

    public TelaCadAluno(String turma) {
        initComponents();
        this.turmaRecebida = turma;
        conexao = ModuloConexao.conector(); // Inicializa a conexão ao abrir a tela
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jToggleButton1 = new javax.swing.JToggleButton();
        jLabel5 = new javax.swing.JLabel();
        txtNomeAluno = new javax.swing.JTextField();
        txtLoginAluno = new javax.swing.JTextField();
        txtSenhaAluno = new javax.swing.JTextField();
        btnSalvarProf = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtContato = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtDtaNasc = new javax.swing.JTextField();
        lblProfResp = new javax.swing.JLabel();

        jToggleButton1.setText("jToggleButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setText("SENHA:");

        txtNomeAluno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNomeAlunoActionPerformed(evt);
            }
        });

        txtSenhaAluno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSenhaAlunoActionPerformed(evt);
            }
        });

        btnSalvarProf.setText("Salvar");
        btnSalvarProf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarProfActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("CADASTRO DO ALUNO");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("NOME:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setText("LOGIN:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setText("DTA NASC");

        txtContato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtContatoActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setText("Contato");

        txtDtaNasc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDtaNascActionPerformed(evt);
            }
        });

        lblProfResp.setText("Professor Responsaval");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(57, 57, 57))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(134, 134, 134)
                        .addComponent(btnSalvarProf, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblProfResp, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(39, 39, 39)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNomeAluno, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtLoginAluno, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSenhaAluno, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtContato, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDtaNasc, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(47, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNomeAluno, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtDtaNasc, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtContato, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtLoginAluno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSenhaAluno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(18, 18, 18)
                .addComponent(btnSalvarProf, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(lblProfResp))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNomeAlunoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeAlunoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeAlunoActionPerformed

    private void btnSalvarProfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarProfActionPerformed
                                            
    String sql;
    // Se idAlunoSendoEditado não for nulo, fazemos UPDATE. Se for nulo, INSERT.
    if (idAlunoSendoEditado != null) {
        sql = "UPDATE usuarios SET nome=?, dta_nasc=?, contato=?, login=?, senha=?, turma=? WHERE id_usuario=?";
    } else {
        sql = "INSERT INTO usuarios (nome, dta_nasc, contato, login, senha, turma, perfil) VALUES (?, ?, ?, ?, ?, ?, 'Aluno')";
    }

    try {
        pst = conexao.prepareStatement(sql);
        pst.setString(1, txtNomeAluno.getText());
        pst.setString(2, txtDtaNasc.getText());
        pst.setString(3, txtContato.getText());
        pst.setString(4, txtLoginAluno.getText());
        pst.setString(5, txtSenhaAluno.getText());
        pst.setString(6, this.turmaRecebida);

        if (idAlunoSendoEditado != null) {
            pst.setString(7, idAlunoSendoEditado); // ID para o WHERE do UPDATE
        }

        if (txtNomeAluno.getText().isEmpty() || txtLoginAluno.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Preencha os campos obrigatórios!");
        } else {
            int resultado = pst.executeUpdate();
            if (resultado > 0) {
                String acao = (idAlunoSendoEditado != null) ? "atualizado" : "cadastrado";
                JOptionPane.showMessageDialog(null, "Aluno " + acao + " com sucesso!");
                this.dispose(); // Fecha a tela após salvar
            }
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao salvar: " + e);
    }
    }//GEN-LAST:event_btnSalvarProfActionPerformed

    private void txtSenhaAlunoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSenhaAlunoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSenhaAlunoActionPerformed

    private void txtContatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContatoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtContatoActionPerformed

    private void txtDtaNascActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDtaNascActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDtaNascActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
          }
        //</editor-fold>
        String turmaProf = null;

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new TelaCadAluno(turmaProf).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSalvarProf;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JLabel lblProfResp;
    private javax.swing.JTextField txtContato;
    private javax.swing.JTextField txtDtaNasc;
    private javax.swing.JTextField txtLoginAluno;
    private javax.swing.JTextField txtNomeAluno;
    private javax.swing.JTextField txtSenhaAluno;
    // End of variables declaration//GEN-END:variables

    public void preencherCampos(String id_aluno) {
    this.idAlunoSendoEditado = id_aluno; // Armazena o ID para saber quem atualizar
    String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
    
    try {
        pst = conexao.prepareStatement(sql);
        pst.setString(1, id_aluno);
        rs = pst.executeQuery();

        if (rs.next()) {
            // Preenche os JTextFields com os dados vindos do banco
            txtNomeAluno.setText(rs.getString("nome"));
            txtDtaNasc.setText(rs.getString("dta_nasc"));
            txtContato.setText(rs.getString("contato"));
            txtLoginAluno.setText(rs.getString("login"));
            txtSenhaAluno.setText(rs.getString("senha"));
            
            // Opcional: Avisar na label que é uma edição
            lblProfResp.setText("Editando Aluno ID: " + id_aluno);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao carregar dados do aluno: " + e);
    }
    }
}