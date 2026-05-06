/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.balanceaccount;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.BalanceAccountBS;
/*     */ import com.insigma.siis.local.module.accoutmgmt.balanceaccount.BalanceAccountDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ 
/*     */ public class BalanceAccountylVS
/*     */   extends VSSupport {
/*     */   public boolean fingByAaz(String aaz001) throws AppException {
/*  17 */     BalanceAccountBS bs = new BalanceAccountBS();
/*  18 */     Long aaz001s = Long.valueOf(aaz001);
/*  19 */     return bs.fingByAaz(aaz001s);
/*     */   }
/*     */   
/*     */   public void balanSaveyl(Long aaz001, Long aae002, String operate) throws AppException {
/*  23 */     BalanceAccountBS bs = new BalanceAccountBS();
/*  24 */     bs.saveyl(aaz001, aae002, operate);
/*     */   }
/*     */   
/*     */   public void balanceTowSaveyl(BalanceAccountDTO dto) throws AppException {
/*  28 */     BalanceAccountBS bs = new BalanceAccountBS();
/*  29 */     bs.huitueiyl(dto);
/*     */   }
/*     */   
/*     */   public void checkSengPerson(Long aae002) throws AppException {
/*  33 */     HBSession sess = HBUtil.getHBSession();
/*  34 */     BalanceAccountBS bs = new BalanceAccountBS();
/*  35 */     if (bs.checkJieSuan(aae002)) {
/*  36 */       HBTransaction trans = null;
/*     */       try {
/*  38 */         trans = sess.beginTransaction();
/*     */         
/*  40 */         bs.checkSeng(aae002);
/*  41 */         trans.commit();
/*  42 */       } catch (Exception e) {
/*     */         
/*  44 */         if (trans != null)
/*  45 */           trans.rollback(); 
/*  46 */         throw new AppException(e.getMessage());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void jsjfhds() throws AppException {
/*  53 */     HBSession session = HBUtil.getHBSession();
/*  54 */     SysCal syscal = new SysCal();
/*  55 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     try {
/*  57 */       CallableStatement proc = session.connection().prepareCall(
/*  58 */           "{call SBP_FUNDCOLLECT.p_Monthlycollectionpatify(?,?,?,?,?)}");
/*  59 */       proc.setLong(1, syscal.getOpym().longValue());
/*  60 */       proc.setString(2, aae011);
/*  61 */       proc.setString(3, "1");
/*  62 */       proc.registerOutParameter(4, 4);
/*  63 */       proc.registerOutParameter(5, 12);
/*  64 */       proc.execute();
/*  65 */       int return_ret = proc.getInt(4);
/*  66 */       String return_msg = proc.getString(5);
/*  67 */       proc.close();
/*  68 */       if (return_ret == -1) {
/*  69 */         throw new AppException(return_msg);
/*     */       }
/*  71 */     } catch (Exception e) {
/*  72 */       throw new AppException("璋冪敤缁撶畻缂磋垂鏍稿畾鍑洪敊", e);
/*     */     } 
/*  74 */     session.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public void scybtzs() throws AppException {
/*  79 */     HBSession session = HBUtil.getHBSession();
/*  80 */     SysCal syscal = new SysCal();
/*     */     try {
/*  82 */       CallableStatement proc = session.connection().prepareCall(
/*  83 */           "{call Personcalculate.p_YbFoundSave(?,?,?)}");
/*  84 */       proc.setLong(1, syscal.getOpym().longValue());
/*  85 */       proc.registerOutParameter(2, 4);
/*  86 */       proc.registerOutParameter(3, 12);
/*  87 */       proc.execute();
/*  88 */       int return_ret = proc.getInt(2);
/*  89 */       String return_msg = proc.getString(3);
/*  90 */       proc.close();
/*  91 */       if (return_ret == -1) {
/*  92 */         throw new AppException(return_msg);
/*     */       }
/*  94 */     } catch (Exception e) {
/*  95 */       throw new AppException("璋冪敤鐢熸垚鎸囨爣鍑洪敊", e);
/*     */     } 
/*  97 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void sczbs() throws AppException {
/* 103 */     HBSession session = HBUtil.getHBSession();
/* 104 */     SysCal syscal = new SysCal();
/*     */     try {
/* 106 */       CallableStatement proc = session.connection().prepareCall(
/* 107 */           "{call sbp_benefitpaybala.P_Reports(?,?)}");
/* 108 */       proc.setLong(1, syscal.getOpym().longValue());
/* 109 */       proc.setString(2, "1");
/* 110 */       proc.execute();
/* 111 */     } catch (Exception e) {
/* 112 */       throw new AppException("璋冪敤鐢熸垚鎸囨爣鍑洪敊", e);
/*     */     } 
/* 114 */     session.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\balanceaccount\BalanceAccountylVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
