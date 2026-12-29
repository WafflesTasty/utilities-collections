package waffles.utils.sets.arboreal.arborus.order.nodal;

import waffles.utils.sets.utilities.Ordered;
import waffles.utils.sets.utilities.arboreal.Nodal;
import waffles.utils.sets.utilities.ordered.OrderQueue;
import waffles.utils.sets.utilities.ordered.OrderQueue.Route;
import waffles.utils.tools.patterns.properties.checks.Visibility;

/**
 * An {@code OrderNodal} defines a {@code Nodal} with an integer order.
 * This alway the {@code Nodal} to be traversed in a breadth-first manner
 * such that the children of each node are traversed in increasing order.
 *
 * @author Waffles
 * @since May 6, 2026
 * @version 1.1
 *
 * 
 * @see Visibility
 * @see Ordered
 * @see Nodal
 */
public interface OrderNodal extends Nodal, Ordered.Mutable, Visibility
{
	/**
	 * Creates an ordered {@code Queue} of {@code OrderNodal} children.
	 * 
	 * @param <N>  a nodal type 
	 * @param r  an order route
	 * @return   an order queue
	 * 
	 * 
	 * @see OrderQueue
	 * @see OrderNodal
	 * @see Route
	 */
	public default <N extends OrderNodal> OrderQueue<N> Children(Route r)
	{
		OrderQueue<N> q = new OrderQueue<>(r);
		for(Nodal n : Arch().Children())
		{
			q.push((N) n);
		}
		
		return q;
	}
	
	
	@Override
	public abstract OrderNode Arch();
	
	@Override
	public default void setOrder(int ord)
	{
		Arch().setOrder(ord);
	}
	
	@Override
	public default int Order()
	{
		return Arch().Order();
	}
}