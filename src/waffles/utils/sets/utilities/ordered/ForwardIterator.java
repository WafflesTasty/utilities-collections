package waffles.utils.sets.utilities.ordered;

import java.util.Iterator;

import waffles.utils.sets.arboreal.arborus.order.nodal.OrderNodal;
import waffles.utils.sets.utilities.ordered.OrderQueue.Route;
import waffles.utils.tools.collections.iterators.EmptyIterator;

/**
 * An {@code ForwardIterator} iterates over an {@code OrderNodal} in ascending order.
 *
 * @author Waffles
 * @since May 6, 2026
 * @version 1.1
 *
 * 
 * @param <N>  a nodal type
 * @see OrderNodal
 * @see Iterator
 */
public class ForwardIterator<N extends OrderNodal> implements Iterator<N>
{
	private OrderNodal next;
	private Iterator<OrderNodal> set;
	private OrderQueue<OrderNodal> q;
	
	/**
	 * Creates a new {@code ForwardIterator}.
	 * 
	 * @param n  a root nodal
	 *n
	 * 
	 * @see Route
	 */
	public ForwardIterator(N n)
	{
		q = n.Children(Route.INCREASING);
		set = new EmptyIterator<>();
		next = n;
	}

	
	private OrderNodal findNext()
	{
		if(set.hasNext())
		{
			return set.next();
		}
		
		if(!q.isEmpty())
		{
			OrderNodal n = q.pop();
			if(n.isVisible())
			{
				set = new ForwardIterator<>(n);
			}
			
			return findNext();
		}
		
		return null;
	}
	
	@Override
	public boolean hasNext()
	{
		return next != null;
	}

	@Override
	public N next()
	{
		N curr = (N) next;
		next = findNext();
		return curr;
	}
}