/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashSet;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StaffFillMedCollectionBS
/*    */   extends StaffSubsequentCollectionBS
/*    */ {
/*    */   public Set<String> getNoSubsequentCollectionInsurance() throws AppException {
/* 17 */     Set<String> set = new HashSet<String>();
/* 18 */     set.add("10");
/* 19 */     set.add("11");
/* 20 */     set.add("12");
/* 21 */     set.add("13");
/* 22 */     set.add("14");
/* 23 */     set.add("16");
/* 24 */     set.add("21");
/* 25 */     set.add("22");
/* 26 */     set.add("23");
/* 27 */     set.add("30");
/* 28 */     set.add("40");
/* 29 */     set.add("50");
/* 30 */     return set;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long checkBegin(Long aae041, Long aae042, String aae140) throws AppException {
/* 42 */     return aae041;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Ac45> PersonCollectPattern(Ac45 ac45) throws AppException {
/* 53 */     List<Ac45> list = new ArrayList<Ac45>();
/* 54 */     list.add(ac45);
/* 55 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long pattern(Long aae041, Long aae042, Long eac003) throws AppException {
/* 68 */     if (eac003.intValue() < 1)
/* 69 */       throw new AppException("缂磋垂鏈堟暟蹇呴』澶ч浂锛佺即璐规湀鏁帮細" + eac003); 
/* 70 */     return eac003;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\StaffFillMedCollectionBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
