package pu.java.after.hours.aquarium;

import java.awt.FlowLayout;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class AnimatedGif
{
public static void main( String [] args ) throws MalformedURLException, URISyntaxException
{
	new AnimatedGif().run();
}
public void run()  throws MalformedURLException, URISyntaxException
{
	//URL url = new URI( "https://www.caccioppoli.com/Animated%20gifs/Fish/0301.gif" ).toURL();
	JLabel label1 = createLabelForGif( "fish1.gif" );
	JLabel label2 = createLabelForGif( "fish2.gif" );
	JLabel label3 = createLabelForGif( "bubbles.gif" );

	JFrame f = new JFrame( "Animation" );
	f.getContentPane().setLayout( new FlowLayout() );
	f.getContentPane().add( label1 );
	f.getContentPane().add( label2 );
	f.getContentPane().add( label3 );
	f.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
	f.pack();
	f.setLocationRelativeTo( null );
	f.setVisible( true );
}
private JLabel createLabelForGif( String aGifName )
{
	URL url = getClass().getResource( aGifName );
	Icon icon = new ImageIcon( url );
	return new JLabel( icon );
}

}
