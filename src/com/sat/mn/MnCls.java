package com.sat.mn;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import com.sat.recs.Dish;

public class MnCls {
	public static void main(String[] args) {
		Function<Integer, String> drawLine=(s)->"*".repeat(s);
		IntStream.rangeClosed(1, 20).forEach(MnCls::prnVal);
		System.out.println(drawLine.apply(50));
		IntStream.range(1, 100).forEach(MnCls::prnVal);
		//[),(],[],()
		var aa=IntStream.rangeClosed(1, 100).sum();
		System.out.println(aa);
		Stream stra=IntStream.rangeClosed(1, 100).boxed();
		System.out.println(DishWasher.retDList().stream().mapToInt(Dish::cals).average().getAsDouble());
		Double[] dd= {11.333333,43.444444,65.666666,76.77777,87.88888};
		DoubleStream ds=Arrays.asList(dd).stream().mapToDouble(n->n);
//		System.out.println(ds.sum());
		System.out.println(ds.summaryStatistics());
		//Concurrent
	}

	private static void dishwashTester() {
		List<Dish> ld=DishWasher.retDList();
		int cals=ld.stream().map(Dish::cals).reduce(0, Integer::sum);
		System.out.println(cals);
		IntStream intStream=ld.stream().mapToInt(Dish::cals);
		int calsa=intStream.sum();
		System.out.println(calsa);
		//Convert back to normal stream
//		Stream<Integer> stra=intStream.boxed();
		Supplier<Double> sup=()->Math.sqrt(2);
		System.out.println(sup.get());
	}

	private static void prnVal(int i) {
		System.out.println(i);
	}
}
