/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.AlertRetireEbentBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterpriseRegDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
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
/*     */ public class EnterpriseRegBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private AcceptConfirmDTO ic09DTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   RelationDTO relationDTO;
/*     */   
/*     */   public void checkTreat(Long aac001) throws AppException {
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*  68 */     Query query = sess.createQuery("from Ac01 where aac001=:aac001");
/*  69 */     query.setLong("aac001", aac001.longValue());
/*  70 */     List<Ac01> li_ac01 = query.list();
/*  71 */     String tip = "";
/*  72 */     if (li_ac01.size() > 0) {
/*  73 */       QmcbService qs = new QmcbService();
/*  74 */       int errcode = qs.qmcb_6331_code(null, null, null, ((Ac01)li_ac01.get(0)).getAae135());
/*  75 */       if (errcode != 1) {
/*  76 */         List<Object> ob1 = sess.createSQLQuery("select aac002 from QMCB_CX_BC22 where aac002= '" + ((Ac01)li_ac01.get(0)).getAae135() + 
/*  77 */             "' and aae116='1' and aab301 not in('330499','330400') and aae140 in" + 
/*  78 */             "('110','120','210','410','510','310','320','150','160','170')").list();
/*     */ 
/*     */ 
/*     */         
/*  82 */         if (ob1.size() > 0) {
/*  83 */           SQLQuery sQLQuery = sess.createSQLQuery("select distinct  (select aaa103 from aa10 where aaa100='AAA027' and aaa102=t.aab301)aab301,to_char(wm_concat(decode(t.aae140, '110', '浼佷笟鍏昏€?, '120', '鏈哄叧鍏昏€?, '150','鍩庝埂灞呬繚','160','鍩庝埂灞呬繚','170','鍩庝埂灞呬繚','210', '澶变笟淇濋櫓','310', '鍩烘湰鍖荤枟', '320', '鍏姟鍛樿ˉ鍔?,'410', '宸ヤ激淇濋櫓', '510', '鐢熻偛淇濋櫓',''))) aae140 from QMCB_CX_BC22 t where t.aac002= '" + ((Ac01)li_ac01.get(0)).getAae135() + "' and t.aae116='1'  and t.aab301 not in('330499','330400') and t.aae140 in ('100','110','120','150','160''170','310','320','410','510') group by t.aab301");
/*  84 */           List<Object[]> li_ob = sQLQuery.list();
/*  85 */           String[] str = { "姝や汉宸插湪", "浜彈" };
/*  86 */           for (int i = 0; i < li_ob.size(); i++) {
/*  87 */             if (i == li_ob.size() - 1)
/*  88 */             { tip = String.valueOf(tip) + str[0] + ((Object[])li_ob.get(0))[0] + str[1] + ((Object[])li_ob.get(0))[1]; }
/*  89 */             else { tip = String.valueOf(tip) + str[0] + ((Object[])li_ob.get(0))[0] + str[1] + ((Object[])li_ob.get(0))[1] + ","; }
/*     */           
/*     */           } 
/*  92 */         }  if (!tip.equals("")) {
/*  93 */           throw new AppException(tip);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkSame(Long aac001) throws AppException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     List<Ic09> li_ic09 = sess.createQuery("from Ic09 where aae140='11' and aac001=" + aac001).list();
/* 107 */     if (li_ic09.size() > 0) throw new AppException("璇ヤ汉鍛樺凡鍋氳繃閫€浼戝緟閬囨牳瀹?); 
/* 108 */     return null;
/*     */   }
/*     */   public AcceptConfirmDTO getIc09DTO() {
/* 111 */     return this.ic09DTO;
/*     */   }
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/* 114 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/* 117 */     return this.ac73ItemLst;
/*     */   }
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/* 120 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */   public RelationDTO getRelationDTO() {
/* 123 */     return this.relationDTO;
/*     */   }
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/* 126 */     this.relationDTO = relationDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OnceBenefitItemDTO> checkPersonInfo(String eac152) throws AppException {
/* 137 */     HBSession sess = HBUtil.getHBSession();
/* 138 */     CommonQueryBS query = new CommonQueryBS();
/* 139 */     query.setConnection(sess.connection());
/* 140 */     List<OnceBenefitItemDTO> list = new ArrayList<OnceBenefitItemDTO>();
/* 141 */     if (eac152.equals("0")) {
/* 142 */       query.setQuerySQL("select  t.AAA037,t.AAA036  from aa17 t where t.aaa036  in (111105,111115,111116,111118,111216)");
/* 143 */       Vector<?> vector = query.query();
/* 144 */       Iterator<?> iterator = vector.iterator();
/* 145 */       while (iterator.hasNext()) {
/* 146 */         HashMap tmp = (HashMap)iterator.next();
/* 147 */         OnceBenefitItemDTO dto = new OnceBenefitItemDTO();
/* 148 */         if (tmp.containsKey("aaa037"))
/* 149 */           dto.setAaa037(String.valueOf(tmp.get("aaa037"))); 
/* 150 */         if (tmp.containsKey("aaa036"))
/* 151 */           dto.setAaa036(String.valueOf(tmp.get("aaa036"))); 
/* 152 */         dto.setAae019(new Double(0.0D));
/* 153 */         list.add(dto);
/*     */       } 
/* 155 */     } else if (eac152.equals("1")) {
/* 156 */       query.setQuerySQL("select  t.AAA037,t.AAA036  from aa17 t where t.aaa036  in (111014,111402,111012)");
/* 157 */       Vector<?> vector = query.query();
/* 158 */       Iterator<?> iterator = vector.iterator();
/* 159 */       while (iterator.hasNext()) {
/* 160 */         HashMap tmp = (HashMap)iterator.next();
/* 161 */         OnceBenefitItemDTO dto = new OnceBenefitItemDTO();
/* 162 */         if (tmp.containsKey("aaa037"))
/* 163 */           dto.setAaa037(String.valueOf(tmp.get("aaa037"))); 
/* 164 */         if (tmp.containsKey("aaa036"))
/* 165 */           dto.setAaa036(String.valueOf(tmp.get("aaa036"))); 
/* 166 */         dto.setAae019(new Double(0.0D));
/* 167 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 170 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EnterpriseRegDTO checkOld(Long aac001) throws AppException {
/* 180 */     EnterpriseRegDTO dto = new EnterpriseRegDTO();
/* 181 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 184 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 185 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, "11");
/* 186 */     if (!personelDto.getEac070().equals("1") && !personelDto.getEac070().equals("2")) {
/* 187 */       throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗭紙鍦ㄨ亴杞€€浼戯級涓氬姟锛?);
/*     */     }
/* 189 */     dto.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/* 190 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 191 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(dto.getAaz001());
/* 192 */     dto.setAab001(orgInfoPublicDTO.getAab001());
/* 193 */     dto.setAab004(orgInfoPublicDTO.getAab004());
/*     */     
/* 195 */     List<Ic09> ic09List = sess.createQuery("from Ic09 a where a.aac001=:aac001 order by a.aaz308 desc").setLong("aac001", aac001.longValue()).list();
/* 196 */     if (ic09List.size() > 0) {
/* 197 */       Long aaz002 = ((Ic09)ic09List.get(0)).getAaz002();
/* 198 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/* 199 */       if (ae02.getAae016().equals("0")) {
/* 200 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔牳瀹氾紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 209 */     if (!BenefitPublicBS.isUserAreaSYYL(dto.getAaz001())) {
/* 210 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/* 212 */     Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/*     */ 
/*     */     
/* 215 */     SQLQuery sqlquery = sess.createSQLQuery("select * from ab03 where aaz312='EIC037' and aaz313='1' and aaz001 =(select  aaz001 from ac20 where aae140='11' and aac001 =" + 
/* 216 */         aac001 + ") ");
/* 217 */     Iterator ite = sqlquery.list().iterator();
/* 218 */     if (ite.hasNext()) {
/*     */       
/* 220 */       dto.setEic037("1");
/*     */     }
/*     */     else {
/*     */       
/* 224 */       dto.setEic037("0");
/*     */     } 
/* 226 */     if (aic162 == null) {
/* 227 */       dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */     } else {
/* 229 */       dto.setAic162(DateUtil.compactStringToDate(aic162 + "01"));
/*     */     } 
/* 231 */     dto.setAaz159(personelDto.getAaz159());
/* 232 */     return dto;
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
/*     */   public EnterpriseRegDTO checkMonth(Long aac001, Long aaz159) throws AppException {
/* 244 */     EnterpriseRegDTO dto = new EnterpriseRegDTO();
/*     */     try {
/* 246 */       HBSession sess = HBUtil.getHBSession();
/* 247 */       sess.flush();
/* 248 */       CallableStatement proc = sess.connection().prepareCall("{ ? = call sbp_benefitpay.F_CalcRealMonthsFromDetail(?,?) }");
/* 249 */       proc.registerOutParameter(1, 4);
/* 250 */       proc.setLong(2, aac001.longValue());
/* 251 */       proc.setLong(3, aaz159.longValue());
/* 252 */       proc.execute();
/*     */       
/* 254 */       if (proc.getInt(1) < 0) {
/* 255 */         throw new AppException("鑾峰彇瀹為檯缂磋垂鏈堟暟澶辫触");
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 260 */       dto.setAae201(Long.valueOf(proc.getInt(1)));
/*     */ 
/*     */       
/* 263 */       String hql = "from Ac02 a where a.aaz159=:aaz159";
/* 264 */       Query query = sess.createQuery(hql);
/* 265 */       query.setLong("aaz159", aaz159.longValue());
/* 266 */       Ac02 ac02 = (Ac02)query.uniqueResult();
/*     */       
/* 268 */       if (ac02.getAic001() == null) {
/* 269 */         ac02.setAic001(new Long(0L));
/*     */       }
/* 271 */       dto.setAic001(ac02.getAic001());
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
/* 295 */       CommonQueryBS query2 = new CommonQueryBS();
/* 296 */       query2.setConnection(sess.connection());
/*     */       
/* 298 */       query2.setQuerySQL("select * from ic02 where aac001=" + aac001 + " and aaz159=" + aaz159 + "and  eac040='4'  and aaa119='11'  ");
/*     */ 
/*     */       
/* 301 */       Vector<?> vector = query2.query();
/* 302 */       Iterator<?> iterator = vector.iterator();
/* 303 */       Ic02 ic02 = new Ic02();
/* 304 */       while (iterator.hasNext()) {
/* 305 */         HashMap tmp = (HashMap)iterator.next();
/* 306 */         CopyIgnoreProperty.copyHashMap(tmp, ic02);
/*     */       } 
/* 308 */       dto.setAic165(Double.valueOf(Arith.add(Arith.add(ic02.getEac027().doubleValue(), ic02.getEac029().doubleValue()), Arith.add(ic02.getEac030().doubleValue(), ic02.getEac028().doubleValue()))));
/*     */ 
/*     */       
/* 311 */       List<Ic03> ic03List = sess.createQuery("from Ic03 a where a.aac001=:aac001 ").setLong("aac001", aac001.longValue()).list();
/* 312 */       if (!ic03List.isEmpty()) {
/* 313 */         dto.setAae254(((Ic03)ic03List.get(0)).getAae254());
/*     */       }
/*     */       
/* 316 */       return dto;
/* 317 */     } catch (Exception e) {
/* 318 */       if (e instanceof AppException) {
/* 319 */         throw (AppException)e;
/*     */       }
/* 321 */       throw new AppException("鑾峰彇瀹為檯缂磋垂鏈堟暟澶辫触!", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OnceBenefitItemDTO> cal(Long aac001, Long eae007, String Json) throws AppException {
/* 333 */     JSONArray jSONArray = JSONArray.fromObject(Json);
/*     */ 
/*     */     
/* 336 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 338 */     for (int i = 0; i < jSONArray.size(); i++) {
/* 339 */       JSONObject jObj = jSONArray.getJSONObject(i);
/* 340 */       OnceBenefitItemDTO regdto = new OnceBenefitItemDTO();
/* 341 */       regdto.setAaa036(jObj.getString("aaa036"));
/* 342 */       regdto.setAaa037(jObj.getString("aaa037"));
/* 343 */       regdto.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 344 */       BenefitItemDTO benfitdto = BenefitPayBS.getFixBenefitItem(jObj.getString("aaa036"));
/* 345 */       if (benfitdto.getEae004().equals("0")) {
/* 346 */         regdto.setAae041(eae007);
/* 347 */         regdto.setAae042(null);
/* 348 */       } else if (benfitdto.getEae004().equals("1")) {
/* 349 */         SysCal syscal = new SysCal();
/* 350 */         regdto.setAae041(syscal.getPjym());
/* 351 */         regdto.setAae042(syscal.getPjym());
/*     */       } 
/* 353 */       items.add(regdto);
/*     */     } 
/*     */     
/* 356 */     BenefitPayBS.calcOnceBenefit(aac001, items);
/*     */ 
/*     */     
/* 359 */     return items;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 363 */     HBSession sess = HBUtil.getHBSession();
/* 364 */     Long aac001 = this.ic09DTO.getAac001();
/*     */     
/* 366 */     Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('11')");
/* 367 */     ic10Query.setLong("aac001", aac001.longValue());
/* 368 */     List<Ic10> ic10Lst = ic10Query.list();
/* 369 */     if (ic10Lst.isEmpty()) {
/* 370 */       Ic10 ic10 = new Ic10();
/* 371 */       Ic10Id ic10Id = new Ic10Id();
/* 372 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 373 */       ic10Id.setAac001(this.ic09DTO.getAac001());
/* 374 */       ic10Id.setAae140("11");
/* 375 */       ic10.setId(ic10Id);
/* 376 */       ic10.setEkc008(Double.valueOf(0.0D));
/* 377 */       sess.save(ic10);
/*     */     } else {
/* 379 */       Ic10 ic10 = ic10Lst.get(0);
/* 380 */       Long ekc002 = ic10.getEkc002();
/* 381 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 382 */       ic10.setEkc002(ekc002);
/* 383 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 387 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('11')");
/* 388 */     ac60Query.setLong("aac001", aac001.longValue());
/* 389 */     List<Ac60> ac60Lst = ac60Query.list();
/* 390 */     if (ac60Lst.isEmpty()) {
/* 391 */       Ac60 ac60 = new Ac60();
/* 392 */       Ac60Id ac60Id = new Ac60Id();
/* 393 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 394 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 395 */       ac60Id.setEae003("11");
/* 396 */       ac60.setId(ac60Id);
/* 397 */       ac60.setAaz001(this.ic09DTO.getAae199());
/* 398 */       ac60.setAae116("0");
/* 399 */       sess.save(ac60);
/*     */     } else {
/* 401 */       Ac60 ac60 = ac60Lst.get(0);
/* 402 */       Ac60Id ac60Id = new Ac60Id();
/* 403 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 404 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 405 */       ac60Id.setEae003("11");
/* 406 */       ac60.setId(ac60Id);
/* 407 */       ac60.setAaz001(this.ic09DTO.getAae199());
/* 408 */       ac60.setAae116("0");
/* 409 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 414 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('11'))")
/* 415 */       .setLong("aac001", aac001.longValue()).list(); int i;
/* 416 */     for (i = 0; i < ac61List.size(); i++) {
/* 417 */       sess.delete(ac61List.get(i));
/*     */     }
/* 419 */     sess.flush();
/* 420 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 421 */       BenefitConfirmItemDTO benefitConfirmItemDTO = this.ac73ItemLst.get(i);
/* 422 */       Ac61 ac61 = new Ac61();
/* 423 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 424 */       ac61.setAaz179(aaz179);
/* 425 */       ac61.setAac001(this.ic09DTO.getAac001());
/* 426 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 427 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 428 */       ac61.setAae041(this.ic09DTO.getEae007());
/* 429 */       sess.save(ac61);
/*     */     } 
/*     */     
/* 432 */     BankAccountInfoBS.setTreatmentIsRetire(this.ic09DTO.getAaz159(), this.ic09DTO.getAaz308());
/*     */     
/* 434 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 438 */     HBSession sess = HBUtil.getHBSession();
/* 439 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 440 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 441 */     this.ic09DTO = new AcceptConfirmDTO();
/* 442 */     BeanUtil.propertyCopy(ic09, this.ic09DTO);
/* 443 */     BeanUtil.propertyCopy(ac72, this.ic09DTO);
/* 444 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 445 */     query.setLong("aaz308", aaz308.longValue());
/* 446 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 447 */     this.ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 448 */     while (ac73Lst.hasNext()) {
/* 449 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 450 */       Ac73 ac73 = ac73Lst.next();
/* 451 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 452 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 453 */       benefitConfirmItemDTO.setAaa036(ac73.getId().getAaa036());
/* 454 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, benefitConfirmItemDTO.getAaa036());
/* 455 */       if (aa17.getEae004().equals("0")) {
/* 456 */         this.ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 462 */     Ic09 ic09 = new Ic09();
/* 463 */     BeanUtil.propertyCopy(this.ic09DTO, ic09);
/* 464 */     HBSession sess = HBUtil.getHBSession();
/* 465 */     ic09.setAkc021("1");
/*     */ 
/*     */     
/* 468 */     sess.save(ic09);
/* 469 */     Ac72 ac72 = new Ac72();
/* 470 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 471 */     sess.save(ac72);
/* 472 */     Long aaz308 = this.ic09DTO.getAaz308();
/* 473 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/* 474 */       Ac73 ac73 = new Ac73();
/* 475 */       Ac73Id ac73Id = new Ac73Id();
/* 476 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 477 */       ac73Id.setAaz308(aaz308);
/* 478 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 479 */       ac73.setId(ac73Id);
/* 480 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 483 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterpriseRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
