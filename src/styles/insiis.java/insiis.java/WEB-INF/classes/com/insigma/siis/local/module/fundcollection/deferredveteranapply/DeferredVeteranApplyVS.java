/*     */ package WEB.com.insigma.siis.local.module.fundcollection.deferredveteranapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Aa51DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.module.fundcollection.deferredveteranapply.DeferredVeteranApplyForm;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ public class DeferredVeteranApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  70 */     List<KeyAndValueDTO<Long, String>> list = (new ArchivesPublicBS()).getPersonnelInsuranceCompany(aac001);
/*  71 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> getPersonnelInsuranceInfo(Long aac001, Long aaz001) throws AppException {
/*  82 */     List<Ac20DTO> list = getFillInsuranceInfo(aac001, aaz001, "1");
/*  83 */     if (list == null || list.isEmpty())
/*  84 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濅俊鎭?"); 
/*  85 */     return list;
/*     */   }
/*     */   
/*     */   public List<Ac20DTO> getFillInsuranceInfo(Long aac001, Long aaz001, String aac031) throws AppException {
/*  89 */     HBSession session = HBUtil.getHBSession();
/*  90 */     String sql = "Select a.Aaz159,Decode(b.aaz157,Null,0,b.aaz157) aaz157,a.aae140,Decode(b.ezd001,Null,decode(a.aae140,'10','00','20','20','21','20','00'),b.ezd001) ezd001, Decode(b.aic020,Null,0,b.aic020) aic020,a.aac001,Decode(b.aaz001,Null," + 
/*  91 */       aaz001 + ",b.aaz001) aaz001,Decode(b.aaz289,Null,0,b.aaz289) aaz289,Decode(b.aab033,Null,'',b.aab033) aab033 From ac02 a, " + 
/*  92 */       " (Select * From Ac20ac25 Where aac001 =" + aac001 + " And aaz001= " + aaz001 + " and aac031 ='1' ) b Where a.Aaz159 = b.Aaz159(+) And a.aac001 =" + aac001 + "  and a.aac008='1'" + 
/*  93 */       " order by a.aae140";
/*  94 */     CommonQueryBS query = new CommonQueryBS();
/*  95 */     query.setConnection(session.connection());
/*  96 */     query.setQuerySQL(sql);
/*  97 */     Vector<?> vector = query.query();
/*  98 */     Iterator<?> iterator = vector.iterator();
/*  99 */     List<Ac20DTO> list = null;
/* 100 */     if (iterator.hasNext()) {
/* 101 */       list = new ArrayList<Ac20DTO>();
/* 102 */       while (iterator.hasNext()) {
/* 103 */         Ac20DTO dto = new Ac20DTO();
/* 104 */         HashMap tmp = (HashMap)iterator.next();
/* 105 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 106 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 109 */     return list;
/*     */   }
/*     */   
/*     */   public String getPersondiscontinue(Long aac001) throws AppException {
/* 113 */     return (new DeferredContrApplyBS()).getPersondiscontinue(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab454(Long aaz001) throws AppException {
/* 123 */     return (new FillmedYearApplyBS()).getAab454(aaz001);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEab014(Long aaz001) throws AppException {
/* 128 */     return (new StaffFill()).getEab014(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 138 */   Boolean tt = Boolean.valueOf(false);
/*     */   
/* 140 */   Long eaz036_tt = null;
/* 141 */   Long eaz037_tt = null;
/*     */   public List<Ac45DTO> calculate(String grid, String aaa121, String aaa115, String eaa035, String eaz133) throws AppException {
/* 143 */     JSONArray jList = JSONArray.fromObject(grid);
/* 144 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 145 */     dto.setAaa115(aaa115);
/*     */ 
/*     */     
/* 148 */     dto.setEaz133(eaz133);
/* 149 */     for (int i = 0; i < jList.size(); i++) {
/* 150 */       JSONObject jObj = jList.getJSONObject(i);
/* 151 */       boolean checked = jObj.getBoolean("check");
/* 152 */       if (checked) {
/* 153 */         Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 154 */         Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 155 */         if (this.tt.booleanValue()) {
/* 156 */           eaz036 = this.eaz036_tt;
/* 157 */           eaz037 = this.eaz037_tt;
/* 158 */           this.tt = Boolean.valueOf(false);
/*     */         } 
/*     */         
/* 161 */         if (!eaz036.toString().substring(0, 4).equals(eaz037.toString().substring(0, 4))) {
/*     */           
/* 163 */           this.tt = Boolean.valueOf(true);
/* 164 */           int att = (Integer.parseInt(eaz036.toString().substring(0, 4)) + 1) * 100 + 1;
/* 165 */           this.eaz036_tt = new Long(att);
/* 166 */           this.eaz037_tt = eaz037;
/* 167 */           int btt = Integer.parseInt(eaz036.toString().substring(0, 4)) * 100 + 12;
/* 168 */           eaz037 = new Long(btt);
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 174 */         double aic020 = getAic020(eaz036, eaz037).doubleValue();
/*     */         
/* 176 */         dto.setAaa121(getAaa121(eaz036, eaz037));
/* 177 */         double eaa048 = jObj.getDouble("eaa048");
/* 178 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 179 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 180 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 181 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 182 */         String aac003 = jObj.getString("aac003");
/* 183 */         String aae140 = jObj.getString("aae140");
/* 184 */         String ezd001 = jObj.getString("ezd001");
/* 185 */         String aab033 = jObj.getString("aab033");
/* 186 */         dto.setParameters(aaz159, aaz157, aaz001, aac001, aac003, aae140, ezd001, aic020, eaa048, aab033, eaz036, eaz037);
/* 187 */         dto.setAic020(Double.valueOf(aic020));
/*     */       } 
/*     */     } 
/*     */     
/* 191 */     List<Ac45DTO> li = calculate1(dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
/* 192 */     if (this.tt.booleanValue()) {
/* 193 */       List<Ac45DTO> li0 = calculate(grid, aaa121, aaa115, eaa035, eaz133);
/*     */       
/* 195 */       li.addAll(li0);
/*     */     } 
/* 197 */     return li;
/*     */   }
/*     */   public Double getAic020(Long eaz036, Long eaz037) throws AppException {
/* 200 */     Double aic020 = Double.valueOf(0.0D);
/* 201 */     if (eaz036 != null && eaz037 != null) {
/* 202 */       String str = eaz036.toString().substring(0, 4);
/*     */       
/* 204 */       if (str.equals(eaz037.toString().substring(0, 4))) {
/* 205 */         if (Integer.parseInt(str) >= 2019) str = "2018"; 
/* 206 */         String eaa021 = String.valueOf(Integer.parseInt(str) + 1) + "01";
/*     */         
/* 208 */         String sql1 = "select eaa023 from AA02 t where eaa022='02' and eaa021=" + eaa021;
/* 209 */         HBSession session = HBUtil.getHBSession();
/* 210 */         SQLQuery sQLQuery = session.createSQLQuery(sql1.toString());
/* 211 */         ArrayList<?> list = (ArrayList)sQLQuery.list();
/* 212 */         if (list.isEmpty()) {
/* 213 */           throw new AppException("鑾峰彇淇℃伅澶辫触!");
/*     */         }
/* 215 */         Object obj = list.get(0);
/* 216 */         aic020 = Double.valueOf(Double.valueOf(obj.toString()).doubleValue() * 0.6D / 12.0D);
/*     */       }
/*     */       else {
/*     */         
/* 220 */         throw new AppException("璇锋寜鐓у勾浠?鍒嗗紑澶氭潯濉啓锛?);
/*     */       } 
/* 222 */     }  aic020 = Double.valueOf(Math.round(aic020.doubleValue() / 10.0D) * 10.0D);
/* 223 */     return aic020;
/*     */   }
/*     */   public String getAaa121(Long eaz036, Long eaz037) throws AppException {
/* 226 */     String aaa121 = "A21120";
/* 227 */     if (eaz036 != null && eaz037 != null) {
/* 228 */       String str = eaz036.toString().substring(0, 4);
/* 229 */       if (str.equals(eaz037.toString().substring(0, 4))) {
/* 230 */         int year0 = Integer.parseInt(str);
/* 231 */         if (year0 >= 2006) {
/* 232 */           aaa121 = "A21121";
/*     */         }
/*     */       } else {
/* 235 */         throw new AppException("璇锋寜鐓у勾浠藉垎寮€澶氭潯濉啓锛?2)");
/*     */       } 
/* 237 */     }  return aaa121;
/*     */   }
/*     */   
/*     */   public List<Ac45DTO> calculate1(SubsequentCollectionDTO dto, SubsequentCollectionCalculateIntFace ifs, boolean flag) throws AppException {
/* 241 */     if (dto.getList().size() < 1)
/* 242 */       return null; 
/* 243 */     HBSession session = HBUtil.getHBSession();
/* 244 */     for (int i = 0; i < dto.getList().size(); i++) {
/* 245 */       ((SubsequentCollectionDTO.Inner)dto.getList().get(i)).setAab033(dto.getAab033());
/* 246 */       if (ifs.getNoSubsequentCollectionInsurance().contains(((SubsequentCollectionDTO.Inner)dto.getList().get(i)).getAae140())) {
/* 247 */         throw new AppException(String.valueOf(CodeManager.getValueByCode("AAE140", ((SubsequentCollectionDTO.Inner)dto.getList().get(i)).getAae140())) + "涓嶈兘缂磋垂锛?);
/*     */       }
/*     */     } 
/* 250 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/* 251 */     DeferredParaBS bs = new DeferredParaBS();
/* 252 */     List<Aa51DTO> list_aa51 = new ArrayList<Aa51DTO>();
/* 253 */     Ac01 ac01 = null;
/* 254 */     Long aaa054 = new Long(0L);
/* 255 */     for (int j = 0; j < dto.getList().size(); j++) {
/* 256 */       isRepeatPayment(dto.getList().get(j));
/* 257 */       ifs.checkBegin(((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz036(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz037(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140());
/* 258 */       list_aa51.clear();
/* 259 */       Query query = session.createQuery("select a from Ac01 a,Ac02 b where a.aac001 = b.aac001 and b.aaz159=:aaz159");
/* 260 */       query.setLong("aaz159", ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159().longValue());
/* 261 */       if (((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140().startsWith("2")) {
/* 262 */         ac01 = query.list().get(0);
/* 263 */         aaa054 = Long.valueOf(String.valueOf((int)Arith.div(DateUtil.monthsBetween_D(DateUtil.sysDateToNum(), ac01.getAac006()), 12.0D)));
/*     */       } 
/*     */       
/* 266 */       list_aa51 = bs.get_DeferredPara(dto.getAaa121(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz036(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaz037(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAic020(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEaa048(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), aaa054, flag);
/* 267 */       if (flag) {
/*     */         
/* 269 */         list.addAll(calculate2(dto.getAic020().doubleValue(), dto.getAaa121(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAac001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAab033(), dto.getEaa035(), dto.getEaz133(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEac003(), dto.getAaa115(), list_aa51, ifs));
/*     */       } else {
/* 271 */         list.addAll(calculate3(dto.getAaa121(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz157(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAaz159(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAae140(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEzd001(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getAab033(), dto.getEaa035(), dto.getEaz133(), ((SubsequentCollectionDTO.Inner)dto.getList().get(j)).getEac003(), dto.getAaa115(), list_aa51, ifs));
/*     */       } 
/* 273 */     }  return list;
/*     */   }
/*     */   public void isRepeatPayment(SubsequentCollectionDTO.Inner inner) throws AppException {
/* 276 */     HBSession session = HBUtil.getHBSession();
/* 277 */     Query query = null;
/* 278 */     List<Ac43> list = null;
/* 279 */     if (inner.getAac003() == null || "".equals(inner.getAac003())) {
/* 280 */       query = session.createQuery("select a from Ac01 a,Ac02 b where a.aac001 = b.aac001 and b.aaz159=:aaz159");
/* 281 */       query.setLong("aaz159", inner.getAaz159().longValue());
/* 282 */       Ac01 ac01 = query.list().get(0);
/* 283 */       if (ac01 != null)
/* 284 */         inner.setAac003(ac01.getAac003()); 
/*     */     } 
/* 286 */     if (inner.getAae140().startsWith("2")) {
/* 287 */       Ac02 ac02 = (Ac02)session.load(Ac02.class, inner.getAaz159());
/* 288 */       query = session.createQuery("from Ac43 where  aac001=:aac001 and aae140=:aae140 and eac002 = '0' and aae017='0' and aaa115 not in ('009','039','029') and eac003>0 and aae003 between :eaz036 and :eaz037");
/*     */       
/* 290 */       query.setLong("aac001", ac02.getAac001().longValue());
/* 291 */       query.setString("aae140", ac02.getAae140());
/* 292 */       query.setLong("eaz036", inner.getEaz036().longValue());
/* 293 */       query.setLong("eaz037", inner.getEaz037().longValue());
/* 294 */       list = query.list();
/*     */     } else {
/* 296 */       query = session.createQuery("from Ac43 where aaz159=:aaz159  and eac002 = '0' and aae017='0' and aaa115 not in ('009','039','029')  and eac003>0 and aae003 between :eaz036 and :eaz037 and (aaa121<>'A20079' or aaa121 is null)");
/*     */       
/* 298 */       query.setLong("aaz159", inner.getAaz159().longValue());
/* 299 */       query.setLong("eaz036", inner.getEaz036().longValue());
/* 300 */       query.setLong("eaz037", inner.getEaz037().longValue());
/* 301 */       list = query.list();
/*     */     } 
/* 303 */     if (list == null || list.size() < 1)
/*     */       return; 
/* 305 */     StringBuffer buffer = new StringBuffer();
/* 306 */     buffer.append("濮撳悕锛? + inner.getAac003() + "    " + "闄╃锛? + CodeManager.getValueByCode("AAE140", inner.getAae140()));
/* 307 */     buffer.append("鍦?);
/* 308 */     for (int i = 0; i < list.size(); i++) {
/* 309 */       buffer.append(((Ac43)list.get(i)).getAae003());
/* 310 */       if (i != list.size() - 1)
/* 311 */         buffer.append(","); 
/*     */     } 
/* 313 */     buffer.append("   宸叉湁缂磋垂璁板綍锛屾棤闇€缂磋垂锛?);
/* 314 */     throw new AppException(buffer.toString());
/*     */   }
/*     */   public List<Ac45DTO> calculate2(double aic020, String aaa121, Long aaz157, Long aaz159, Long aaz001, Long aac001, String aae140, String ezd001, String aab033, String eaa035, String eaz133, Long eac003, String aaa115, List<Aa51DTO> lst, SubsequentCollectionCalculateIntFace ifs) throws AppException {
/* 317 */     if (lst == null || lst.size() < 1)
/* 318 */       return null; 
/* 319 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/* 320 */     for (int i = 0; i < lst.size(); i++) {
/* 321 */       Ac45DTO ac45 = new Ac45DTO();
/* 322 */       ac45.setAaa121(aaa121);
/* 323 */       ac45.setAaz157(aaz157);
/* 324 */       ac45.setAaz159(aaz159);
/* 325 */       ac45.setAaz001(aaz001);
/* 326 */       ac45.setAac001(aac001);
/* 327 */       ac45.setAae140(((Aa51DTO)lst.get(i)).getAae140());
/* 328 */       ac45.setAab033(aab033);
/*     */ 
/*     */ 
/*     */       
/* 332 */       ac45.setEac003(eac003);
/* 333 */       ac45.setAaa115(aaa115);
/*     */       
/* 335 */       ac45.setEaa035("2");
/* 336 */       ac45.setEaz133(eaz133);
/* 337 */       ac45.setEzd001(ezd001);
/* 338 */       ifs.calculate(ac45, lst.get(i), eac003);
/* 339 */       SimpleDateFormat sdf = new SimpleDateFormat("yyyy");
/* 340 */       int year1 = Integer.parseInt(sdf.format(new Date())) - 1;
/* 341 */       Long year0 = new Long(year1);
/* 342 */       ac45.setAae026(Double.valueOf(Math.round(73075.2D) * 0.01D));
/* 343 */       ac45.setAae023(Double.valueOf(Math.round(73075.2D) * 0.01D));
/* 344 */       ac45.setAae022(Double.valueOf(Math.round(26572.8D) * 0.01D));
/* 345 */       ac45.setAic020(Double.valueOf(aic020));
/* 346 */       list.add(ac45);
/*     */     } 
/*     */     
/* 349 */     return list;
/*     */   }
/*     */   public List<Ac45DTO> calculate3(String aaa121, Long aaz157, Long aaz159, String aae140, String ezd001, String aab033, String eaa035, String eaz133, Long eac003, String aaa115, List<Aa51DTO> lst, SubsequentCollectionCalculateIntFace ifs) throws AppException {
/* 352 */     HBSession session = HBUtil.getHBSession();
/* 353 */     Ac20ac25 ac20 = (Ac20ac25)session.get(Ac20ac25.class, aaz157);
/* 354 */     if (ac20 == null)
/* 355 */       throw new AppException("浜哄憳鏈弬淇濈即璐癸紝濮旀墭鍏崇郴ID锛? + aaz157); 
/* 356 */     if (lst == null || lst.size() < 1)
/* 357 */       return null; 
/* 358 */     List<Ac45DTO> list = new ArrayList<Ac45DTO>();
/* 359 */     for (int i = 0; i < lst.size(); i++) {
/* 360 */       Ac45DTO ac45 = new Ac45DTO();
/* 361 */       ac45.setAaa121(aaa121);
/* 362 */       ac45.setAaz157(aaz157);
/* 363 */       ac45.setAaz159(aaz159);
/* 364 */       ac45.setAaz001(ac20.getAaz001());
/* 365 */       ac45.setAac001(ac20.getAac001());
/* 366 */       ac45.setAae140(((Aa51DTO)lst.get(i)).getAae140());
/* 367 */       ac45.setAab033(aab033);
/* 368 */       ac45.setEac003(eac003);
/* 369 */       ac45.setAaa115(aaa115);
/*     */       
/* 371 */       ac45.setEaa035("2");
/* 372 */       ac45.setEaz133(eaz133);
/* 373 */       ac45.setEzd001(ezd001);
/* 374 */       ifs.calculate(ac45, lst.get(i), eac003);
/* 375 */       list.add(ac45);
/*     */     } 
/* 377 */     return list;
/*     */   }
/*     */   public List<Ac45DTO> calculate4(String grid) throws AppException {
/* 380 */     JSONArray jList = JSONArray.fromObject(grid);
/* 381 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 382 */     dto.setAaa115("8");
/* 383 */     dto.setEaz133("2");
/* 384 */     if (jList.size() < 1)
/* 385 */       return null; 
/* 386 */     for (int i = 0; i < jList.size(); i++) {
/* 387 */       JSONObject jObj = jList.getJSONObject(i);
/* 388 */       boolean checked = jObj.getBoolean("check");
/* 389 */       if (checked) {
/* 390 */         Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 391 */         Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 392 */         if (this.tt.booleanValue()) {
/* 393 */           eaz036 = this.eaz036_tt;
/* 394 */           eaz037 = this.eaz037_tt;
/* 395 */           this.tt = Boolean.valueOf(false);
/*     */         } 
/*     */         
/* 398 */         if (!eaz036.toString().substring(0, 4).equals(eaz037.toString().substring(0, 4))) {
/*     */           
/* 400 */           this.tt = Boolean.valueOf(true);
/* 401 */           int att = (Integer.parseInt(eaz036.toString().substring(0, 4)) + 1) * 100 + 1;
/* 402 */           this.eaz036_tt = new Long(att);
/* 403 */           this.eaz037_tt = eaz037;
/* 404 */           int btt = Integer.parseInt(eaz036.toString().substring(0, 4)) * 100 + 12;
/* 405 */           eaz037 = new Long(btt);
/*     */         } 
/* 407 */         double aic020 = getAic020(eaz036, eaz037).doubleValue();
/* 408 */         dto.setAaa121(getAaa121(eaz036, eaz037));
/* 409 */         double eaa048 = jObj.getDouble("eaa048");
/* 410 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 411 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 412 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 413 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 414 */         String aac003 = jObj.getString("aac003");
/* 415 */         String aae140 = jObj.getString("aae140");
/* 416 */         String ezd001 = jObj.getString("ezd001");
/* 417 */         String aab033 = jObj.getString("aab033");
/* 418 */         dto.setParameters(aaz159, aaz157, aaz001, aac001, aac003, aae140, ezd001, aic020, eaa048, aab033, eaz036, eaz037);
/* 419 */         dto.setAic020(Double.valueOf(aic020));
/*     */       } 
/*     */     } 
/* 422 */     List<Ac45DTO> li = calculate1(dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
/* 423 */     if (this.tt.booleanValue()) {
/* 424 */       List<Ac45DTO> li0 = calculate4(grid);
/* 425 */       li.addAll(li0);
/*     */     } 
/* 427 */     return li;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(DeferredVeteranApplyForm dto) throws Exception {
/* 436 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 437 */     logDto.setAaa121(dto.getAaa121());
/* 438 */     List<Ac45DTO> list = calculate4(dto.getGrid1Data());
/* 439 */     if (list == null || list.size() < 1) {
/* 440 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?);
/*     */     }
/*     */     try {
/* 443 */       this.sno = BusinessLogBS.initializeBusLog(((Ac45DTO)list.get(0)).getAaa121(), "1");
/* 444 */       for (int i = 1; i < list.size(); i++) {
/* 445 */         ((Ac45DTO)list.get(i)).setSno(this.sno);
/*     */       }
/* 447 */     } catch (Exception e) {
/* 448 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 450 */     save1(list);
/*     */     
/* 452 */     ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 453 */     sxbs.alertEac151(((Ac45DTO)list.get(0)).getAac001(), "EAC309", "1");
/* 454 */     if (dto.getEab009() != null || dto.getEab009() != "") {
/* 455 */       DeferredContrApplyBS bs = new DeferredContrApplyBS();
/* 456 */       bs.updateEab009(this.sno, dto.getEab009());
/*     */     } 
/* 458 */     AuditManager.addAudit(this.sno);
/* 459 */     PrintManager.addBillPrint("JX11072211", "", "sno " + this.sno, true, 1);
/* 460 */     return this.sno;
/*     */   }
/*     */   public void save1(List<Ac45DTO> list) throws AppException {
/* 463 */     HBSession session = HBUtil.getHBSession();
/* 464 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 465 */     Long aaz308 = null;
/*     */     
/* 467 */     double number1 = 0.0D;
/* 468 */     int number2 = 0;
/* 469 */     if (list == null || list.isEmpty())
/*     */       return; 
/* 471 */     for (int i = 0; i < list.size(); i++) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 478 */       eventDto.setAaz002(this.sno);
/* 479 */       eventDto.setAaz309("AC45");
/* 480 */       Ac45 ac45 = new Ac45();
/*     */       try {
/* 482 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 483 */       } catch (Exception e) {
/* 484 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */       } 
/* 486 */       ((Ac45DTO)list.get(i)).setAaz308(aaz308);
/* 487 */       CopyEventBeanExtends.copy(list.get(i), ac45);
/* 488 */       double aae026_n = ac45.getAae022().doubleValue() * Integer.parseInt(ac45.getEac003().toString());
/* 489 */       double aae022_n = ac45.getAae026().doubleValue() * Integer.parseInt(ac45.getEac003().toString());
/*     */ 
/*     */       
/* 492 */       int year = Integer.parseInt(ac45.getEaz036().toString().substring(0, 4));
/* 493 */       if (year >= 1998 && year <= 2005) {
/* 494 */         ac45.setAae020(Double.valueOf(aae022_n - aae026_n));
/* 495 */         ac45.setAae022(Double.valueOf(aae026_n));
/* 496 */       } else if (year >= 2006 && year <= 2019) {
/* 497 */         ac45.setAae020(Double.valueOf(aae022_n - aae026_n));
/* 498 */         ac45.setAae022(Double.valueOf(aae026_n));
/*     */       } else {
/* 500 */         ac45.setAae020(Double.valueOf(aae022_n - aae026_n));
/* 501 */         ac45.setAae022(Double.valueOf(aae026_n));
/*     */       } 
/* 503 */       ac45.setAic020(Double.valueOf(ac45.getAic020().doubleValue() * Integer.parseInt(ac45.getEac003().toString())));
/* 504 */       ac45.setAae023(Double.valueOf(0.0D));
/*     */       
/* 506 */       ac45.setAae026(Double.valueOf(0.0D));
/* 507 */       number1 += aae026_n;
/* 508 */       number2 += Integer.parseInt(ac45.getEac003().toString());
/* 509 */       ac45.setEaa035("2");
/* 510 */       ac45.setAab033("3");
/* 511 */       session.save(ac45);
/*     */     } 
/* 513 */     if (list != null && !list.isEmpty()) {
/* 514 */       Ac45 ac45 = new Ac45();
/* 515 */       CopyEventBeanExtends.copy(list.get(0), ac45);
/*     */ 
/*     */       
/* 518 */       Long date0 = Long.valueOf(Long.parseLong("2020"));
/* 519 */       double number0 = getAic020(date0, date0).doubleValue() * number2 * 0.08D;
/*     */       try {
/* 521 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 522 */       } catch (Exception e) {
/* 523 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */       } 
/* 525 */       ac45.setAaz308(aaz308);
/* 526 */       ac45.setAic020(Double.valueOf(getAic020(date0, date0).doubleValue() * number2));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 531 */       ac45.setAae022(Double.valueOf(0.0D));
/*     */       
/* 533 */       ac45.setAae023(Double.valueOf(number0));
/* 534 */       ac45.setAae026(Double.valueOf(0.0D));
/* 535 */       ac45.setEaz036(Long.valueOf("202005"));
/* 536 */       ac45.setEaz037(Long.valueOf("202005"));
/* 537 */       ac45.setEac003(Long.valueOf(1L));
/* 538 */       ac45.setEaa035("2");
/* 539 */       ac45.setAab033("3");
/* 540 */       session.save(ac45);
/*     */     } 
/* 542 */     session.flush();
/*     */   }
/*     */   public Object save2(SubsequentCollectionDTO dto) throws Exception {
/* 545 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 546 */     logDto.setAaa121(dto.getAaa121());
/* 547 */     List<Ac45DTO> list = calculate1(dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
/* 548 */     if (list == null || list.size() < 1) {
/* 549 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?);
/*     */     }
/*     */     try {
/* 552 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 553 */       dto.setSno(this.sno);
/* 554 */     } catch (Exception e) {
/* 555 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*     */     
/* 558 */     save1(list);
/* 559 */     if (dto.getAaa121().equalsIgnoreCase("A21094") || dto.getAaa121().equalsIgnoreCase("A21095") || dto.getAaa121().equalsIgnoreCase("A21096") || dto.getAaa121().equalsIgnoreCase("A21097")) {
/* 560 */       ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 561 */       sxbs.alertEac151(((SubsequentCollectionDTO.Inner)dto.getList().get(0)).getAac001(), "EAC309", "1");
/*     */     } 
/* 563 */     if (dto.getEab009() != null || dto.getEab009() != "") {
/* 564 */       DeferredContrApplyBS bs = new DeferredContrApplyBS();
/* 565 */       bs.updateEab009(this.sno, dto.getEab009());
/*     */     } 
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
/* 599 */     AuditManager.addAudit(this.sno);
/*     */     
/* 601 */     String aae140_m = null;
/* 602 */     String aae140_o = null;
/* 603 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 605 */       Ac45 ac45 = (Ac45)list.get(i);
/* 606 */       if ("20".equalsIgnoreCase(ac45.getAae140()))
/* 607 */         aae140_m = ac45.getAae140(); 
/* 608 */       if (Integer.valueOf(ac45.getAae140()).intValue() < 20)
/* 609 */         aae140_o = ac45.getAae140(); 
/*     */     } 
/* 611 */     if (aae140_o != null) {
/* 612 */       PrintManager.addBillPrint("JX01010063", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/* 613 */       PrintManager.addBillPrint("JX01010069", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/* 614 */       PrintManager.addBillPrint("JX01019025", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/*     */     } 
/* 616 */     if (aae140_m != null) {
/* 617 */       PrintManager.addBillPrint("JX01010062", "", "sno " + this.sno + " aae140 " + aae140_m, true, 1);
/*     */     }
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
/* 646 */     return this.sno;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 651 */     System.out.println("aaa:" + businessID);
/* 652 */     (new DeferredContrApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/* 653 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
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
/*     */   public boolean isTreatment(Long aac001, Long eaz036, Long eaz037) throws AppException {
/* 755 */     StaffFill fill = new StaffFill();
/* 756 */     return fill.isTreatment(aac001, eaz036, eaz037);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\deferredveteranapply\DeferredVeteranApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
