
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import static org.junit.jupiter.api.Assertions.*;

public class RectangleTest {

    Rectangle r;
    Rectangle[] rList = new Rectangle[5];

    @BeforeEach
    // Exécuté avant chaque test.
    public void testSetup() {
        System.out.println("Setup effectué.");
    }

    @AfterEach
    // Exécuté après chaque test.
    public void testComplete() {
        System.out.println("Test effectué.");
    }

    @Test
    public void test1() {
        // Peut être exécuté quand les getters et le constructeur
        // par défaut sont exécutés.
        r = new Rectangle();


            assertTrue(r.getH() == 0 && r.getW() == 0,
                    "Test 1: Les valeurs par défaut sont fausses.");

            System.out.println("Test 1 exécuté avec succès.");


    }

    @Test
    public void test2() {
        // Après exécution de GetArea.
        r = new Rectangle();

        try {
            assertTrue(r.getH() == 0 && r.getW() == 0 && r.getA() == 0,
                    "Test 2: Les valeurs par défaut sont fausses.");

            System.out.println("Test 2 exécuté avec succès.");
        }
        catch (AssertionError e) {
            System.out.println(e.getMessage());
        }
    }

    @Test
    public void test3() {
        // Après exécution du second constructeur.
        r = new Rectangle();

            r = new Rectangle(10, 20);

//            assertTrue(r.getH() == 10 && r.getW() == 20 && r.getA() == 200,
//                    "Test 3: Valeurs initiales fausses.");
            assertTrue(r.getA() == 120, "Expected: 120, Actual: " + r.getA());

            System.out.println("Test 3 exécuté avec succès.");

    }


    @Test
    public void testT() {
        r = new Rectangle(10, 20);

        assertTrue(r.getH() == 10 && r.getW() == 20 && r.getA() == 20,
                "Test 3: Valeurs initiales fausses.");

        System.out.println("Test 3 exécuté avec succès.");
    }

    @Test
    public void testF() {
        r = new Rectangle(10, 20);

        assertEquals(200, r.getA(), "Test 3: Largeur incorrecte.");

        System.out.println("Test 3 exécuté avec succès.");
    }







    @Test
    public void test4() {
        // Après exécution du second constructeur.
        r = new Rectangle();

        try {
            for (int i = 0; i < 5; i++) {
                rList[i] = new Rectangle(2 * i, 3 * i);

                assertTrue(
                        rList[i].getH() == 2 * i &&
                                rList[i].getW() == 3 * i &&
                                rList[i].getA() == 6 * i * i,
                        "Test 4: Valeurs initiales fausses."
                );
            }

            System.out.println("Test 4 exécuté avec succès.");
        }
        catch (AssertionError e) {
            System.out.println(e.getMessage());
        }
    }

    @Test
    public void test5() {
        // Après exécution des setters.
        r = new Rectangle();

        try {
            for (int i = 0; i < 5; i++) {
                rList[i] = new Rectangle(2 * i, 3 * i);

                rList[i].setH(11 * i);
                rList[i].setW(7 * i);

                assertTrue(
                        rList[i].getH() == 11 * i &&
                                rList[i].getW() == 7 * i &&
                                rList[i].getA() == 77 * i * i,
                        "Test 5: Valeurs modifiées fausses."
                );
            }

            System.out.println("Test 5 exécuté avec succès.");
        }
        catch (AssertionError e) {
            System.out.println(e.getMessage());
        }
    }

    @Test
    public void test6() {
        // toString test.
        r = new Rectangle();

        try {
            for (int i = 0; i < 5; i++) {
                rList[i] = new Rectangle(2 * i, 3 * i);

                rList[i].setH(11 * i);
                rList[i].setW(7 * i);

                assertTrue(
                        rList[i].getH() == 11 * i &&
                                rList[i].getW() == 7 * i &&
                                rList[i].getA() == 77 * i * i,
                        "Test 6: Valeurs modifiées fausses."
                );

                System.out.println(rList[i]);
            }

            System.out.println("Test 6 exécuté avec succès.");
        }
        catch (AssertionError e) {
            System.out.println(e.getMessage());
        }
    }
}
