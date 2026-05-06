/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.supplementaryPayVerify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc50;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.supplementaryPayVerify.SupplementaryPayVerifyDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SupplementaryPayVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void auditpass(SupplementaryPayVerifyDTO ccdto) throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     Query query = sess.createQuery("from Kc50 a where a.aaz328=:aaz328");
/*  34 */     query.setLong("aaz328", ccdto.getAaz328().longValue());
/*  35 */     List<Kc50> kc50Lst = query.list();
/*  36 */     if (kc50Lst.size() > 0) {
/*  37 */       Kc50 kc50 = kc50Lst.get(0);
/*  38 */       if ("1".equals(kc50.getAae016())) {
/*  39 */         throw new AppException("鏁版嵁宸插鏍革紝鏃犻渶鍐嶆瀹℃牳锛?);
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*  44 */       Long ead001 = null;
/*  45 */       Connection conn = HBUtil.getHBSession().connection();
/*     */       
/*     */       try {
/*  48 */         CallableStatement proc = conn.prepareCall("{ call SBM_MEDCARE.P_Confirm(?,?,?,?) }");
/*     */         
/*  50 */         proc.setLong(1, kc50.getAaz328().longValue());
/*  51 */         proc.registerOutParameter(2, 4);
/*  52 */         proc.registerOutParameter(3, 4);
/*  53 */         proc.registerOutParameter(4, 12);
/*  54 */         proc.execute();
/*  55 */         Integer retcode = Integer.valueOf(proc.getInt(3));
/*  56 */         ead001 = Long.valueOf(proc.getLong(2));
/*  57 */         if (retcode.intValue() < 0) {
/*  58 */           throw new AppException(proc.getString(4));
/*     */         }
/*  60 */       } catch (SQLException e) {
/*  61 */         throw new AppException(e.toString());
/*     */       } 
/*     */       
/*  64 */       if (ccdto.getAke008().doubleValue() < 0.0D) {
/*  65 */         FinanceTradeInterface trade = new FinanceTradeInterface();
/*  66 */         List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/*  67 */         FinanceTradeInterfaceDTO dto = new FinanceTradeInterfaceDTO();
/*  68 */         dto.setEad001(ead001);
/*  69 */         dto.setFlag("1");
/*  70 */         list.add(dto);
/*  71 */         if (ccdto.getAkc265().equals("1")) {
/*  72 */           trade.FinanceCZ615Trade1(ccdto.getAac001(), Long.valueOf(0L), list, "090001");
/*     */         } else {
/*  74 */           trade.FinanceCZ615Trade1(Long.valueOf(0L), Long.valueOf(Long.parseLong(ccdto.getAaz107())), list, "090001");
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*  79 */       kc50.setEad001(ead001);
/*  80 */       kc50.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  81 */       kc50.setAae015(HBUtil.getSysdate());
/*  82 */       kc50.setAae016("1");
/*  83 */       sess.update(kc50);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void auditnopass(SupplementaryPayVerifyDTO ccdto) throws AppException {
/*  94 */     HBSession sess = HBUtil.getHBSession();
/*  95 */     Query query = sess.createQuery("from Kc50 a where a.aaz328=:aaz328");
/*  96 */     query.setLong("aaz328", ccdto.getAaz328().longValue());
/*  97 */     List<Kc50> kc50Lst = query.list();
/*  98 */     if (kc50Lst.size() > 0) {
/*  99 */       Kc50 kc50 = kc50Lst.get(0);
/* 100 */       if ("1".equals(kc50.getAae016())) {
/* 101 */         throw new AppException("鏁版嵁宸插鏍革紝涓嶈兘浣滃簾锛?);
/*     */       }
/*     */       
/* 104 */       kc50.setAae016("2");
/* 105 */       sess.update(kc50);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\supplementaryPayVerify\SupplementaryPayVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
