/*    */ package WEB.com.insigma.siis.local.module.maternitymgmt.ferbudget;
/*    */ 
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.ferbudget.FerBudgetBS;
/*    */ import com.insigma.siis.local.module.maternitymgmt.ferbudget.FerBudgetDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ 
/*    */ public class FerBudgetVS
/*    */   extends VSSupport {
/*    */   public void save(FerBudgetDTO dto) {
/* 11 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 12 */     Long ksny = dto.getKsny();
/* 13 */     Long jsny = dto.getJsny();
/* 14 */     FerBudgetBS bs = new FerBudgetBS();
/* 15 */     bs.save(ksny, jsny, aae011);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\ferbudget\FerBudgetVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
