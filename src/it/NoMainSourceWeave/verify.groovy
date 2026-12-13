// with weaveMainSourceFolder false, test-compile passes only the test sources to ajc
def args = new File(basedir, 'target/test-classes/builddef.lst').readLines()
assert args.any { it.endsWith('ATestCase.java') }
assert !args.any { it.endsWith('Clazz.java') }

// ATestAzpect advises ATestCase.testCp, so the woven test class calls the aspect
def testClass = new File(basedir, 'target/test-classes/org/codehaus/mojo/aspectj/ATestCase.class')
assert new String(testClass.bytes, 'ISO-8859-1').contains('ATestAzpect')
