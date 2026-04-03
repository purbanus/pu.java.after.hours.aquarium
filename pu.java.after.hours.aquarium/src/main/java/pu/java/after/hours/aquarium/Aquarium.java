package pu.java.after.hours.aquarium;

import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.MediaTracker;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

public class Aquarium extends Frame implements Runnable
{
Image aquariumImage;
Image [] fishImages = new Image [2];
Image memoryImage;
Graphics memoryGraphics;
Thread thread;
MediaTracker tracker;
int numberFish = 12;
int sleepTime = 110;
List<Fish> fishes = new ArrayList<>();
boolean runOk = true;
Aquarium()
{
	setTitle( "The Aquarium" );
	tracker = new MediaTracker( this );
	fishImages[0] = Toolkit.getDefaultToolkit().getImage( getClass().getResource( "fish1.gif" ) );
	tracker.addImage( fishImages[0], 0 );
	if ( tracker.isErrorAny() )
	{
		System.out.println( "an error occurred" );
		System.out.println( tracker.getErrorsAny() );
	}
//	prepareImage
	fishImages[1] = Toolkit.getDefaultToolkit().getImage( "fish2.gif" );
	tracker.addImage( fishImages[1], 0 );
	aquariumImage = Toolkit.getDefaultToolkit().getImage( "bubbles.gif" );
	tracker.addImage( aquariumImage, 0 );
	try
	{
		tracker.waitForID( 0 );
	}
	catch ( Exception ex )
	{
		System.out.println( ex.getMessage() );
	}

	setSize( aquariumImage.getWidth( this ), aquariumImage.getHeight( this ) );
	setResizable( false );
	setVisible( true );

	memoryImage = createImage( getSize().width, getSize().height );
	memoryGraphics = memoryImage.getGraphics();

	thread = new Thread( this );
	thread.start();
	addWindowListener( new WindowAdapter()
	{
		@Override
		public void windowClosing( WindowEvent windowEvent )
		{
			runOk = false;
			System.exit( 0 );
		}
	});
}

@SuppressWarnings( "unused" )
public static void main( String [] args )
{
	new Aquarium();
}
@Override
public void run()
{
	Rectangle edges = new Rectangle( 0 + getInsets().left, 0 + getInsets().top,
	    getSize().width - ( getInsets().left + getInsets().right ),
	    getSize().height - ( getInsets().top + getInsets().bottom ) );
	for ( int loopIndex = 0; loopIndex < numberFish; loopIndex++ )
	{
		fishes.add( new Fish( fishImages[0], fishImages[1], edges, this ) );
		try
		{
			Thread.sleep( 20 );
		}
		catch ( Exception exp )
		{
			System.out.println( exp.getMessage() );
		}
	}
    Fish fish;
	while ( runOk )
	{
		for ( int loopIndex = 0; loopIndex < numberFish; loopIndex++ )
		{
			fish = fishes.get( loopIndex );
			fish.swim();
		}
		try
		{
			Thread.sleep( sleepTime );
		}
		catch ( Exception exp )
		{
			System.out.println( exp.getMessage() );
		}
		repaint();
	}

}
@Override
public void update(Graphics g)
{
    memoryGraphics.drawImage( aquariumImage, 0, 0, this );

    // Draw the fishes to the memoryImage, that is the offscreen image
	for ( int loopIndex = 0; loopIndex < numberFish; loopIndex++ )
	{
		fishes.get( loopIndex ).drawFishImage( memoryGraphics );
	}

	// Draw the memoryImage to the screen
    g.drawImage(memoryImage, 0, 0, this);
}

}
