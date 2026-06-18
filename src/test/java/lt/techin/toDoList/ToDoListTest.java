package lt.techin.toDoList;

import lt.techin.toDoList.pages.ToDoListPage;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ToDoListTest extends BaseTest {

    @Test
     void addItemToDoListTest() {

        String itemInput = "Practice Quidditch";

        ToDoListPage toDoListPage = new ToDoListPage(driver);
        toDoListPage.clickAddNewToDo();
        toDoListPage.typeToDo(itemInput);
        toDoListPage.clickEnter();
        assertEquals(itemInput, toDoListPage.getLastTodoText());
    }

    @Test
    void markedItemAsCompletedTest(){
        ToDoListPage toDoListPage = new ToDoListPage(driver);
        List<String> before = toDoListPage.getAllItemsClasses();
        int changedIndex = toDoListPage.clickRandomListItem();
        List<String> after = toDoListPage.getAllItemsClasses();
        for (int i = 0; i < before.size(); i++){
            if(i == changedIndex) {
                assertTrue(after.get(i).contains("completed"));
            }
            else {
                assertEquals(before.get(i), after.get(i));
            }
        }
    }

    @Test
    void deleteItemTest(){
        ToDoListPage toDoListPage = new ToDoListPage(driver);
        toDoListPage.deleteItem("Practice magic");

        assertTrue(toDoListPage.checkIsItemDeleted("Practice magic"));
    }
}
