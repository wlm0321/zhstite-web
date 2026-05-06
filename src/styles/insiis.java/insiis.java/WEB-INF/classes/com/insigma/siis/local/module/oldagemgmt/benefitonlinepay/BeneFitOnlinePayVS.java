/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitonlinepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BeneFitOnlinePayBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayFormDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class BeneFitOnlinePayVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getCheckPerson(Long aac001) throws AppException {
/*  47 */     BeneFitOnlinePayBS bs = new BeneFitOnlinePayBS();
/*  48 */     bs.freeze(aac001);
/*  49 */     return (new BeneFitOnlinePayBS()).getCheckPerson(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkPersonInsure(Long aac001, String aae140) throws AppException {
/*  59 */     (new BeneFitOnlinePayBS()).checkPersonInsure(aac001, aae140, "0");
/*     */   }
/*     */   public boolean checkIndustrialInjuries(Long aac001) {
/*  62 */     return (new BeneFitOnlinePayBS()).checkIndustrialInjuries(aac001);
/*     */   }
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
/*     */   public BenefitCalculateDTO calculateBenefitOnline(Long aac001, String aae140, Long aae030, Long aac006, String eac044, String eac157, String jgnxzr) throws AppException {
/*  77 */     BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/*  78 */     BeneFitOnlinePayBS bsonline = new BeneFitOnlinePayBS();
/*  79 */     bsonline.freeze(aac001);
/*  80 */     benefitCalculateDTO.setAac001(aac001);
/*  81 */     benefitCalculateDTO.setAae140(aae140);
/*  82 */     benefitCalculateDTO.setAae042(aae030);
/*  83 */     benefitCalculateDTO.setFlag1("0");
/*     */     
/*  85 */     benefitCalculateDTO = bsonline.benifitInitialization(benefitCalculateDTO);
/*  86 */     List<BenefitDTO> list_aaz159 = bsonline.calculateBenefitOnline(aac001, aae140);
/*     */     
/*  88 */     bsonline.OldAccountAccrual(list_aaz159, "2", aae030);
/*     */     
/*  90 */     bsonline.createElementInfo(aac001, aae030);
/*     */     
/*  92 */     Long aae041 = bsonline.getAae041(list_aaz159, aac001, "2");
/*  93 */     benefitCalculateDTO.setAae041(aae041);
/*     */     
/*  95 */     Double eic008 = bsonline.getEic008all(list_aaz159);
/*  96 */     benefitCalculateDTO.setEic008(eic008);
/*     */     
/*  98 */     Double eic014 = (Double)bsonline.getCalcAvgWageIndex(list_aaz159, aac001, aac006, eac044).getKey();
/*  99 */     benefitCalculateDTO.setEic014(eic014);
/*     */     
/* 101 */     KeyAndValueDTO<Double, Double> dto = bsonline.getIncumbencyPersonnelAccount(list_aaz159);
/* 102 */     benefitCalculateDTO.setEic005((Double)dto.getKey());
/* 103 */     benefitCalculateDTO.setEic006((Double)dto.getValue());
/* 104 */     if ("01".equals(eac044)) {
/* 105 */       benefitCalculateDTO.setEic007((Double)dto.getValue());
/*     */     } else {
/* 107 */       benefitCalculateDTO.setEic007((Double)dto.getKey());
/*     */     } 
/* 109 */     if (eac044.equals("01")) {
/* 110 */       YearPolicyParaBS bs = new YearPolicyParaBS();
/* 111 */       benefitCalculateDTO.setAic249(Double.valueOf(bs.getYearPolicyPara("1001", Long.valueOf(eac157.substring(0, 6)))));
/* 112 */       if (!aae140.equals("13")) {
/* 113 */         benefitCalculateDTO.setAic250(Double.valueOf(bs.getYearPolicyPara("1002", Long.valueOf(eac157.substring(0, 6)))));
/*     */         
/* 115 */         Long aae042 = benefitCalculateDTO.getAae042();
/* 116 */         Long eac157_sw = Long.valueOf(eac157.substring(0, 6));
/* 117 */         if (eac157_sw.longValue() >= 201401L) {
/* 118 */           Long ryjfnx = Long.valueOf(0L);
/* 119 */           Long eac003 = Long.valueOf(0L);
/* 120 */           Long aic001 = Long.valueOf(0L);
/* 121 */           HBSession sess = HBUtil.getHBSession();
/* 122 */           CommonQueryBS query = new CommonQueryBS();
/* 123 */           query.setConnection(sess.connection());
/*     */           
/* 125 */           String sql = "";
/* 126 */           if (jgnxzr.equals("1")) {
/* 127 */             sql = "select (nvl(eac003,0)+nvl(aic079,0)) eac003 from (select sum(eac003) eac003 from (select distinct aae003,eac003 from ac43 where eac002='0' and aae017 = '0' and aae140 in ('10','13','11') and aac001 = " + 
/*     */               
/* 129 */               aac001 + ")) a," + 
/* 130 */               "(select nvl(sum(a.aic079),0) aic079 from  ica5 a where a.aae001 <1998 and a.aac001 = " + aac001 + ") b";
/*     */           } else {
/* 132 */             sql = "select (nvl(eac003,0)+nvl(aic079,0)) eac003 from (select sum(eac003) eac003 from (select distinct aae003,eac003 from ac43 where eac002='0' and aae017 = '0' and aae140 in ('10','13') and aac001 = " + 
/*     */               
/* 134 */               aac001 + ")) a," + 
/* 135 */               "(select nvl(sum(a.aic079),0) aic079 from  ica5 a where a.aae001 <1998 and a.aac001 = " + aac001 + ") b";
/*     */           } 
/*     */           
/* 138 */           query.setQuerySQL(sql);
/* 139 */           Vector<?> vector = query.query();
/* 140 */           Iterator<?> iterator = vector.iterator();
/* 141 */           if (iterator != null)
/*     */           {
/* 143 */             while (iterator.hasNext()) {
/*     */               
/* 145 */               HashMap tmp = (HashMap)iterator.next();
/* 146 */               eac003 = Long.valueOf(Long.parseLong(tmp.get("eac003").toString()));
/*     */             } 
/*     */           }
/*     */           
/* 150 */           String aaz159 = "";
/* 151 */           for (int i = 0; i < list_aaz159.size(); i++) {
/* 152 */             if (aaz159 == "") {
/* 153 */               aaz159 = ((BenefitDTO)list_aaz159.get(i)).getAaz159().toString();
/*     */             } else {
/* 155 */               aaz159 = String.valueOf(aaz159) + "," + ((BenefitDTO)list_aaz159.get(i)).getAaz159().toString();
/*     */             } 
/*     */           } 
/* 158 */           CommonQueryBS query1 = new CommonQueryBS();
/* 159 */           query1.setConnection(sess.connection());
/* 160 */           String sql1 = "select nvl(aic001,0) aic001 from ac02 where aaz159 in (" + aaz159 + ")";
/* 161 */           query1.setQuerySQL(sql1);
/* 162 */           Vector<?> vector1 = query1.query();
/* 163 */           Iterator<?> iterator1 = vector1.iterator();
/* 164 */           if (iterator1 != null)
/*     */           {
/* 166 */             while (iterator1.hasNext()) {
/*     */               
/* 168 */               HashMap tmp = (HashMap)iterator1.next();
/* 169 */               aic001 = Long.valueOf(aic001.longValue() + Long.parseLong(tmp.get("aic001").toString()));
/*     */             } 
/*     */           }
/* 172 */           ryjfnx = Long.valueOf(eac003.longValue() + aic001.longValue());
/*     */           
/* 174 */           Double aic250 = Double.valueOf(0.0D);
/* 175 */           if (ryjfnx.longValue() < 12L && ryjfnx.longValue() > 0L) {
/* 176 */             aic250 = Double.valueOf(2000.0D);
/* 177 */           } else if (ryjfnx.longValue() <= 180L) {
/* 178 */             aic250 = Double.valueOf(10000.0D);
/* 179 */           } else if (ryjfnx.longValue() > 180L) {
/* 180 */             Double temp = Double.valueOf(Math.ceil((ryjfnx.longValue() - 180L) / 12.0D) * 1000.0D);
/* 181 */             if (temp.doubleValue() > 15000.0D) {
/* 182 */               aic250 = Double.valueOf(25000.0D);
/*     */             } else {
/* 184 */               aic250 = Double.valueOf(temp.doubleValue() + 10000.0D);
/*     */             } 
/*     */           } 
/* 187 */           benefitCalculateDTO.setAic250(aic250);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 192 */     return benefitCalculateDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BenefitOncePayFormDTO benefitOncePayFormDTO) throws Exception {
/* 202 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 203 */     logDto.setAaa121("I10032");
/*     */     
/*     */     try {
/* 206 */       this.aaz002 = BusinessLogBS.initializeBusLog(logDto.getAaa121(), "2");
/* 207 */     } catch (Exception e) {
/* 208 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 210 */     BeneFitOnlinePayBS bs = new BeneFitOnlinePayBS(this.aaz002, benefitOncePayFormDTO);
/* 211 */     bs.save();
/*     */ 
/*     */     
/* 214 */     YgDTO dto1 = new YgDTO();
/* 215 */     dto1.setAaa121("A2401");
/* 216 */     dto1.setAac001(benefitOncePayFormDTO.getAac001().toString());
/* 217 */     dto1.setFunctionid("A2401");
/* 218 */     dto1.setSyncStatus("I");
/* 219 */     dto1.setSystemid("003");
/* 220 */     dto1.setFromdata("0");
/* 221 */     dto1.setEae024("0");
/* 222 */     YgBS ygbs = new YgBS();
/* 223 */     ygbs.jfjlshenbao(dto1);
/*     */ 
/*     */     
/* 226 */     Thread.sleep(2000L);
/*     */ 
/*     */     
/* 229 */     YgDTO dto2 = new YgDTO();
/* 230 */     dto2.setAaa121("A2402");
/* 231 */     dto2.setAac001(benefitOncePayFormDTO.getAac001().toString());
/* 232 */     dto2.setFunctionid("A2402");
/* 233 */     dto2.setSyncStatus("I");
/* 234 */     dto2.setSystemid("003");
/* 235 */     dto2.setFromdata("0");
/* 236 */     dto2.setEae024("0");
/* 237 */     YgBS ygbs2 = new YgBS();
/* 238 */     ygbs2.jfjlshouli(dto2);
/*     */ 
/*     */     
/* 241 */     AuditManager.addAudit(this.aaz002);
/* 242 */     PrintManager.addBillPrint("JX01051604", "", "aaz002 " + this.aaz002, true, 1);
/* 243 */     PrintManager.addBillPrint("JX01051605", "", "aaz002 " + this.aaz002, true, 2);
/* 244 */     PrintManager.addBillPrint("JX01051606", "", "aaz002 " + this.aaz002, true, 3);
/* 245 */     return this.aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 252 */     BeneFitOnlinePayBS bs = new BeneFitOnlinePayBS(aaz002);
/* 253 */     bs.audit();
/* 254 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */ 
/*     */     
/* 257 */     HBSession session = HBUtil.getHBSession();
/* 258 */     SQLQuery query = session
/* 259 */       .createSQLQuery("Select e.aaa121,a.aaz002,a.aae002, a.eac046,a.aac001,b.eac001,b.aac003,a.aaz001,c.aab001,f.aab004, c.aab019,c.aab020,a.aae140, a.eic014,a.eic007,a.eic008,a.aic249,a.aic250,a.aae008,a.aae009,a.aae010,a.eaz049,b.aac003 From ic05 a,ac01 b,ab01 c,aa50 d, ae02 e,ae10 f Where a.aac001 = b.aac001 And a.aaz001 = c.aaz001  And c.aaz001 = f.aaz001 And a.aaz308 = d.aaz308 And  d.aaz002 = e.aaz002 And a.aaz002 = :aaz002");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 267 */     query.setLong("aaz002", aaz002.longValue());
/* 268 */     Iterator<Object[]> ite = query.list().iterator();
/* 269 */     if (!ite.hasNext()) {
/* 270 */       throw new AppException("鏈壘鍒板吇鑰佸湪鑱岀粓姝竴娆℃€ф敮浠樹簨浠?);
/*     */     }
/* 272 */     Long ac001new = Long.valueOf(0L);
/* 273 */     Double eac046 = Double.valueOf(0.0D);
/* 274 */     String aac003 = "";
/* 275 */     while (ite.hasNext()) {
/* 276 */       Object[] obj = ite.next();
/* 277 */       eac046 = Double.valueOf(obj[3].toString());
/* 278 */       ac001new = Long.valueOf(obj[4].toString());
/* 279 */       aac003 = String.valueOf(obj[22].toString());
/*     */     } 
/*     */ 
/*     */     
/* 283 */     YgDTO dto = new YgDTO();
/* 284 */     dto.setAaa121("A2403");
/* 285 */     dto.setAac001(ac001new.toString());
/* 286 */     dto.setFunctionid("A2403");
/* 287 */     dto.setSyncStatus("I");
/* 288 */     dto.setSystemid("003");
/* 289 */     dto.setFromdata("0");
/* 290 */     dto.setEae024("0");
/* 291 */     YgBS ygbs = new YgBS();
/*     */     try {
/* 293 */       ygbs.jfjlbanli(dto);
/* 294 */     } catch (Exception e1) {
/*     */       
/* 296 */       e1.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 300 */       Thread.sleep(2000L);
/* 301 */     } catch (InterruptedException e1) {
/*     */       
/* 303 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 307 */     YgDTO dto2 = new YgDTO();
/* 308 */     dto2.setAaa121("A2404");
/* 309 */     dto2.setAac001(ac001new.toString());
/* 310 */     dto2.setFunctionid("A2404");
/* 311 */     dto2.setSyncStatus("I");
/* 312 */     dto2.setSystemid("003");
/* 313 */     dto2.setFromdata("0");
/* 314 */     dto2.setEae024("0");
/* 315 */     dto2.setTotle(eac046);
/* 316 */     YgBS ygbs2 = new YgBS();
/*     */     try {
/* 318 */       ygbs2.jfjlbanjie(dto2);
/* 319 */     } catch (Exception e) {
/* 320 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 324 */       Thread.sleep(2000L);
/* 325 */     } catch (InterruptedException e1) {
/* 326 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 330 */     YgDTO dto3 = new YgDTO();
/* 331 */     dto3.setAaa121("A2405");
/* 332 */     dto3.setAac001(ac001new.toString());
/* 333 */     dto3.setFunctionid("A2405");
/* 334 */     dto3.setSyncStatus("I");
/* 335 */     dto3.setSystemid("003");
/* 336 */     dto3.setFromdata("0");
/* 337 */     dto3.setEae024("0");
/* 338 */     dto3.setTotle(eac046);
/* 339 */     dto3.setZfperson(aac003);
/* 340 */     YgBS ygbs3 = new YgBS();
/*     */     try {
/* 342 */       ygbs3.jfjlzhixing(dto3);
/* 343 */     } catch (Exception e) {
/* 344 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitonlinepay\BeneFitOnlinePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
