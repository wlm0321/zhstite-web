/*    */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*    */ import com.insigma.siis.local.module.accoutmgmt.zhigaccount.ZhigAccountDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class ZhigAccountBS
/*    */   extends BSSupport
/*    */ {
/*    */   public boolean fingByAaz(Long aaz001) throws AppException {
/* 21 */     SysCal syscal = new SysCal();
/* 22 */     Long aae002 = Long.valueOf(DateUtil.addMonths(syscal.getOpym().intValue(), 1));
/* 23 */     String sql = "select a.aac001,a.aae140,a.aae030 from v_ac20ac25 a, ae02 b, aa50 c Where a.aaz308 = c.aaz308  And b.aaz002 = c.aaz002 And b.aae002 =" + 
/* 24 */       aae002 + " And a.aaz001=" + aaz001;
/* 25 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 26 */     if (hmLst != null && !hmLst.isEmpty()) {
/* 27 */       throw new AppException("璇ュ崟浣嶅湪涓嬩釜涓氬姟鏈熷凡鏈夋搷浣滀笉鑳藉仛閲嶆柊缁撶畻");
/*    */     }
/* 29 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ZhigAccountDTO dto) throws AppException {
/* 36 */     HBSession session = HBUtil.getHBSession();
/* 37 */     Long aaz001 = Long.valueOf(dto.getAaz001_().longValue());
/* 38 */     String aa = dto.getOperate();
/* 39 */     Long aae002 = Long.valueOf(dto.getAae002());
/* 40 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 41 */     if (aa.equalsIgnoreCase("1")) {
/*    */       
/*    */       try {
/* 44 */         CallableStatement proc = session.connection().prepareCall(
/* 45 */             "{call SBP_FUNDCOLLECT.p_Monthlyall(?,?,?,?,?,?)}");
/* 46 */         proc.setLong(1, aaz001.longValue());
/* 47 */         proc.setLong(2, aae002.longValue());
/* 48 */         proc.setString(3, "A10024");
/* 49 */         proc.setString(4, aae011);
/* 50 */         proc.registerOutParameter(5, 4);
/* 51 */         proc.registerOutParameter(6, 12);
/* 52 */         proc.execute();
/* 53 */         int return_ret = proc.getInt(5);
/* 54 */         String return_msg = proc.getString(6);
/* 55 */         proc.close();
/* 56 */         if (return_ret == -1) {
/* 57 */           throw new AppException(return_msg);
/*    */         }
/* 59 */       } catch (Exception e) {
/* 60 */         throw new AppException("璋冪敤鐩寸鏈堢粨绠楀瓨鍌ㄨ繃绋嬪紓甯?, e);
/*    */       } 
/*    */       
/* 63 */       session.flush();
/*    */ 
/*    */     
/*    */     }
/* 67 */     else if (aa.equalsIgnoreCase("2")) {
/*    */       
/*    */       try {
/* 70 */         CallableStatement proc = session.connection().prepareCall(
/* 71 */             "{call SBP_FUNDCOLLECT.p_Monthback(?,?,?,?)}");
/* 72 */         proc.setLong(1, aaz001.longValue());
/* 73 */         proc.setLong(2, aae002.longValue());
/* 74 */         proc.registerOutParameter(3, 4);
/* 75 */         proc.registerOutParameter(4, 12);
/* 76 */         proc.execute();
/* 77 */         int return_ret = proc.getInt(3);
/* 78 */         String return_msg = proc.getString(4);
/* 79 */         proc.close();
/* 80 */         if (return_ret == -1) {
/* 81 */           throw new AppException(return_msg);
/*    */         }
/* 83 */       } catch (Exception e) {
/* 84 */         throw new AppException("璋冪敤鐩寸鏈堢粨绠楀洖閫€瀛樺偍杩囩▼寮傚父", e);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\ZhigAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
