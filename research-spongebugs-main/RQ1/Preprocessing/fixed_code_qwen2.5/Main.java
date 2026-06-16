// <editor-fold defaultstate="collapsed" desc="Generated Code">                          
private void initComponents() {

        lblDisplay = new javax.swing.JLabel();
        btnShow = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        lblScore = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnShow.setFont(new java.awt.Font("Yu Gothic UI", 1, 18)); // NOI18N
        btnShow.setText("show");
        btnShow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowActionPerformed(evt);
            }
        });

        jLabel2.setText("impala elephant lion tiger cat dog");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(145, 145, 145)
                        .addComponent(btnShow))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(108, 108, 108)
                        .addComponent(lblDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(44, 44, 44)
                                .addComponent(jLabel1))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(lblScore, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(33, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(71, 71, 71))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(43, 43, 43)
                        .addComponent(lblScore, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(31, 31, 31)
                .addComponent(btnShow)
                .addContainerGap(34, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        
    int count = (int)(Math.random()*7);
    int score = 0;

    private void btnShowActionPerformed(java.awt.event.ActionEvent evt) {                                        
        if (count == 1)
        {
            lblDisplay.setIcon( new javax.swing.ImageIcon("dog.PNG")); 
            String name = JOptionPane.showInputDialog("what is the Animal you see");

            if("dog".equalsIgnoreCase(name))
            {
               JOptionPane.showMessageDialog(null, name);
               score = score + 10;
               lblScore.setText("your score =" + score);
            }
        }
    if (count == 2)
    {
        lblDisplay.setIcon( new javax.swing.ImageIcon("cat.PNG"));
        String names = JOptionPane.showInputDialog("what is the Animal you see");

        if("cat".equalsIgnoreCase(names))
        {
           JOptionPane.showMessageDialog(null, names);
           score = score + 10;
           lblScore.setText("your score =" + score);
        }
        else
        {
            JOptionPane.showMessageDialog(null,"incorrect");
            score = score - 5;
           lblScore.setText("your score =" + score);
        }
    }
     if (count == 3)
    {
        lblDisplay.setIcon( new javax.swing.ImageIcon("lion.PNG"));
        String names = JOptionPane.showInputDialog("what is the Animal you see");

        if("lion".equalsIgnoreCase(names))
        {
           JOptionPane.showMessageDialog(null, names);
           score = score + 10;
           lblScore.setText("your score =" + score);
        }
        else
        {
            JOptionPane.showMessageDialog(null,"incorrect");
            score = score - 5;
           lblScore.setText("your score =" + score);
        }
    }
     if (count == 4)
    {
        lblDisplay.setIcon( new javax.swing.ImageIcon("tiger101.PNG")); 
        String name = JOptionPane.showInputDialog("what is the Animal you see");

        if("tiger".equalsIgnoreCase(name))
        {
           JOptionPane.showMessageDialog(null, name);
           score = score + 10;
           lblScore.setText("your score =" + score);
        }
        else
        {
            JOptionPane.showMessageDialog(null,"incorrect");
            score = score - 5;
           lblScore.setText("your score =" + score);
        }
    }
      if (count == 5)
    {
        lblDisplay.setIcon( new javax.swing.ImageIcon("elephant.PNG")); 
        String name = JOptionPane.showInputDialog("what is the Animal you see");

        if("elephant".equalsIgnoreCase(name))
        {
           JOptionPane.showMessageDialog(null, name);
           score = score + 10;
           lblScore.setText("your score =" + score );

        }
        else
        {
            JOptionPane.showMessageDialog(null,"incorrect");
            score = score - 5;
           lblScore.setText("your score =" + score);
        }
    }
        if (count == 6 )
    {
        lblDisplay.setIcon( new javax.swing.ImageIcon("impala.PNG")); 
        String name = JOptionPane.showInputDialog("what is the Animal you see");

        if("impala".equalsIgnoreCase(name))
        {
           JOptionPane.showMessageDialog(null, name);
           score = score + 10;
           lblScore.setText("your score =" + score );

        }
        else
        {
            JOptionPane.showMessageDialog(null,"incorrect");
            score = score - 5;
           lblScore.setText("your score =" + score);
        }
    }
    count = count + 1;
// TODO add your handling code here:
}