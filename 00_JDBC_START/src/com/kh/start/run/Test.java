package com.kh.start.run;

public class Test {

	public static void main(String[] args) {
		
		
		try {
			Class<?> c = Class.forName("com.kh.start.run.InsertRun");
			String typeName = c.getTypeName();
			Object tr = c.newInstance();
			System.out.println(tr);
			System.out.println(typeName);
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		

	}

}
