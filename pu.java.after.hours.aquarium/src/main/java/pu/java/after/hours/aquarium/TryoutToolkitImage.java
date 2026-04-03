package pu.java.after.hours.aquarium;

import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.MediaTracker;
import java.awt.Toolkit;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class TryoutToolkitImage
{
MediaTracker tracker;

public static void main( String [] args ) throws MalformedURLException, URISyntaxException
{
	new TryoutToolkitImage().run();
}

public void run() throws MalformedURLException, URISyntaxException
{
	JFrame frame = new JFrame( "Animation" );
	tracker = new MediaTracker( frame );
	frame.getContentPane().setLayout( new FlowLayout() );
	//frame.getContentPane().add( createLabelForGif( new URI( "https://www.caccioppoli.com/Animated%20gifs/Fish/0301.gif" ).toURL() ) );
	frame.getContentPane().add( createLabelForGif( "fish1.gif" ) );
	frame.getContentPane().add( createLabelForGif( "fish2.gif" ) );
	frame.getContentPane().add( createLabelForGif( "bubbles.gif" ) );
	frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
	frame.pack();
	frame.setLocationRelativeTo( null );
	frame.setVisible( true );
}
@SuppressWarnings( "unused" )
private JLabel createLabelForGif( String aGifName )
{
	URL url = getClass().getResource( aGifName );
	Image image = Toolkit.getDefaultToolkit().getImage( url );
	tracker.addImage( image, 0 );
	return new JLabel( new ImageIcon( image ) );
}
private JLabel createLabelForGif( URL aGifUrl )
{
	Image image = Toolkit.getDefaultToolkit().getImage( aGifUrl );
	tracker.addImage( image, 0 );
	return new JLabel( new ImageIcon( image ) );
}

}
