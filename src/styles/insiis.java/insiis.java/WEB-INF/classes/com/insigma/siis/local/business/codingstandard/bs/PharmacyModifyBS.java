/*    */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.codingstandard.entity.Gb02;
/*    */ import com.insigma.siis.local.module.codingstandard.pharmacymodify.PharmacyModifyDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class PharmacyModifyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(PharmacyModifyDTO dto) throws AppException {
/* 15 */     HBSession sess = HBUtil.getHBSession();
/* 16 */     Gb02 gb02 = (Gb02)sess.load(Gb02.class, dto.getGab001());
/* 17 */     CopyIgnoreProperty.copy(dto, gb02);
/* 18 */     sess.update(gb02);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\PharmacyModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
