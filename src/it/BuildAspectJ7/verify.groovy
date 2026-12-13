// ajc wove the @Before advice into Clazz.print(): the class calls Azpect.aspectOf()
def clazz = new String(new File(basedir, 'target/classes/Clazz.class').bytes, 'ISO-8859-1')
assert clazz.contains('aspectOf')
assert clazz.contains('Azpect')
