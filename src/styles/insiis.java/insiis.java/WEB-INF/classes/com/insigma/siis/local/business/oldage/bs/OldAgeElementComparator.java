/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementDTO;
/*    */ import java.util.Comparator;
/*    */ 
/*    */ public class OldAgeElementComparator
/*    */   implements Comparator {
/*    */   public int compare(Object o1, Object o2) {
/*  9 */     OldAgeElementDTO p1 = (OldAgeElementDTO)o1;
/* 10 */     OldAgeElementDTO p2 = (OldAgeElementDTO)o2;
/* 11 */     if (p1.getAae001().longValue() > p2.getAae001().longValue()) {
/* 12 */       return 1;
/*    */     }
/* 14 */     return 0;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\OldAgeElementComparator.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
