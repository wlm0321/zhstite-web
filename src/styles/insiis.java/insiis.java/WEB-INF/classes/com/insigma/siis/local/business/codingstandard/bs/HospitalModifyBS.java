/*    */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.codingstandard.entity.Gb01;
/*    */ import com.insigma.siis.local.module.codingstandard.hospitalmodify.HospitalModifyDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class HospitalModifyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(HospitalModifyDTO dto) throws AppException {
/* 15 */     HBSession sess = HBUtil.getHBSession();
/* 16 */     Gb01 gb01 = (Gb01)sess.load(Gb01.class, dto.getGaa001());
/* 17 */     CopyIgnoreProperty.copy(dto, gb01);
/* 18 */     sess.update(gb01);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\HospitalModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
