/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.zhigaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.ZhigAccountBS;
/*    */ import com.insigma.siis.local.module.accoutmgmt.zhigaccount.ZhigAccountDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ 
/*    */ public class ZhigAccountVS
/*    */   extends VSSupport {
/*    */   public boolean ZhigFoundByAaz(String aaz001) throws AppException {
/* 16 */     ZhigAccountBS bs = new ZhigAccountBS();
/* 17 */     Long aaz001s = Long.valueOf(aaz001);
/* 18 */     return bs.fingByAaz(aaz001s);
/*    */   }
/*    */   
/*    */   public void zhigSave(ZhigAccountDTO dto) throws AppException {
/* 22 */     ZhigAccountBS bs = new ZhigAccountBS();
/* 23 */     bs.save(dto);
/*    */   }
/*    */ 
/*    */   
/*    */   public void jsjfhds() throws AppException {
/* 28 */     HBSession session = HBUtil.getHBSession();
/* 29 */     SysCal syscal = new SysCal();
/* 30 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*    */     try {
/* 32 */       CallableStatement proc = session.connection().prepareCall(
/* 33 */           "{call SBP_FUNDCOLLECT.p_monthlypatify(?,?,?,?,?)}");
/* 34 */       proc.setLong(1, syscal.getOpym().longValue());
/* 35 */       proc.setString(2, aae011);
/* 36 */       proc.setString(3, "1");
/* 37 */       proc.registerOutParameter(4, 4);
/* 38 */       proc.registerOutParameter(5, 12);
/* 39 */       proc.execute();
/* 40 */       int return_ret = proc.getInt(4);
/* 41 */       String return_msg = proc.getString(5);
/* 42 */       proc.close();
/* 43 */       if (return_ret == -1) {
/* 44 */         throw new AppException(return_msg);
/*    */       }
/* 46 */     } catch (Exception e) {
/* 47 */       throw new AppException("璋冪敤鐩寸缁撶畻缂磋垂鏍稿畾鍑洪敊", e);
/*    */     } 
/* 49 */     session.flush();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\zhigaccount\ZhigAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
