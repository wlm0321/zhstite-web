/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*    */ import com.insigma.siis.local.module.medicalmgmt.modifyEndTime.ModifyEndTimeDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ModifyEndTimeBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(ModifyEndTimeDTO dto) throws AppException {
/* 18 */     HBSession sess = HBUtil.getHBSession();
/* 19 */     Kc51 kc51 = (Kc51)sess.createQuery("from Kc51 where aae100='1' and ekz004=" + dto.getEkz004()).uniqueResult();
/* 20 */     if (kc51 == null) {
/* 21 */       throw new AppException("鏈壘鍒颁慨鏀圭殑寰呴亣淇℃伅");
/*    */     }
/* 23 */     kc51.setAae031(Long.valueOf(Long.parseLong(dto.getAae031().replace("-", ""))));
/* 24 */     kc51.setAae013(dto.getAae013());
/* 25 */     kc51.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 26 */     kc51.setAae036(HBUtil.getSysdate());
/* 27 */     sess.update(kc51);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\ModifyEndTimeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
