/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Dybz;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.AllocateDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.FeeForSericePrintDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FeeForServicePrintBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void updateprintbs(AllocateDTO aDTO) throws AppException {
/* 23 */     if (aDTO.getAaz308() != null && aDTO.getAaz308().equals("")) {
/* 24 */       throw new AppException("姝ゆ暟鎹湁闂 鑱旂郴绠＄悊鍛?);
/*    */     }
/* 26 */     HBSession sess = HBUtil.getHBSession();
/* 27 */     String dybz = "";
/* 28 */     dybz = " from Dybz where aaz308=" + aDTO.getAaz308();
/* 29 */     Dybz d = new Dybz();
/* 30 */     d = (Dybz)sess.createQuery(dybz).uniqueResult();
/* 31 */     d.setAae013("1");
/* 32 */     d.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 33 */     d.setAae012(DateUtil.getSqlDate(new Date()));
/* 34 */     sess.update(d);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveprintbs(FeeForSericePrintDTO ffspDTO) throws AppException {
/* 46 */     HBSession sess = HBUtil.getHBSession();
/* 47 */     String dybz = "";
/* 48 */     dybz = " from Dybz where aaz308=" + ffspDTO.getAaz308();
/* 49 */     Dybz d = new Dybz();
/* 50 */     d = (Dybz)sess.createQuery(dybz).uniqueResult();
/* 51 */     if (d.getAae013().equals("1") && d.getAae013() != null) {
/* 52 */       d.setAae013("0");
/*    */     }
/* 54 */     else if (d.getAae013().equals("0") && d.getAae013() != null) {
/* 55 */       d.setAae013("1");
/*    */     } 
/*    */     
/* 58 */     d.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 59 */     d.setAae012(DateUtil.getSqlDate(new Date()));
/* 60 */     sess.update(d);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\FeeForServicePrintBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
