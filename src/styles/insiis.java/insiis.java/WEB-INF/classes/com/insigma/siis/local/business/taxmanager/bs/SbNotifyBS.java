/*    */ package WEB.com.insigma.siis.local.business.taxmanager.bs;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.taxmanager.bs.SbNotifyDTO;
/*    */ import com.insigma.siis.local.business.taxmanager.entity.Tax4265;
/*    */ 
/*    */ public class SbNotifyBS extends BSSupport {
/*    */   public void save(SbNotifyDTO dto) throws AppException {
/* 11 */     HBSession sess = HBUtil.getHBSession();
/* 12 */     Tax4265 tax = new Tax4265();
/* 13 */     tax.setSbid(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_TAX_4265"))));
/* 14 */     tax.setZgsbbm("330400");
/* 15 */     tax.setSbbm(dto.getSbbm());
/* 16 */     tax.setBt(dto.getBt());
/* 17 */     tax.setTzgsnr(dto.getTzgsnr());
/* 18 */     tax.setFlag("0");
/* 19 */     sess.save(tax);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\taxmanager\bs\SbNotifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
