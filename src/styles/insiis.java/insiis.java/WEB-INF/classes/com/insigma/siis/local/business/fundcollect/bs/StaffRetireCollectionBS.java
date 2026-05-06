/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.HashSet;
/*    */ import java.util.Set;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StaffRetireCollectionBS
/*    */   extends StaffSubsequentCollectionBS
/*    */ {
/*    */   public Set<String> getNoSubsequentCollectionInsurance() throws AppException {
/* 17 */     Set<String> set = new HashSet<String>();
/* 18 */     set.add("13");
/* 19 */     set.add("12");
/* 20 */     set.add("16");
/* 21 */     set.add("17");
/* 22 */     return set;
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
/* 34 */     Long opym = (new SysCal()).getOpym();
/* 35 */     if (opym.longValue() < aae041.longValue())
/* 36 */       throw new AppException("寮€濮嬫椂闂村繀椤诲皬浜庣瓑浜庡綋鍓嶄笟鍔℃湡锛佸紑濮嬫椂闂达細" + aae041 + " 褰撳墠涓氬姟鏈熶负锛? + opym); 
/* 37 */     if (opym.longValue() < aae042.longValue())
/* 38 */       throw new AppException("缁撴潫鏃堕棿蹇呴』灏忎簬绛変簬褰撳墠涓氬姟鏈燂紒寮€濮嬫椂闂达細" + aae042 + " 褰撳墠涓氬姟鏈熶负锛? + opym); 
/* 39 */     return aae041;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\StaffRetireCollectionBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
