package eu.jpereira.trainings.designpatterns.structural.decorator.channel.decorator;

import java.util.StringJoiner;

import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannel;


/**
 * @author jpereira
 * 
 */
public class WordCensor extends SocialChannelDecorator {

	private String profanity = "";

	/**
	 * @param maxLength
	 */
	public WordCensor(String profanity) {
		this.profanity = profanity;
	}

	/**
	 * @param i
	 * @param decoratedChannel
	 */
	public WordCensor(String profanity, SocialChannel decoratedChannel) {
		this.profanity = profanity;
		this.delegate = decoratedChannel;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see eu.jpereira.trainings.designpatterns.structural.decorator.channel.
	 * SocialChannel#deliverMessage(java.lang.String)
	 */
	@Override
	public void deliverMessage(String message) {
        String[] words = message.split("[,\\.\\s]");
        StringJoiner builder = new StringJoiner(" ");
        for (String word : words) {
            builder.add(word.equals(profanity) ? "****" : word);
        }
		message = builder.toString();
		delegate.deliverMessage(message);

	}

}
