private ActionListener actionListener = new ActionListener()
{
    public void actionPerformed(ActionEvent e)
    {
        if (e.getActionCommand().equalsIgnoreCase("Enable"))
        {
            button.setEnabled(true);
        }
        else if (e.getActionCommand().equalsIgnoreCase("Disable"))
        {
            button.setEnabled(false);
        }
    }
};