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
/*    */ public class CollectionDisposableBS
/*    */   extends StaffSubsequentCollectionBS
/*    */ {
/*    */   public Set<String> getNoSubsequentCollectionInsurance() throws AppException {
/* 27 */     Set<String> set = new HashSet<String>();
/* 28 */     set.add("21");
/* 29 */     set.add("22");
/* 30 */     set.add("23");
/* 31 */     set.add("30");
/* 32 */     set.add("40");
/* 33 */     set.add("50");
/* 34 */     return set;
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
/* 45 */     List<Ac45> list = new ArrayList<Ac45>();
/* 46 */     list.add(ac45);
/* 47 */     return list;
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
/* 59 */     if (aae041.longValue() > aae042.longValue())
/* 60 */       throw new AppException("寮€濮嬫椂闂村繀椤诲皬浜庣瓑浜庣粨鏉熸椂闂?); 
/* 61 */     return aae041;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\CollectionDisposableBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
