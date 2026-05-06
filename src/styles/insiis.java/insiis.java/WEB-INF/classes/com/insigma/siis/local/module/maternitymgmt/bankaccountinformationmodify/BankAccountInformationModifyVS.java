/*    */ package WEB.com.insigma.siis.local.module.maternitymgmt.bankaccountinformationmodify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.maternity.entity.Mc08;
/*    */ import com.insigma.siis.local.module.maternitymgmt.bankaccountinformationmodify.BankAccountInformationModifyDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class BankAccountInformationModifyVS extends VSSupport {
/*    */   public void save(BankAccountInformationModifyDTO dto) throws AppException {
/* 13 */     HBSession sess = HBUtil.getHBSession();
/* 14 */     Mc08 mc08 = (Mc08)sess.load(Mc08.class, dto.getAaz002());
/* 15 */     CopyIgnoreProperty.copy(dto, mc08);
/* 16 */     sess.update(mc08);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\bankaccountinformationmodify\BankAccountInformationModifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
