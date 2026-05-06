/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.MedOrgMgmtDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OutMedOrgMgmtBS
/*    */ {
/*    */   public void save(MedOrgMgmtDTO momdto) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     if (momdto.getAaz107() == null) {
/* 22 */       Kb01 kb01 = new Kb01();
/* 23 */       CopyIgnoreProperty.copy(momdto, kb01);
/* 24 */       kb01.setAaz107(new Long(momdto.getAkb020()));
/*    */       
/* 26 */       if (kb01.getAkf003() == null) {
/* 27 */         kb01.setAkf003(" ");
/*    */       }
/*    */       
/* 30 */       kb01.setAae140("20");
/* 31 */       kb01.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 32 */       kb01.setAae036(HBUtil.getSysdate());
/* 33 */       kb01.setAae016("1");
/* 34 */       kb01.setEkf001(" ");
/* 35 */       kb01.setAae100("1");
/* 36 */       kb01.setAaa162("1");
/* 37 */       kb01.setAae030(new Long(0L));
/* 38 */       kb01.setAae031(new Long(0L));
/* 39 */       sess.save(kb01);
/*    */     } else {
/*    */       
/* 42 */       Kb01 kb01_new = (Kb01)sess.load(Kb01.class, momdto.getAaz107());
/* 43 */       CopyIgnoreProperty.copy(momdto, kb01_new);
/* 44 */       sess.update(kb01_new);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void invalid(Long aaz107) throws AppException {
/* 52 */     HBSession sess = HBUtil.getHBSession();
/* 53 */     Kb01 kb01_new = (Kb01)sess.load(Kb01.class, aaz107);
/* 54 */     kb01_new.setAae100("0");
/* 55 */     sess.save(kb01_new);
/*    */   }
/*    */   public MedOrgMgmtDTO getAkb020(String aaa027) throws AppException {
/* 58 */     HBSession sess = HBUtil.getHBSession();
/* 59 */     MedOrgMgmtDTO dto = new MedOrgMgmtDTO();
/* 60 */     SQLQuery sQLQuery = sess.createSQLQuery("select nvl((max(aaz107)+1),0) from Kb01 where substr(aaz107,1,6)='" + aaa027 + "'");
/* 61 */     String max = String.valueOf(sQLQuery.list().get(0));
/* 62 */     if (max.equals("0")) {
/* 63 */       dto.setAkb020(String.valueOf(aaa027) + "00001");
/* 64 */       return dto;
/*    */     } 
/* 66 */     dto.setAkb020(max);
/* 67 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalorganizationmgmt\bs\OutMedOrgMgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
