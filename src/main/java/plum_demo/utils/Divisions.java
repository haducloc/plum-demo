package plum_demo.utils;

import java.util.List;

import com.appslandia.common.base.CodeGroup;
import com.appslandia.plum.base.SelectItem;

/**
 *
 * @author Loc Ha
 *
 */
public class Divisions {

  @CodeGroup("divisions")
  public static final int DIVISION_IT = 1;

  @CodeGroup("divisions")
  public static final int DIVISION_HR = 2;

  @CodeGroup("divisions")
  public static final int DIVISION_WL = 3;

  // @formatter:off
  public static final List<SelectItem> DivisionList = List.of(
      new SelectItem(DIVISION_IT, "IT"),
      new SelectItem(DIVISION_HR, "HR"), 
      new SelectItem(DIVISION_WL, "Wildlife"));
  // @formatter:on  
}
