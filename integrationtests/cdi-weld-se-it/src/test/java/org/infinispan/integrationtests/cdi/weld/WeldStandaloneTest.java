package org.infinispan.integrationtests.cdi.weld;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.jboss.weld.environment.se.Weld;
import org.jboss.weld.environment.se.WeldContainer;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Tests Weld integration in standalone (desktop) app.
 *
 * @author Sebastian Laskawiec
 */
@Tag("functional")
public class WeldStandaloneTest {

   @Test
   public void testWeldStandaloneInitialisation() {
      WeldContainer weld = null;
      try {
         //given
         weld = new Weld().initialize();
         CDITestingBean testedBean = weld.instance().select(CDITestingBean.class).get();

         //when
         testedBean.putValueInCache("test", "abcd");
         String retrievedValue = testedBean.getValueFromCache("test");

         //then
         assertEquals("abcd", retrievedValue);
      } finally {
         if(weld != null) {
            //cleanup
            weld.shutdown();
         }
      }
   }

}
