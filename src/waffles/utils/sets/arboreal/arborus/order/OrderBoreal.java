package waffles.utils.sets.arboreal.arborus.order;

import java.util.Iterator;

import waffles.utils.sets.arboreal.arborus.Arborus;
import waffles.utils.sets.arboreal.arborus.order.nodal.OrderNodal;
import waffles.utils.sets.utilities.ordered.BackwardIterator;
import waffles.utils.sets.utilities.ordered.ForwardIterator;
import waffles.utils.sets.utilities.ordered.OrderQueue.Route;

/**
 * An {@code OrderBoreal} defines an {@code Arborus} with manual node ordering.
 * Every {@code OrderNodal} defines its own relative order, and children of
 * the same parent node are always ordered in ascending relative order.
 *
 * @author Waffles
 * @since May 13, 2026
 * @version 1.1
 *
 *
 * @param <N>  a nodal type
 * @see OrderNodal
 * @see Arborus
 */
public interface OrderBoreal<N extends OrderNodal> extends Arborus<N>
{
	/**
	 * An {@code OrderBoreal.Query} defines tree queries for an {@code OrderBoreal}.
	 *
	 * @author Waffles
	 * @since May 13, 2026
	 * @version 1.1
	 *
	 *
	 * @param <N>  a nodal type
	 * @see OrderNodal
	 * @see Arborus
	 */
	public static interface Query<N extends OrderNodal> extends Arborus.Query<N>
	{
		/**
		 * Iterates over the order of an {@code OrderBoreal}.
		 * 
		 * @param n  a root nodal
		 * @param r  an order route
		 * @return   a node iterator
		 * 
		 * 
		 * @see Iterator
		 * @see Route
		 */
		public default Iterator<N> Order(N n, Route r)
		{
			switch(r)
			{
			case DECREASING:
				return new BackwardIterator<>(n);
			case INCREASING:
				return new ForwardIterator<>(n);
			default:
				return null;
			}
		}
		
		/**
		 * Iterates over the order of an {@code OrderBoreal}.
		 * 
		 * @param r  an order route
		 * @return   a node iterator
		 * 
		 * 
		 * @see Iterator
		 * @see Route
		 */
		public default Iterator<N> Order(Route r)
		{
			return Order((N) Tree().Root(), r);
		}
		

		@Override
		public abstract OrderBoreal<N> Tree();
		
		@Override
		public default Iterator<N> All()
		{
			return Order(Route.INCREASING);
		}
	}
	
	/**
	 * Iterates over nodes in a {@code Route}.
	 * 
	 * @param r  an order route
	 * @return  a node iterable
	 * 
	 * 
	 * @see Iterable
	 * @see Route
	 */
	public default Iterable<N> Order(Route r)
	{
		return () -> Query().Order(r);
	}
	
	
	@Override
	public default Query<N> Query()
	{
		return () -> this;
	}
}