package lt.techin.toDoList.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Random;

public class ToDoListPage extends BasePage{

    private static final By ADD_TODO_INPUT = By.cssSelector("input[placeholder='Add new todo']");
    private static final By LAST_LIST_ITEM = By.cssSelector("ul li:last-child");
    private static final By TODO_ITEMS = By.cssSelector("ul li");
    private static final By DELETE_BUTTONS = By.cssSelector(".fa.fa-trash");

    public ToDoListPage(WebDriver driver) {
        super(driver);
    }

    public void clickAddNewToDo(){
        driver.findElement(ADD_TODO_INPUT).click();
    }

    public void typeToDo(String item){
        driver.findElement(ADD_TODO_INPUT).sendKeys(item);
    }

    public void clickEnter(){
        driver.findElement(ADD_TODO_INPUT).sendKeys(Keys.ENTER);
    }

    public String getLastTodoText(){
        return driver.findElement(LAST_LIST_ITEM).getText();
    }

    public int clickRandomListItem(){
        List<WebElement> items = driver.findElements(TODO_ITEMS);
        int randomIndex = new Random().nextInt(items.size());
        items.get(randomIndex).click();
        return randomIndex;
    }

    public List<String> getAllItemsClasses(){
        return driver.findElements(TODO_ITEMS)
                .stream()
                .map(el -> el.getDomAttribute("class"))
                .toList();
    }

    public void deleteItem(String itemText){
        List<WebElement> items = driver.findElements(TODO_ITEMS);
        for (WebElement item : items){
            if (item.getText().equals(itemText)){
                item.findElement(DELETE_BUTTONS).click();
                return;
            }
        }
    }
    public boolean checkIsItemDeleted(String itemText){
        return driver.findElements(TODO_ITEMS).stream().anyMatch(el -> el.getText().equals(itemText));
    }
}
