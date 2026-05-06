/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medorgmgmtrecord;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kf04;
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
/*    */ 
/*    */ 
/*    */ public class MedOrgMgmtRecordVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Kf04> findPersonTypeInfo(Long aaz106) throws AppException {
/* 26 */     HBSession sess = HBUtil.getHBSession();
/* 27 */     List<Kf04> list = sess.createQuery("select k.eae020,k.aaa138,k.ekf006,k.aae100,k.akb020,k.aae030,k.aaz109 from Kz24 k where k.aaz106 = '" + aaz106 + "' and eae020 not in('24','29') order by aaa138").list();
/* 28 */     if (list.isEmpty()) {
/* 29 */       throw new AppException("鏌ヨ鏃犺褰?);
/*    */     }
/* 31 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medorgmgmtrecord\MedOrgMgmtRecordVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
