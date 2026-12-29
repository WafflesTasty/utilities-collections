package waffles.utils.sets.utilities.ordered;

import java.util.Iterator;

import waffles.utils.sets.arboreal.arborus.order.nodal.OrderNodal;
import waffles.utils.sets.utilities.ordered.OrderQueue.Route;
import waffles.utils.tools.collections.iterators.EmptyIterator;

/**
 * A {@code BackwardIterator} iterates over an {@code OrderNodal} in descending order.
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
public class BackwardIterator<N extends OrderNodal> implements Iterator<N>
{
	private OrderNodal root, next;
	private Iterator<OrderNodal> set;
	private OrderQueue<OrderNodal> q;
	
	/**
	 * Creates a new {@code BackwardIterator}.
	 * 
	 * @param n  a root nodal
	 * 
	 * 
	 * @see Route
	 */
	public BackwardIterator(N n)
	{
		root = n;
		
		q = n.Children(Route.DECREASING);
		set = new EmptyIterator<>();
		next = findNext();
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
				set = new BackwardIterator<>(n);
			}

			return findNext();
		}
		
		if(next != root)
		{
			return root;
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