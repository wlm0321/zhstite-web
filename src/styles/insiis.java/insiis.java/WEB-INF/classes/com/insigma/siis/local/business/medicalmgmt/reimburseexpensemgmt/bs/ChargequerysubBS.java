/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kf10;
/*    */ import com.insigma.siis.local.module.medicalmgmt.chargequerysub.Dto;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class ChargequerysubBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void update(Dto dto) throws AppException {
/* 15 */     HBSession session = HBUtil.getHBSession();
/*    */     
/* 17 */     Kf10 kf10 = session.createQuery("from Kf10 where aaz273=" + dto.getAaz273()).list().get(0);
/* 18 */     CopyIgnoreProperty.copy(dto, kf10);
/* 19 */     session.update(kf10);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\ChargequerysubBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
