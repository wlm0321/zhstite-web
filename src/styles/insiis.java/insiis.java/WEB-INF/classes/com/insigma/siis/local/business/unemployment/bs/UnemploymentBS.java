/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac62;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PayFeeRecordInfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitPauseEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc20;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.io.Serializable;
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
/*     */ public class UnemploymentBS
/*     */ {
/*     */   public void terminate(Long aaz308, Long aac001) throws AppException {
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  39 */     List<Ae02> ae02List = sess.createQuery("from Ae02 a where a.aae016='0' and a.aaz002 in (select b.aaz002 from Jc22 b where b.aac001=:aac001)")
/*  40 */       .setLong("aac001", aac001.longValue()).list();
/*  41 */     if (ae02List.size() > 0) {
/*  42 */       throw new AppException("璇ヨ亴宸ワ紙" + aac001 + "锛夈€愬け涓氬緟閬囨牳瀹氥€戜笟鍔″皻鏈鏍革紒");
/*     */     }
/*     */     
/*  45 */     String optype = "T";
/*     */     
/*  47 */     Jc10 jc10 = (Jc10)sess.get(Jc10.class, aac001);
/*  48 */     if (jc10 != null) {
/*  49 */       SysCal syscal = new SysCal();
/*  50 */       Ac60Id id = new Ac60Id();
/*  51 */       id.setAac001(aac001);
/*  52 */       id.setEae003("50");
/*  53 */       Ac60 ac60 = (Ac60)sess.get(Ac60.class, (Serializable)id);
/*  54 */       if (ac60 != null && ac60.getAae116().equals("0")) {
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
/*  66 */         BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  67 */         benefitChangeDTO.setAaz002(new Long(0L));
/*  68 */         benefitChangeDTO.setAaz308(aaz308);
/*  69 */         benefitChangeDTO.setAae002(syscal.getOpym());
/*  70 */         benefitChangeDTO.setAac001(aac001);
/*  71 */         benefitChangeDTO.setAaz159(ac60.getAaz159());
/*  72 */         benefitChangeDTO.setAaz001(ac60.getAaz001());
/*  73 */         benefitChangeDTO.setEae003("50");
/*  74 */         benefitChangeDTO.setEac061(new Long(DateUtil.addMonths(syscal.getOpym().intValue(), 1)));
/*  75 */         if (optype.equals("P")) {
/*  76 */           benefitChangeDTO.setEac059("4001");
/*  77 */           benefitChangeDTO.setEac060("400190");
/*  78 */           benefitChangeDTO.setAae013("缁繚鏆傚仠");
/*  79 */           BenefitPauseEventBS benefitPauseEventBS = new BenefitPauseEventBS();
/*  80 */           benefitPauseEventBS.setBenefitChangeDTO(benefitChangeDTO);
/*  81 */           benefitPauseEventBS.save();
/*  82 */           benefitPauseEventBS.audit();
/*     */         } else {
/*  84 */           benefitChangeDTO.setEac059("4003");
/*  85 */           benefitChangeDTO.setEac060("400301");
/*  86 */           benefitChangeDTO.setAae013("缁繚缁堟");
/*  87 */           BenefitChangeEventBS benefitTerminateEventBS = new BenefitChangeEventBS();
/*     */           
/*  89 */           benefitTerminateEventBS.setBenefitChangeDTO(benefitChangeDTO);
/*  90 */           benefitTerminateEventBS.save();
/*  91 */           benefitTerminateEventBS.audit();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 101 */     if (optype.equals("T")) {
/* 102 */       regTerminate(aac001);
/*     */     }
/*     */     
/* 105 */     Ac62 ac62 = (Ac62)sess.get(Ac62.class, aac001);
/* 106 */     if (ac62 != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 112 */       List<Ac60> ac60List = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('90','91','92','93')")
/* 113 */         .setLong("aac001", aac001.longValue()).list();
/*     */       
/* 115 */       if (!ac60List.isEmpty()) {
/* 116 */         Ac60 ac60 = ac60List.get(0);
/* 117 */         if (ac60.getAae116().equals("0")) {
/* 118 */           SysCal syscal = new SysCal();
/* 119 */           BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 120 */           benefitChangeDTO.setAaz002(new Long(0L));
/* 121 */           benefitChangeDTO.setAaz308(aaz308);
/* 122 */           benefitChangeDTO.setAae002(syscal.getPyym());
/* 123 */           benefitChangeDTO.setAac001(aac001);
/* 124 */           benefitChangeDTO.setAaz159(ac60.getAaz159());
/* 125 */           benefitChangeDTO.setAaz001(ac60.getAaz001());
/* 126 */           benefitChangeDTO.setEae003(ac60.getId().getEae003());
/* 127 */           benefitChangeDTO.setEac061(new Long(DateUtil.addMonths(syscal.getOpym().intValue(), 1)));
/* 128 */           benefitChangeDTO.setEac059("2003");
/* 129 */           benefitChangeDTO.setEac060("200301");
/* 130 */           benefitChangeDTO.setAae013("鍙備繚缁堟");
/* 131 */           BenefitPauseEventBS benefitPauseEventBS = new BenefitPauseEventBS();
/* 132 */           benefitPauseEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 133 */           benefitPauseEventBS.save();
/* 134 */           benefitPauseEventBS.audit();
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
/*     */ 
/*     */   
/*     */   public static void regTerminate(Long aac001) throws AppException {
/* 148 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 150 */     List<Jc20> jc20List = sess.createQuery("from Jc20 a where a.aaz308=(select max(b.aaz308) from Jc20 b where b.aac001=:aac001)")
/* 151 */       .setLong("aac001", aac001.longValue()).list();
/* 152 */     if (jc20List.size() > 0) {
/* 153 */       Jc20 jc20 = jc20List.get(0);
/* 154 */       jc20.setEjc005("1");
/* 155 */       if (jc20.getEjc009() == null) {
/* 156 */         jc20.setEjc009(HBUtil.getSysdate());
/*     */       }
/* 158 */       sess.update(jc20);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Long, Long> unemploymentSumContributionMonth(Long aac001, Long begin_time, Long end_time) throws AppException {
/* 174 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 175 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(aac001, "50");
/*     */     
/* 177 */     HBSession session = HBUtil.getHBSession();
/* 178 */     CommonQueryBS query = new CommonQueryBS();
/* 179 */     query.setConnection(session.connection());
/* 180 */     KeyAndValueDTO<Long, Long> dto = new KeyAndValueDTO();
/* 181 */     dto.setKey(Long.valueOf(0L));
/* 182 */     dto.setValue(Long.valueOf(0L));
/* 183 */     if (aac001 != null) {
/*     */       
/* 185 */       StringBuffer buff1 = new StringBuffer();
/* 186 */       buff1.append("select nvl(sum(a.eac003),0) eac003 from ac43 a where a.aaz159=" + personelDto.getAaz159() + " and a.aaz289 in ('5001','5003') and a.aae017='0'");
/* 187 */       if (begin_time != null && begin_time.longValue() != 0L && end_time != null && end_time.longValue() != 0L) {
/* 188 */         buff1.append(" and a.aae003 between " + begin_time + " and " + end_time);
/*     */       }
/* 190 */       else if (begin_time != null && begin_time.longValue() != 0L && (end_time == null || end_time.longValue() == 0L)) {
/* 191 */         buff1.append(" and a.aae003 >= " + begin_time);
/*     */       }
/* 193 */       else if ((begin_time == null || begin_time.longValue() == 0L) && end_time != null && end_time.longValue() != 0L) {
/* 194 */         buff1.append(" and a.aae003 <= " + end_time);
/*     */       } 
/* 196 */       query.setQuerySQL(buff1.toString());
/* 197 */       Vector<?> vector = query.query();
/* 198 */       Iterator<?> iterator = vector.iterator();
/* 199 */       if (iterator.hasNext()) {
/* 200 */         HashMap tmp = (HashMap)iterator.next();
/* 201 */         dto.setKey(Long.valueOf(tmp.get("eac003").toString()));
/*     */       } 
/* 203 */       System.out.println(buff1);
/*     */       
/* 205 */       StringBuffer buff2 = new StringBuffer();
/* 206 */       buff2.append("select nvl(sum(a.eac003),0) eac003 from ac43 a where a.aaz159=" + personelDto.getAaz159() + "  and a.aaz289 in('5002')  and a.aae017='0'");
/* 207 */       if (begin_time != null && begin_time.longValue() != 0L && end_time != null && end_time.longValue() != 0L) {
/* 208 */         buff2.append(" and a.aae003 between " + begin_time + " and " + end_time);
/*     */       }
/* 210 */       else if (begin_time != null && begin_time.longValue() != 0L && (end_time == null || end_time.longValue() == 0L)) {
/* 211 */         buff2.append(" and a.aae003 >= " + begin_time);
/*     */       }
/* 213 */       else if ((begin_time == null || begin_time.longValue() == 0L) && end_time != null && end_time.longValue() != 0L) {
/* 214 */         buff2.append(" and a.aae003 <= " + end_time);
/*     */       } 
/* 216 */       query.setQuerySQL(buff2.toString());
/* 217 */       Vector<?> vector1 = query.query();
/* 218 */       Iterator<?> iterator1 = vector1.iterator();
/* 219 */       if (iterator1.hasNext()) {
/* 220 */         HashMap tmp = (HashMap)iterator1.next();
/* 221 */         dto.setValue(Long.valueOf(tmp.get("eac003").toString()));
/*     */       } 
/*     */     } else {
/* 224 */       throw new AppException("浜哄憳ID涓嶈兘涓虹┖");
/* 225 */     }  return dto;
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
/*     */   public List<PayFeeRecordInfoDTO> getPayFeeRecordInfoed(Long aac001, String aae140, Long begin_time, Long end_time) throws AppException {
/* 239 */     HBSession session = HBUtil.getHBSession();
/* 240 */     CommonQueryBS query = new CommonQueryBS();
/* 241 */     query.setConnection(session.connection());
/* 242 */     List<PayFeeRecordInfoDTO> list = null;
/* 243 */     StringBuffer buff = new StringBuffer();
/* 244 */     buff.append("Select /*+rule*/ a.aaz223,a.aab033,a.aac001,a.aae003,a.aae140,a.eac002,a.eac002,a.aae021,a.eac003,a.aae022,a.aae023,a.aae024,a.aae025,a.aae026,a.aae027,a.aae028,a.aae029,a.aae058,a.aic020,a.aaz157,a.aaz159,a.aaz308, a.aaz289,a.aaz001,a.eac066,a.aac013,a.eaz058,a.eaz035,a.aaa115,a.aae002,a.aae078 From Ac43 a Where a.aaz159 = (select max(c.aaz159) from Ac02 c where  c.aac001 =" + 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 249 */         aac001 + " and c.aae140 = '" + aae140 + "') and a.aae017='0'");
/* 250 */     if (begin_time != null && begin_time.longValue() != 0L && end_time != null && end_time.longValue() != 0L) {
/* 251 */       buff.append(" and a.aae003 between " + begin_time + " and " + end_time);
/*     */     }
/* 253 */     else if (begin_time != null && begin_time.longValue() != 0L && (end_time == null || end_time.longValue() == 0L)) {
/* 254 */       buff.append(" and a.aae003 >= " + begin_time);
/*     */     }
/* 256 */     else if ((begin_time == null || begin_time.longValue() == 0L) && end_time != null && end_time.longValue() != 0L) {
/* 257 */       buff.append(" and a.aae003 <= " + end_time);
/*     */     } 
/* 259 */     buff.append(" order by a.aae003 ");
/* 260 */     query.setQuerySQL(buff.toString());
/* 261 */     Vector<?> vector = query.query();
/* 262 */     Iterator<?> iterator = vector.iterator();
/* 263 */     if (iterator.hasNext()) {
/* 264 */       list = new ArrayList<PayFeeRecordInfoDTO>();
/* 265 */       while (iterator.hasNext()) {
/* 266 */         PayFeeRecordInfoDTO dto = new PayFeeRecordInfoDTO();
/* 267 */         HashMap tmp = (HashMap)iterator.next();
/* 268 */         if (tmp.get("aaa115") != null)
/* 269 */           dto.setAaa115(tmp.get("aaa115").toString()); 
/* 270 */         if (tmp.get("aaa121") != null)
/* 271 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/* 272 */         if (tmp.get("aab033") != null)
/* 273 */           dto.setAab033(tmp.get("aab033").toString()); 
/* 274 */         if (tmp.get("aac001") != null)
/* 275 */           dto.setAac001(Long.valueOf(tmp.get("aac001").toString())); 
/* 276 */         if (tmp.get("aac013") != null)
/* 277 */           dto.setAac013(tmp.get("aac013").toString()); 
/* 278 */         if (tmp.get("aae003") != null)
/* 279 */           dto.setAae003(Long.valueOf(tmp.get("aae003").toString())); 
/* 280 */         if (tmp.get("aae020") != null)
/* 281 */           dto.setAae020(Double.valueOf(tmp.get("aae020").toString())); 
/* 282 */         if (tmp.get("aae021") != null)
/* 283 */           dto.setAae021(Double.valueOf(tmp.get("aae021").toString())); 
/* 284 */         if (tmp.get("aae022") != null)
/* 285 */           dto.setAae022(Double.valueOf(tmp.get("aae022").toString())); 
/* 286 */         if (tmp.get("aae023") != null)
/* 287 */           dto.setAae023(Double.valueOf(tmp.get("aae023").toString())); 
/* 288 */         if (tmp.get("aae024") != null)
/* 289 */           dto.setAae024(Double.valueOf(tmp.get("aae024").toString())); 
/* 290 */         if (tmp.get("aae025") != null)
/* 291 */           dto.setAae025(Double.valueOf(tmp.get("aae025").toString())); 
/* 292 */         if (tmp.get("aae026") != null)
/* 293 */           dto.setAae026(Double.valueOf(tmp.get("aae026").toString())); 
/* 294 */         if (tmp.get("aae027") != null)
/* 295 */           dto.setAae027(Double.valueOf(tmp.get("aae027").toString())); 
/* 296 */         if (tmp.get("aae028") != null)
/* 297 */           dto.setAae028(Double.valueOf(tmp.get("aae028").toString())); 
/* 298 */         if (tmp.get("aae029") != null)
/* 299 */           dto.setAae029(Double.valueOf(tmp.get("aae029").toString())); 
/* 300 */         if (tmp.get("aae058") != null)
/* 301 */           dto.setAae058(Double.valueOf(tmp.get("aae058").toString())); 
/* 302 */         if (tmp.get("aae078") != null)
/* 303 */           dto.setAae078(tmp.get("aae078").toString()); 
/* 304 */         if (tmp.get("aae140") != null)
/* 305 */           dto.setAae140(tmp.get("aae140").toString()); 
/* 306 */         if (tmp.get("aic020") != null)
/* 307 */           dto.setAic020(Double.valueOf(tmp.get("aic020").toString())); 
/* 308 */         if (tmp.get("aaz001") != null)
/* 309 */           dto.setAaz001(Long.valueOf(tmp.get("aaz001").toString())); 
/* 310 */         if (tmp.get("aaz157") != null)
/* 311 */           dto.setAaz157(Long.valueOf(tmp.get("aaz157").toString())); 
/* 312 */         if (tmp.get("aaz159") != null)
/* 313 */           dto.setAaz159(Long.valueOf(tmp.get("aaz159").toString())); 
/* 314 */         if (tmp.get("aaz223") != null)
/* 315 */           dto.setAaz223(Long.valueOf(tmp.get("aaz223").toString())); 
/* 316 */         if (tmp.get("aaz289") != null)
/* 317 */           dto.setAaz289(Long.valueOf(tmp.get("aaz289").toString())); 
/* 318 */         if (tmp.get("aaz308") != null)
/* 319 */           dto.setAaz308(Long.valueOf(tmp.get("aaz308").toString())); 
/* 320 */         if (tmp.get("eac002") != null)
/* 321 */           dto.setEac002(tmp.get("eac002").toString()); 
/* 322 */         if (tmp.get("eac003") != null)
/* 323 */           dto.setEac003(Long.valueOf(tmp.get("eac003").toString())); 
/* 324 */         if (tmp.get("eac066") != null)
/* 325 */           dto.setEac066(tmp.get("eac066").toString()); 
/* 326 */         if (tmp.get("eaz035") != null)
/* 327 */           dto.setEaz035(Long.valueOf(tmp.get("eaz035").toString())); 
/* 328 */         if (tmp.get("eaz058") != null)
/* 329 */           dto.setEaz058(Long.valueOf(tmp.get("eaz058").toString())); 
/* 330 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 333 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\UnemploymentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
