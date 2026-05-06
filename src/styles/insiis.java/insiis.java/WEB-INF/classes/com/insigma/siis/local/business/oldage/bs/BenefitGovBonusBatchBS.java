/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace5;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitGovBonusBatchDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitGovBonusBatchBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<BenefitGovBonusBatchDTO> loadPersonInfo(Long aaz001) throws AppException {
/*  30 */     HBSession session = HBUtil.getHBSession();
/*  31 */     String sql = "Select a.aac001,a.aaz001,d.eac001,d.aac003,d.aae135,to_char(b.aic162,'yyyymmdd') aic162,a.eae007, b.eic090, b.eic091, b.eic092, c.aae041,c.aae019 From Ac60 a, Ic10 b, Ac61 c,ac01 d Where a.Aac001 = b.Aac001 And b.Aae140 = '11' And a.Eae003 = '11' And a.Aac001 = c.Aac001 And c.Aaa036 = '111801' And a.Aae116 = '0' And a.aac001=d.aac001 And a.Aaz001 = " + 
/*     */       
/*  33 */       aaz001;
/*  34 */     CommonQueryBS query = new CommonQueryBS();
/*  35 */     query.setConnection(session.connection());
/*  36 */     query.setQuerySQL(sql);
/*  37 */     Vector<?> vector = query.query();
/*  38 */     Iterator<?> iterator = vector.iterator();
/*  39 */     List<BenefitGovBonusBatchDTO> list = new ArrayList<BenefitGovBonusBatchDTO>();
/*     */     
/*  41 */     if (iterator.hasNext()) {
/*  42 */       while (iterator.hasNext()) {
/*  43 */         BenefitGovBonusBatchDTO dto = new BenefitGovBonusBatchDTO();
/*  44 */         HashMap tmp = (HashMap)iterator.next();
/*  45 */         if (tmp.get("aac001") != null)
/*  46 */           dto.setAac001(Long.valueOf(tmp.get("aac001").toString())); 
/*  47 */         if (tmp.get("aaz001") != null)
/*  48 */           dto.setAaz001(Long.valueOf(tmp.get("aaz001").toString())); 
/*  49 */         if (tmp.get("eac001") != null)
/*  50 */           dto.setEac001(tmp.get("eac001").toString()); 
/*  51 */         if (tmp.get("aac003") != null)
/*  52 */           dto.setAac003(tmp.get("aac003").toString()); 
/*  53 */         if (tmp.get("aae135") != null) {
/*  54 */           dto.setAae135(tmp.get("aae135").toString());
/*     */         }
/*  56 */         if (tmp.get("aic162") != null)
/*  57 */           dto.setAic162(tmp.get("aic162").toString()); 
/*  58 */         if (tmp.get("eae007") != null) {
/*  59 */           dto.setEae007(Long.valueOf(tmp.get("eae007").toString()));
/*     */         }
/*  61 */         if (tmp.get("eic090") != null)
/*  62 */           dto.setEic090(tmp.get("eic090").toString()); 
/*  63 */         if (tmp.get("eic091") != null)
/*  64 */           dto.setEic091(tmp.get("eic091").toString()); 
/*  65 */         if (tmp.get("eic092") != null) {
/*  66 */           dto.setEic092(tmp.get("eic092").toString());
/*     */         }
/*  68 */         if (tmp.get("aae041") != null)
/*  69 */           dto.setAae041(Long.valueOf(tmp.get("aae041").toString())); 
/*  70 */         if (tmp.get("aae019") != null) {
/*  71 */           dto.setAae019(Double.valueOf(tmp.get("aae019").toString()));
/*     */         }
/*  73 */         list.add(dto);
/*     */       } 
/*     */     }
/*  76 */     return list;
/*     */   }
/*     */   
/*     */   public void save(Long aaz001, Long aaz002) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACE5");
/*  82 */     Ace5 ace5 = new Ace5();
/*  83 */     ace5.setAaz002(aaz002);
/*  84 */     ace5.setAaz308(aaz308);
/*  85 */     ace5.setAae002((new SysCal()).getPyym());
/*  86 */     ace5.setAaz001(Long.valueOf(0L));
/*  87 */     ace5.setEae003("11");
/*  88 */     ace5.setAaa036("111803");
/*  89 */     ace5.setEae029("0");
/*  90 */     ace5.setEae030(Double.valueOf(0.0D));
/*  91 */     ace5.setAae041((new SysCal()).getPyym());
/*  92 */     ace5.setAae042((new SysCal()).getPyym());
/*  93 */     sess.save(ace5);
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
/*     */ 
/*     */ 
/*     */     
/* 127 */     sess.flush();
/*     */ 
/*     */     
/* 130 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 133 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAY.P_BenefitBatAdj_bonus(?,?) }");
/* 134 */       proc.setLong(1, aaz308.longValue());
/* 135 */       proc.setLong(2, 0L);
/* 136 */       proc.execute();
/* 137 */     } catch (Exception e) {
/* 138 */       throw new AppException("寰呴亣鎵归噺璋冩暣澶辫触", e);
/*     */     } 
/* 140 */     sess.flush();
/*     */     try {
/* 142 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAY.P_BenefitBatAdj(?) }");
/* 143 */       proc.setLong(1, aaz308.longValue());
/* 144 */       proc.execute();
/* 145 */     } catch (Exception e) {
/* 146 */       throw new AppException("寰呴亣鎵归噺璋冩暣瀹℃牳澶辫触", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitGovBonusBatchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
