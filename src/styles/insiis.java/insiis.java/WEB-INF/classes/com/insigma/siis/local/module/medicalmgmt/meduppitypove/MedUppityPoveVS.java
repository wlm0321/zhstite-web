/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.meduppitypove;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*    */ 
/*    */ public class MedUppityPoveVS extends VSSupport {
/*    */   public void save(MedDTO dto) throws AppException {
/* 11 */     HBSession sess = HBUtil.getHBSession();
/* 12 */     StringBuffer sql = new StringBuffer();
/* 13 */     sql.append("  update kc40  a  set ekc206='1' where aaz193 in ( " + dto.getAaz193_a() + ")");
/*    */ 
/*    */     
/* 16 */     HBUtil.executeUpdate(sql.toString());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\meduppitypove\MedUppityPoveVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
