package waffles.utils.sets.utilities.queues;

import java.util.Iterator;

import waffles.utils.sets.queues.Queue;

/**
 * A {@code ClearIterator} clears a {@code Queue} while iterating.
 *
 * @author Waffles
 * @since Jul 10, 2026
 * @version 1.1
 *
 *
 * @param <O>  an object type
 * @see Iterator
 */
public class ClearIterator<O> implements Iterator<O>
{
	private Queue<O> set;
	
	/**
	 * Creates a new {@code ClearIterator}.
	 * 
	 * @param s  a source queue
	 * 
	 * 
	 * @see Queue
	 */
	public ClearIterator(Queue<O> s)
	{
		set = s;
	}
	
	
	@Override
	public boolean hasNext()
	{
		return !set.isEmpty();
	}
	
	@Override
	public O next()
	{
		return set.pop();
	}
}