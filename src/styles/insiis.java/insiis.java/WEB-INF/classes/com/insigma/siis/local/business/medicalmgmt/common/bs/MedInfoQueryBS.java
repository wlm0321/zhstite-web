/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedBasicInfoDTO;
/*    */ import java.util.List;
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
/*    */ public class MedInfoQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public MedBasicInfoDTO getMedInfo(String eac001) throws AppException {
/* 24 */     MedBasicInfoDTO mbd = new MedBasicInfoDTO();
/*    */     
/* 26 */     String sql = "from Ac01 a,Kc25 b,Ac58 c,Ac59 d,Kc24 e where a.eac001=:sbid and a.aac001=b.aac001 and a.aac001=c.aac001 and a.aac001=d.aac001 and a.aac001=e.aac001 ";
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 31 */     List<?> list001 = HBUtil.getHBSession().createQuery(sql).setString("sbid", eac001).list();
/*    */     
/* 33 */     if (list001.isEmpty()) {
/* 34 */       throw new AppException("鎶辨瓑!娌℃湁鎵惧埌鐩稿簲鐨勮褰?);
/*    */     }
/* 36 */     for (int i = 0; i < ((Object[])list001.get(0)).length; i++) {
/* 37 */       BeanUtil.propertyCopy(((Object[])list001.get(0))[i], mbd);
/*    */     }
/* 39 */     return mbd;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\MedInfoQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
