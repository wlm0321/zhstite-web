/*    */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.codingstandard.entity.Gb07;
/*    */ import com.insigma.siis.local.module.codingstandard.daysurgerymodify.DaySurgeryModifyDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class DaySurgeryModifyBS
/*    */   extends BSSupport {
/*    */   public void save(DaySurgeryModifyDTO dto) throws AppException {
/* 14 */     HBSession sess = HBUtil.getHBSession();
/* 15 */     Gb07 gb07 = (Gb07)sess.load(Gb07.class, dto.getGag005());
/* 16 */     CopyIgnoreProperty.copy(dto, gb07);
/* 17 */     sess.update(gb07);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\DaySurgeryModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
