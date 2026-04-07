package main.najah.test;

import org.junit.platform.suite.api.IncludePackages;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;


@Suite
@SelectPackages("main.najah.test")
@IncludePackages("main.najah.test")
public class AllTestsSuite {
}