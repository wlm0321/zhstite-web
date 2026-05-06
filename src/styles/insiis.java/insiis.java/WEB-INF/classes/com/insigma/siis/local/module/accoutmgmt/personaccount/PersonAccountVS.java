/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.personaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*    */ import com.insigma.siis.local.business.common.entity.Kk;
/*    */ import com.insigma.siis.local.module.insuredmgmt.archivereg.PersonAccountDTO;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PersonAccountVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void getOldAgeAccountInfo(String aab023, String eab009, String aab001, String aab002, String eac001, String eac002, String aac031, String aae140, String aae001, String aab301, String eac040) throws AppException {
/* 24 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 25 */     Long aae030 = Long.valueOf(String.valueOf(aae001) + "12");
/* 26 */     List<PersonAccountDTO> lst = bs.getPersonAccountInfo(aab023, eab009, aab001, aab002, eac001, eac002, aac031, aae140, aab301);
/* 27 */     if (lst != null && !lst.isEmpty()) {
/* 28 */       for (int i = 0; i < lst.size(); i++) {
/* 29 */         Long aaz159 = ((PersonAccountDTO)lst.get(i)).getAaz159();
/* 30 */         OldAccountCalculate(aaz159, aae030, eac040);
/*    */       } 
/*    */     } else {
/*    */       
/* 34 */       throw new AppException("鏃犱汉鍛樺湪璇ユ潯浠朵笅");
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List<PersonAccountDTO> findPersonInsureInfo(String aab023, String eab009, String aab001, String aab002, String eac001, String eac002, String aac031, String aae140, String aab301) throws AppException {
/* 41 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 42 */     return bs.getPersonAccountInfotwo(aab023, eab009, aab001, aab002, eac001, eac002, aac031, aae140, aab301);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void OldAccountCalculate(Long aaz159, Long aae030, String eac040) throws AppException {
/*    */     try {
/* 49 */       Connection conn = HBUtil.getHBSession().connection();
/* 50 */       CallableStatement proc = conn
/* 51 */         .prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/* 52 */       proc.setLong(1, aaz159.longValue());
/* 53 */       proc.setLong(2, aae030.longValue());
/* 54 */       proc.setString(3, eac040);
/* 55 */       proc.registerOutParameter(4, 4);
/* 56 */       proc.registerOutParameter(5, 12);
/* 57 */       proc.execute();
/* 58 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 59 */       if (retcode.intValue() < 0) {
/* 60 */         throw new AppException(proc.getString(5));
/*    */       }
/* 62 */       conn.commit();
/* 63 */     } catch (Exception e) {
/* 64 */       HBSession sess = HBUtil.getHBSession();
/* 65 */       Kk kk = new Kk();
/* 66 */       kk.setAaz159(aaz159);
/* 67 */       kk.setAae002(aae030);
/* 68 */       kk.setEac040(eac040);
/* 69 */       sess.save(kk);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\personaccount\PersonAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
