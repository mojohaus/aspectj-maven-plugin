// with weaveMainSourceFolder false, test-compile passes only the test sources to ajc
def args = new File(basedir, 'target/test-classes/builddef.lst').readLines()
assert args.any { it.endsWith('ATestCase.java') }
assert !args.any { it.endsWith('Clazz.java') }
