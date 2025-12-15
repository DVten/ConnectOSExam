package io.cucumber.glue;

import io.cucumber.Helper.Helper;
import io.cucumber.Selector.Selector;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Home extends Context {

  public Home(Manager manager) {
    super(manager);
  }

  Helper helper = new Helper(manager);
  Boolean bool;

  @When("the list of pages links is shown")
  public boolean the_list_of_pages_links_is_shown() {

    try {

      helper.getText(Selector.ABTesting,"A/B Testing");
      helper.getText(Selector.AddRemove,"Add/Remove Elements");
      helper.getText(Selector.BasicAuth,"Basic Auth");
      helper.getText(Selector.BrokenImages,"Broken Images");
      helper.getText(Selector.ChallengeDom,"Challenging DOM");
      helper.getText(Selector.CheckBox,"Checkboxes");
      helper.getText(Selector.ContextMenu,"Context Menu");
      helper.getText(Selector.DigestAuth,"Digest Authentication");
      helper.getText(Selector.DisappearingElem,"Disappearing Elements");
      helper.getText(Selector.DragAndDrop,"Drag and Drop");
      helper.getText(Selector.Dropdown,"Dropdown");
      helper.getText(Selector.DynamicContent,"Dynamic Content");
      helper.getText(Selector.DynamicControls,"Dynamic Controls");
      helper.getText(Selector.DynamicLoading,"Dynamic Loading");
      helper.getText(Selector.EntryAd,"Entry Ad");
      helper.getText(Selector.ExitIntent,"Exit Intent");
      helper.getText(Selector.FileDownload,"File Download");
      helper.getText(Selector.FileUpload,"File Upload");
      helper.getText(Selector.FloatingMenu,"Floating Menu");
      helper.getText(Selector.ForgotPassword,"Forgot Password");
      helper.getText(Selector.FormAuth,"Form Authentication");
      helper.getText(Selector.Frames,"Frames");
      helper.getText(Selector.Geoloc,"Geolocation");
      helper.getText(Selector.HorizontalSlider,"Horizontal Slider");
      helper.getText(Selector.Hovers,"Hovers");
      helper.getText(Selector.InfiniteScroll,"Infinite Scroll");
      helper.getText(Selector.Inputs,"Inputs");
      helper.getText(Selector.JQueryUIMenus,"JQuery UI Menus");
      helper.getText(Selector.JavaScriptAlerts,"JavaScript Alerts");
      helper.getText(Selector.JavaScriptOnload,"JavaScript onload event error");
      helper.getText(Selector.KeyPress,"Key Presses");
      helper.getText(Selector.LargeAndDeep,"Large & Deep DOM");
      helper.getText(Selector.MultipleWindows,"Multiple Windows");
      helper.getText(Selector.NestedFrames,"Nested Frames");
      helper.getText(Selector.NotificationMessage,"Notification Messages");
      helper.getText(Selector.RedirectLink,"Redirect Link");
      helper.getText(Selector.SecureFileDownload,"Secure File Download");
      helper.getText(Selector.ShadowDom,"Shadow DOM");
      helper.getText(Selector.ShiftingCont,"Shifting Content");
      helper.getText(Selector.SlowResources,"Slow Resources");
      helper.getText(Selector.SortableDataTable,"Sortable Data Tables");
      helper.getText(Selector.StatusCodes,"Status Codes");
      helper.getText(Selector.Typos,"Typos");
      helper.getText(Selector.WYSIWYG,"WYSIWYG Editor");

      return true;

    } catch (Exception e) {

      return false;

    }

  }


  @Then("all the expected links are visible")
  public void allTheExpectedLinksAreVisible() throws Exception {

    if (bool = true) {

      System.out.println("All links are visible");
    }
    else {
      System.out.println("One of the links is not visible");

      throw new Exception("One of the links is not visible");

    }

  }
}