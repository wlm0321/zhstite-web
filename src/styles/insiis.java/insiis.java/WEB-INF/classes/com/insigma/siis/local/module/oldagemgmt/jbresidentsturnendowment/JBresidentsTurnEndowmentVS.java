/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbresidentsturnendowment;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBresidentsTurnEndowmentBS;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac70;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbpaymentapproved.JBPaymentApprovedDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbresidentsturnendowment.JBYearmonthDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbresidentsturnendowment.JBresidentsTurnEndowmentDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JBresidentsTurnEndowmentVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Long save(JBresidentsTurnEndowmentDTO JBCalcDTO) throws AppException {
/*  44 */     JBresidentsTurnEndowmentBS jbbs = new JBresidentsTurnEndowmentBS();
/*  45 */     Long aaz002 = null;
/*     */     try {
/*  47 */       aaz002 = BusinessLogBS.initializeBusLog("T20009", "1");
/*  48 */     } catch (Exception e) {
/*  49 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  51 */     JBCalcDTO.setAaz002(aaz002);
/*  52 */     jbbs.save(JBCalcDTO);
/*  53 */     JSONArray jList3 = JSONArray.fromObject(JBCalcDTO.getGrid1Data());
/*  54 */     String jj = "";
/*  55 */     for (int i = 0; i < jList3.size(); i++) {
/*  56 */       JSONObject jo = jList3.getJSONObject(i);
/*  57 */       jj = String.valueOf(jj) + jo.getString("zsnx") + ",";
/*     */     } 
/*  59 */     jj = jj.substring(0, jj.length() - 1);
/*  60 */     PrintManager.addBillPrint("JX01010116", "", "aaz002 " + aaz002 + " aae005 " + JBCalcDTO.getAae005() + " jfny " + jj + " aae013 " + JBCalcDTO.getaae013(), true, 1);
/*     */     
/*  62 */     AuditManager.addAudit(aaz002);
/*  63 */     return aaz002;
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/*  66 */     JBresidentsTurnEndowmentBS bs = new JBresidentsTurnEndowmentBS(aaz002);
/*  67 */     bs.audit();
/*  68 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */   
/*     */   public List<Ac02> checkgetPersonInfo(Long aac001) throws AppException {
/*  72 */     HBSession session = HBUtil.getHBSession();
/*  73 */     Query query1 = session
/*  74 */       .createQuery("from Ac70 a where a.aac001=:aac001 ");
/*  75 */     query1.setLong("aac001", aac001.longValue());
/*     */     
/*  77 */     List<Ac70> list1 = query1.list();
/*  78 */     if (list1.size() > 0) {
/*  79 */       Query query2 = session.createQuery("from Ic06 a where a.aac001=:aac001 and a.eic023='35'");
/*  80 */       query2.setLong("aac001", aac001.longValue());
/*  81 */       if (query2.list().size() <= 0) {
/*  82 */         throw new AppException("璇ヤ汉鍛樺凡鍙傚姞杩囨姌绠椾笟鍔?");
/*     */       }
/*     */     } 
/*     */     
/*  86 */     StringBuffer sb = new StringBuffer();
/*     */     
/*  88 */     sb.append("select b.aae140 from ac02  b where b.aac001=" + aac001 + "  and b.aac008='1' order by b.aae140");
/*     */     
/*  90 */     CommonQueryBS query = new CommonQueryBS();
/*  91 */     query.setConnection(session.connection());
/*  92 */     query.setQuerySQL(sb.toString());
/*  93 */     List<Ac02> list = null;
/*  94 */     Vector<?> vector = query.query();
/*  95 */     Iterator<?> iterator = vector.iterator();
/*  96 */     if (iterator.hasNext()) {
/*  97 */       list = new LinkedList<Ac02>();
/*  98 */       while (iterator.hasNext()) {
/*  99 */         Ac02 dto = new Ac02();
/* 100 */         HashMap tmp = (HashMap)iterator.next();
/* 101 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 102 */         dto.getAac001();
/* 103 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 106 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public BenefitTerminateDTO calculateBenefit(Long aac001, Long eac061) throws AppException {
/* 111 */     JBresidentsTurnEndowmentBS jbBS = new JBresidentsTurnEndowmentBS();
/*     */ 
/*     */ 
/*     */     
/* 115 */     PersonnelInsuranceDTO personnelInsuranceDTO = new PersonnelInsuranceDTO();
/* 116 */     personnelInsuranceDTO = getAaz159ByAae140(aac001);
/*     */     
/* 118 */     AccountBS.calculatertAccount(personnelInsuranceDTO.getAaz159(), eac061, "4");
/* 119 */     AccountBS.calculatertAccount(personnelInsuranceDTO.getAaz159s(), eac061, "4");
/*     */     
/* 121 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/* 122 */     benefitChangedDTO.setAac001(aac001);
/* 123 */     benefitChangedDTO.setAaz159(personnelInsuranceDTO.getAaz159());
/* 124 */     benefitChangedDTO.setAaz159s(personnelInsuranceDTO.getAaz159s());
/* 125 */     benefitChangedDTO.setEac061(eac061);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     return jbBS.calculateBenefit(benefitChangedDTO);
/*     */   }
/*     */   public List<JBPaymentApprovedDTO> getPersonInfo(Long aac001) throws AppException {
/* 133 */     JBresidentsTurnEndowmentBS bs = new JBresidentsTurnEndowmentBS();
/* 134 */     return bs.getPersonInfo(aac001);
/*     */   }
/*     */   
/*     */   public List<JBYearmonthDTO> calculateyear(Long aac001, Long qtzf4, String biaoji) throws NumberFormatException, AppException {
/* 138 */     List<JBYearmonthDTO> list = null;
/* 139 */     SysCal syscal = new SysCal();
/* 140 */     list = new LinkedList<JBYearmonthDTO>();
/* 141 */     JBresidentsTurnEndowmentBS bs = new JBresidentsTurnEndowmentBS();
/* 142 */     List<Ac43> ac43lst = JBresidentsTurnEndowmentBS.getAc43info(aac001);
/* 143 */     List<Ac43> ac43lstzd = JBresidentsTurnEndowmentBS.getAc43infozd(aac001);
/* 144 */     Long aae030 = Long.valueOf(0L);
/*     */ 
/*     */     
/* 147 */     String age = HBUtil.getHBSession().createSQLQuery("select decode(aac004,'1',sbp_common.F_AddMonths(aac006,720),sbp_common.F_AddMonths(aac006,600)) from Ac01 where aac001=" + aac001).list().get(0).toString();
/*     */     
/* 149 */     if (ac43lstzd != null && !ac43lstzd.isEmpty()) {
/* 150 */       aae030 = ((Ac43)ac43lstzd.get(0)).getAae003();
/*     */     } else {
/* 152 */       aae030 = Long.valueOf(0L);
/*     */     } 
/* 154 */     int date_s = 0;
/* 155 */     if (ac43lst.size() > 0) {
/* 156 */       date_s = ((Ac43)ac43lst.get(ac43lst.size() - 1)).getAae003().intValue();
/*     */     } else {
/* 158 */       date_s = Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)).intValue();
/*     */     } 
/* 160 */     int l = 0;
/*     */     
/* 162 */     if (!biaoji.equals("true"))
/*     */     {
/*     */       
/* 165 */       if (ac43lstzd.size() > 0) {
/* 166 */         if (((Ac43)ac43lstzd.get(0)).getAae003().longValue() < ((Ac43)ac43lst.get(ac43lst.size() - 1)).getAae003().longValue()) {
/* 167 */           int month1 = DateUtil.monthsBetween_L(Long.valueOf(((Ac43)ac43lst.get(ac43lst.size() - 1)).getAae003().longValue()), Long.valueOf(((Ac43)ac43lstzd.get(0)).getAae003().longValue()));
/* 168 */           qtzf4 = Long.valueOf((month1 - 1));
/*     */         } else {
/* 170 */           qtzf4 = Long.valueOf(0L);
/* 171 */           throw new AppException("璇ヤ汉鍛樿寰佸湴涓庤亴淇濈即璐硅褰曢噸鍙犳棤闇€鎶樼畻!");
/*     */         } 
/*     */       }
/*     */     }
/*     */     
/* 176 */     if (biaoji.equals("true")) {
/* 177 */       int i = 0; if (i < qtzf4.longValue()) {
/* 178 */         for (int j = 0; j < ac43lst.size(); j++) {
/*     */           
/* 180 */           if (j + 1 < ac43lst.size() && (
/* 181 */             (Ac43)ac43lst.get(j)).getAae003().intValue() != Long.valueOf(DateUtil.addMonths(((Ac43)ac43lst.get(j + 1)).getAae003().intValue(), 1)).longValue()) {
/* 182 */             int month = DateUtil.monthsBetween_L(Long.valueOf(((Ac43)ac43lst.get(j)).getAae003().longValue()), Long.valueOf(((Ac43)ac43lst.get(j + 1)).getAae003().longValue()));
/* 183 */             for (int h = 0; h < month - 1 && 
/* 184 */               l < qtzf4.longValue(); h++) {
/*     */ 
/*     */               
/* 187 */               if (Long.valueOf(DateUtil.addMonths(((Ac43)ac43lst.get(j)).getAae003().intValue(), -1 - h)).longValue() >= 200701L && Long.valueOf(DateUtil.addMonths(((Ac43)ac43lst.get(j)).getAae003().intValue(), -1 - h)).longValue() > aae030.longValue()) {
/*     */ 
/*     */                 
/* 190 */                 JBYearmonthDTO dto = new JBYearmonthDTO();
/*     */                 
/* 192 */                 if (Long.valueOf(DateUtil.addMonths(((Ac43)ac43lst.get(j)).getAae003().intValue(), -1 - h)).longValue() <= Long.valueOf(age).longValue()) {
/* 193 */                   dto.setyear(Long.valueOf(DateUtil.addMonths(((Ac43)ac43lst.get(j)).getAae003().intValue(), -1 - h)));
/* 194 */                   list.add(dto);
/* 195 */                   l++;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 202 */         if (l < qtzf4.longValue())
/*     */         {
/*     */ 
/*     */ 
/*     */           
/* 207 */           int ll = l;
/*     */           
/* 209 */           Long agenow = Long.valueOf(0L);
/* 210 */           if (Long.valueOf(age).longValue() <= syscal.getOpym().longValue()) {
/* 211 */             agenow = Long.valueOf(age);
/*     */           } else {
/* 213 */             agenow = syscal.getOpym();
/*     */           } 
/* 215 */           for (int jj = 0; jj < DateUtil.monthsBetween_L(agenow, ((Ac43)ac43lst.get(0)).getAae003()) - 1; jj++) {
/* 216 */             if (ll < qtzf4.longValue()) {
/* 217 */               JBYearmonthDTO dto = new JBYearmonthDTO();
/* 218 */               if (Long.valueOf(DateUtil.addMonths(((Ac43)ac43lst.get(0)).getAae003().intValue(), jj + 1)).longValue() >= 200701L) {
/*     */ 
/*     */                 
/* 221 */                 dto.setyear(Long.valueOf(DateUtil.addMonths(((Ac43)ac43lst.get(0)).getAae003().intValue(), jj + 1)));
/* 222 */                 list.add(dto);
/* 223 */                 ll++;
/*     */               } 
/*     */             } 
/* 226 */           }  for (int ii = 0; ii < qtzf4.longValue() - ll; ii++) {
/* 227 */             JBYearmonthDTO dto = new JBYearmonthDTO();
/* 228 */             if (Long.valueOf(DateUtil.addMonths(date_s, -ii - 1)).longValue() >= 200701L)
/*     */             {
/*     */               
/* 231 */               if (Long.valueOf(DateUtil.addMonths(date_s, -ii - 1)).longValue() <= ((Ac43)ac43lstzd.get(0)).getAae003().longValue()) {
/*     */                 break;
/*     */               }
/* 234 */               dto.setyear(Long.valueOf(DateUtil.addMonths(date_s, -ii - 1)));
/* 235 */               list.add(dto);
/* 236 */               l++;
/*     */             }
/*     */           
/*     */           }
/*     */         
/*     */         }
/*     */       
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 247 */       int i = 0; if (i < qtzf4.longValue())
/*     */       {
/* 249 */         if (l < qtzf4.longValue())
/*     */         {
/* 251 */           if (Long.valueOf(DateUtil.addMonths(date_s, -1)).intValue() >= 200701) {
/*     */ 
/*     */             
/* 254 */             int ll = l;
/*     */             
/* 256 */             for (int ii = 0; ii < qtzf4.longValue() - ll; ii++) {
/* 257 */               JBYearmonthDTO dto = new JBYearmonthDTO();
/* 258 */               dto.setyear(Long.valueOf(DateUtil.addMonths(date_s, -ii - 1)));
/* 259 */               list.add(dto);
/* 260 */               l++;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 273 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public PersonnelInsuranceDTO getAaz159ByAae140(Long aac001) throws AppException {
/* 278 */     HBSession session = HBUtil.getHBSession();
/* 279 */     PersonnelInsuranceDTO insuranceDTO = new PersonnelInsuranceDTO();
/* 280 */     Query query = session
/* 281 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 =:aae140 and a.aac008='4'");
/* 282 */     query.setLong("aac001", aac001.longValue());
/* 283 */     query.setString("aae140", "12");
/* 284 */     List<Ac02> list = query.list();
/* 285 */     if (list.size() <= 0) {
/* 286 */       throw new AppException("璇ヤ汉鍛樻病鏈夌粓姝? + 
/* 287 */           CodeManager.getValueByCode("AAE140", "12") + "闄╃!");
/*     */     }
/*     */     
/* 290 */     Ac02 ac02 = list.get(0);
/* 291 */     insuranceDTO.setAaz159(ac02.getAaz159());
/* 292 */     Query queryList = session
/* 293 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 ='17' and a.aac008='4'");
/* 294 */     queryList.setLong("aac001", aac001.longValue());
/* 295 */     List<Ac02> Ac02list = queryList.list();
/* 296 */     if (Ac02list.size() < 0) {
/* 297 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇? + 
/* 298 */           CodeManager.getValueByCode("AAE140", "17") + "闄╃!");
/*     */     }
/* 300 */     Ac02 ac = Ac02list.get(0);
/* 301 */     insuranceDTO.setAaz159s(ac.getAaz159());
/* 302 */     return insuranceDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String ArePaymentInformation(Long aac001) throws AppException {
/* 311 */     JBresidentsTurnEndowmentBS bs = new JBresidentsTurnEndowmentBS();
/* 312 */     return bs.ArePaymentInformation(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountDTO getReciAcc(String aae136) {
/* 321 */     return BankAccountPublic.getReciAcc(aae136);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbresidentsturnendowment\JBresidentsTurnEndowmentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
