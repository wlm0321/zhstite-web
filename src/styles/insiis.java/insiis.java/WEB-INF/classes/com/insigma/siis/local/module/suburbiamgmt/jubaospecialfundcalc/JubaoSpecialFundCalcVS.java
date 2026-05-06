/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jubaospecialfundcalc;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredApplyDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredcontrApplyBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredcontrApplyDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JubaoSpecialFundCalcBS;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class JubaoSpecialFundCalcVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String PaymentOver15Years(Long aac001) throws AppException {
/*  36 */     JubaoSpecialFundCalcBS bs = new JubaoSpecialFundCalcBS();
/*  37 */     return bs.PaymentOver15Years(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkPersonStatus(Long aac001) throws AppException {
/*  45 */     JubaoSpecialFundCalcBS bs = new JubaoSpecialFundCalcBS();
/*  46 */     bs.checkPersonStatus(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getInsureInfo(Long aac001) throws AppException {
/*  55 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/*  56 */     return bs.getInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkPersonCollect(Long aac001) throws AppException {
/*  64 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/*  65 */     return bs.checkPersonNowCollect(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JuBaoDeferredApplyDTO queryCollectInfo(Long aac001, Long aaz159) throws AppException {
/*  75 */     JubaoSpecialFundCalcBS bs = new JubaoSpecialFundCalcBS();
/*  76 */     return bs.queryCollectInfo(aac001, aaz159);
/*     */   }
/*     */   
/*     */   public JuBaoDeferredApplyDTO queryCollectInfo2(Long aac001, Long aaz159) throws AppException {
/*  80 */     JubaoSpecialFundCalcBS bs = new JubaoSpecialFundCalcBS();
/*  81 */     return bs.queryCollectInfo2(aac001, aaz159);
/*     */   }
/*     */   
/*     */   public List<JuBaoDeferredcontrApplyDTO> calc(Long aac001, Long aaz159, String grid1) throws AppException {
/*  85 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/*  86 */     JubaoSpecialFundCalcBS calcbs = new JubaoSpecialFundCalcBS();
/*  87 */     JSONArray jList = JSONArray.fromObject(grid1);
/*  88 */     String eac068 = calcbs.getPersonStatus(aac001);
/*     */     
/*  90 */     List<JuBaoDeferredcontrApplyDTO> list = new ArrayList<JuBaoDeferredcontrApplyDTO>();
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*  92 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 a where  a.aac001=" + aac001 + " and a.aae140='12' order by a.aaz157 desc").list();
/*  93 */     if (li_ac20.size() < 1) {
/*  94 */       throw new AppException("璇ヤ汉鍛樺弬淇濅俊鎭湁璇?);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 104 */     for (int i = 0; i < jList.size(); i++) {
/* 105 */       JSONObject jObj = jList.getJSONObject(i);
/* 106 */       boolean checked = jObj.getBoolean("check");
/* 107 */       if (checked) {
/* 108 */         JuBaoDeferredcontrApplyDTO dto = new JuBaoDeferredcontrApplyDTO();
/* 109 */         dto.setAaa115(jObj.getString("aaa115"));
/* 110 */         dto.setAae001(Long.valueOf(jObj.getString("aae001")));
/* 111 */         dto.setAic020(Double.valueOf(jObj.getString("aic020")));
/* 112 */         dto.setEac003(Long.valueOf(jObj.getString("eac003")));
/* 113 */         dto.setAae026(Double.valueOf(0.0D));
/*     */         
/* 115 */         if (dto.getAaa115().equals("8"))
/*     */         {
/*     */           
/* 118 */           if ((eac068 != null && (eac068.equals("14") || eac068.equals("18"))) || 
/* 119 */             eac068.equals("12") || eac068.equals("10") || eac068.equals("13")) {
/* 120 */             if (((Ac20)li_ac20.get(0)).getAaz289().longValue() - 1204L == 0L) {
/* 121 */               dto.setAae024(dto.getAic020());
/*     */             } else {
/* 123 */               dto.setAae022(Double.valueOf(dto.getAic020().doubleValue() * 0.35D));
/* 124 */               dto.setAae024(Double.valueOf(dto.getAic020().doubleValue() - dto.getAae022().doubleValue()));
/*     */             } 
/* 126 */           } else if (!eac068.equals("9")) {
/* 127 */             Double buzhu = Double.valueOf(0.0D);
/* 128 */             if (dto.getAae001().longValue() == DateUtil.sysDateToNum().longValue() / 10000L - 1L)
/*     */             {
/* 130 */               dto.setAae024(Double.valueOf(0.0D));
/*     */             }
/*     */ 
/*     */ 
/*     */             
/* 135 */             dto.setAae022(Double.valueOf(Math.floor(dto.getAic020().doubleValue() - buzhu.doubleValue())));
/* 136 */             dto.setAae026(Double.valueOf(Math.floor(buzhu.doubleValue())));
/*     */           
/*     */           }
/*     */           else {
/*     */             
/* 141 */             Double buzhu = calcbs.calcLandLittleJiaofei(aac001, Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L), dto.getEac003());
/* 142 */             dto.setAae026(buzhu);
/* 143 */             dto.setAae022(Double.valueOf(Math.floor(dto.getAic020().doubleValue() - buzhu.doubleValue())));
/* 144 */             if (dto.getAae001().longValue() == DateUtil.sysDateToNum().longValue() / 10000L - 1L)
/*     */             {
/* 146 */               dto.setAae024(Double.valueOf(0.0D));
/*     */             }
/*     */           } 
/*     */         }
/*     */         
/* 151 */         if (dto.getAaa115().equals("4")) {
/* 152 */           if ((eac068 != null && (eac068.equals("14") || eac068.equals("18"))) || 
/* 153 */             eac068.equals("12") || eac068.equals("10") || eac068.equals("13")) {
/* 154 */             if (((Ac20)li_ac20.get(0)).getAaz289().longValue() - 1204L == 0L) {
/* 155 */               dto.setAae024(Double.valueOf(dto.getAic020().doubleValue() * dto.getEac003().longValue()));
/* 156 */               dto.setAae022(Double.valueOf(0.0D));
/*     */             } else {
/* 158 */               dto.setAae022(Double.valueOf(dto.getAic020().doubleValue() * 0.35D * dto.getEac003().longValue()));
/* 159 */               dto.setAae024(Double.valueOf(dto.getAic020().doubleValue() * dto.getEac003().longValue() - dto.getAae022().doubleValue()));
/*     */             } 
/*     */           } else {
/* 162 */             dto.setAae022(Double.valueOf(Math.floor(dto.getAic020().doubleValue() * dto.getEac003().longValue())));
/* 163 */             Long aae001 = bs.checkPersonCollect(aac001, aaz159);
/* 164 */             Double aae024 = Double.valueOf(0.0D);
/* 165 */             if (aae001.longValue() == 2009L) {
/* 166 */               YearPolicyParaBS parabs = new YearPolicyParaBS();
/* 167 */               for (int j = 0; j < dto.getEac003().longValue(); j++) {
/*     */ 
/*     */                 
/* 170 */                 if (dto.getAic020().doubleValue() == 500.0D) {
/* 171 */                   aae024 = Double.valueOf(aae024.doubleValue() + 30.0D);
/*     */                 } else {
/* 173 */                   aae024 = Double.valueOf(aae024.doubleValue() + parabs.getYearPolicyPara("1711", Long.valueOf((dto.getAae001().longValue() - j) * 100L + 1L)));
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */ 
/*     */             
/* 179 */             dto.setAae024(aae024);
/* 180 */             if (eac068.equals("9")) {
/* 181 */               Double buzhu = calcbs.calcLandLittleJiaofei(aac001, Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L), dto.getEac003());
/* 182 */               dto.setAae026(buzhu);
/* 183 */               dto.setAae022(Double.valueOf(Math.floor(dto.getAae022().doubleValue() - buzhu.doubleValue())));
/*     */             } 
/*     */           } 
/*     */         }
/*     */         
/* 188 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 191 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(JuBaoDeferredcontrApplyDTO dto) throws AppException {
/* 202 */     JSONArray jList2 = JSONArray.fromObject(dto.getGrid2Data());
/* 203 */     Long aae001 = Long.valueOf(0L);
/* 204 */     for (int i = 0; i < jList2.size(); i++) {
/* 205 */       JSONObject jObj = jList2.getJSONObject(i);
/* 206 */       Long temp = Long.valueOf(jObj.getString("aae001"));
/* 207 */       if (aae001.longValue() == 0L) {
/* 208 */         aae001 = temp;
/*     */       }
/* 210 */       if (aae001.longValue() != 0L && aae001.longValue() < temp.longValue()) {
/* 211 */         aae001 = temp;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 217 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 218 */     List<JuBaoDeferredcontrApplyDTO> list = new ArrayList<JuBaoDeferredcontrApplyDTO>();
/*     */     
/* 220 */     for (int j = 0; j < jList.size(); j++) {
/* 221 */       JSONObject jObj = jList.getJSONObject(j);
/* 222 */       boolean checked = jObj.getBoolean("check");
/* 223 */       if (checked) {
/* 224 */         JuBaoDeferredcontrApplyDTO deferreddto = new JuBaoDeferredcontrApplyDTO();
/* 225 */         deferreddto.setAaa115(jObj.getString("aaa115"));
/* 226 */         deferreddto.setAae001(Long.valueOf(jObj.getString("aae001")));
/* 227 */         deferreddto.setAic020(Double.valueOf(jObj.getString("aic020")));
/* 228 */         deferreddto.setEac003(Long.valueOf(jObj.getString("eac003")));
/* 229 */         deferreddto.setAae022(Double.valueOf(jObj.getString("aae022")));
/* 230 */         deferreddto.setAae024(Double.valueOf(jObj.getString("aae024")));
/* 231 */         deferreddto.setAae026(Double.valueOf(jObj.getString("aae026")));
/* 232 */         list.add(deferreddto);
/*     */       } 
/*     */     } 
/* 235 */     JubaoSpecialFundCalcBS bs = new JubaoSpecialFundCalcBS();
/* 236 */     bs.checkPersonStatus(dto.getAac001());
/*     */     
/* 238 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20093", "1");
/* 239 */     bs.save(list, dto.getAac001(), dto.getAaz159(), aaz002, aae001);
/* 240 */     AuditManager.addAudit(aaz002);
/* 241 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 250 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jubaospecialfundcalc\JubaoSpecialFundCalcVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
