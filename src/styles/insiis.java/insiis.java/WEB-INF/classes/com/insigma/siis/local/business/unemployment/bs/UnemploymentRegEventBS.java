/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa01;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PayFeeRecordInfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CalcUnemploymentBenefitOutDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.TotalMonthsDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPayFeeDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy01;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy011;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy011Id;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy012;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy012Id;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy013;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy013Id;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy015;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy015Id;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy016;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy016Id;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Dy01Id;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc20;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc21;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc21Id;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc22;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc23;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca6;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.ComParameter;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Hibernate;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ import org.hibernate.type.Type;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UnemploymentRegEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private UnemploymentRegDTO unemploymentRegDTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private List<UnemploymentPayFeeDTO> list;
/*     */   
/*     */   public UnemploymentRegDTO getUnemploymentRegDTO() {
/*  88 */     return this.unemploymentRegDTO;
/*     */   }
/*     */   
/*     */   public void setUnemploymentRegDTO(UnemploymentRegDTO unemploymentRegDTO) {
/*  92 */     this.unemploymentRegDTO = unemploymentRegDTO;
/*     */   }
/*     */   
/*     */   public List<UnemploymentPayFeeDTO> getList() {
/*  96 */     return this.list;
/*     */   }
/*     */   
/*     */   public void setList(List<UnemploymentPayFeeDTO> list) {
/* 100 */     this.list = list;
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
/*     */   public void checkIDIsNotExist(String ejc001, String eje002) throws AppException {
/* 112 */     System.out.println(eje002);
/* 113 */     System.out.println(ejc001);
/* 114 */     HBSession session = HBUtil.getHBSession();
/* 115 */     if (eje002.equals("1")) {
/* 116 */       System.out.println("====");
/* 117 */       String hql = "from Jca6 a where a.ejc001=:ejc001";
/* 118 */       Query query = session.createQuery(hql);
/* 119 */       query.setString("ejc001", ejc001);
/* 120 */       List<Jca6> jca6List = query.list();
/* 121 */       if (jca6List.size() > 0) {
/* 122 */         throw new AppException("璇ュけ涓氳瘉鍙峰凡缁忓瓨鍦?璇烽噸鏂拌緭鍏ワ紒");
/*     */       }
/*     */     } else {
/* 125 */       String hql = "from Jc20 a where a.ejc001=:ejc001";
/* 126 */       Query query = session.createQuery(hql);
/* 127 */       query.setString("ejc001", ejc001);
/* 128 */       List<Jc20> jc20List = query.list();
/* 129 */       if (jc20List.size() > 0) {
/* 130 */         throw new AppException("璇ュけ涓氳瘉鍙峰凡缁忓瓨鍦?璇烽噸鏂拌緭鍏ワ紒");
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
/*     */ 
/*     */   
/*     */   public boolean checkHasReg(Long aac001) {
/* 145 */     HBSession sess = HBUtil.getHBSession();
/* 146 */     List<Jc20> jc20List = sess.createQuery("from Jc20 a where a.aac001=:aac001 order by a.aaz308 desc")
/* 147 */       .setLong("aac001", aac001.longValue()).list();
/* 148 */     if (jc20List.size() > 0) {
/* 149 */       Jc20 jc20 = jc20List.get(0);
/* 150 */       if (jc20.getEjc005().equals("0")) {
/* 151 */         return true;
/*     */       }
/*     */     } 
/* 154 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEjc001(String ejc004, String eje002) throws AppException {
/* 162 */     String ejc001 = new String();
/* 163 */     String date = new String();
/* 164 */     SysCal syscal = new SysCal();
/* 165 */     String query = new String();
/* 166 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 168 */     if (eje002.equals("1")) {
/* 169 */       query = "select nvl(max(ejc001),1) ejc001 from Jca6 where ejc001 like 'N" + DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4) + "%'";
/* 170 */       SQLQuery queryLastEjc001 = sess.createSQLQuery(query);
/* 171 */       queryLastEjc001.addScalar("ejc001", (Type)Hibernate.STRING);
/* 172 */       ejc001 = (String)queryLastEjc001.uniqueResult();
/*     */       
/* 174 */       if (ejc001.equals("1")) {
/* 175 */         return "N" + DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4) + "0001";
/*     */       }
/* 177 */       long next = Long.parseLong(ejc001.substring(1, 9));
/* 178 */       next++;
/* 179 */       return "N" + next;
/*     */     } 
/*     */ 
/*     */     
/* 183 */     Date sysdate = syscal.getSysdate();
/* 184 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 185 */     String str = sdf.format(sysdate).trim();
/*     */     
/* 187 */     if (Long.valueOf(str).longValue() >= 20150101L) {
/* 188 */       String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */       
/* 190 */       String sqlaa10 = "from Aa10 where aaa100='AAA114' and aaa105 like '%" + aae011 + "%'";
/* 191 */       Query queryAa10 = sess.createQuery(sqlaa10);
/*     */       
/* 193 */       List<Aa10> aa10List = queryAa10.list();
/* 194 */       if (aa10List.size() > 0) {
/* 195 */         String eab035 = ((Aa10)aa10List.get(0)).getAaa103().trim();
/*     */         
/* 197 */         if (eab035 != null && eab035.contains("鍗楁箹鍖哄氨涓氱鐞嗘湇鍔″")) {
/*     */           
/* 199 */           query = "select nvl(max(ejc001),1) ejc001 from Jc20 where ejc001 like '" + DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4) + "2____'";
/* 200 */           SQLQuery queryLastEjc001 = sess.createSQLQuery(query);
/* 201 */           queryLastEjc001.addScalar("ejc001", (Type)Hibernate.STRING);
/* 202 */           ejc001 = (String)queryLastEjc001.uniqueResult();
/* 203 */           if (ejc001.equals("1")) {
/* 204 */             return String.valueOf(DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4)) + "20001";
/*     */           }
/* 206 */           long next = Long.parseLong(ejc001);
/* 207 */           next++;
/* 208 */           return (new StringBuilder(String.valueOf(next))).toString();
/*     */         } 
/* 210 */         if (eab035 != null && eab035.contains("绉€娲插尯灏变笟绠＄悊鏈嶅姟澶?)) {
/*     */           
/* 212 */           query = "select nvl(max(ejc001),1) ejc001 from Jc20 where ejc001 like '" + DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4) + "3____'";
/* 213 */           SQLQuery queryLastEjc001 = sess.createSQLQuery(query);
/* 214 */           queryLastEjc001.addScalar("ejc001", (Type)Hibernate.STRING);
/* 215 */           ejc001 = (String)queryLastEjc001.uniqueResult();
/* 216 */           if (ejc001.equals("1")) {
/* 217 */             return String.valueOf(DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4)) + "30001";
/*     */           }
/* 219 */           long next = Long.parseLong(ejc001);
/* 220 */           next++;
/* 221 */           return (new StringBuilder(String.valueOf(next))).toString();
/*     */         } 
/* 223 */         if (eab035 != null && eab035.contains("缁忓紑鍖轰汉鍔涚ぞ淇濆眬")) {
/*     */           
/* 225 */           query = "select nvl(max(ejc001),1) ejc001 from Jc20 where ejc001 like '" + DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4) + "4____'";
/* 226 */           SQLQuery queryLastEjc001 = sess.createSQLQuery(query);
/* 227 */           queryLastEjc001.addScalar("ejc001", (Type)Hibernate.STRING);
/* 228 */           ejc001 = (String)queryLastEjc001.uniqueResult();
/* 229 */           if (ejc001.equals("1")) {
/* 230 */             return String.valueOf(DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4)) + "40001";
/*     */           }
/* 232 */           long next = Long.parseLong(ejc001);
/* 233 */           next++;
/* 234 */           return (new StringBuilder(String.valueOf(next))).toString();
/*     */         } 
/*     */       } else {
/*     */         
/* 238 */         throw new AppException("璇ユ搷浣滀汉鍛樻病鏈夋潈闄?);
/*     */       } 
/*     */     } else {
/* 241 */       query = "select nvl(max(ejc001),1) ejc001 from Jc20 where ejc001 like '" + DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4) + "%'";
/* 242 */       SQLQuery queryLastEjc001 = sess.createSQLQuery(query);
/* 243 */       queryLastEjc001.addScalar("ejc001", (Type)Hibernate.STRING);
/* 244 */       ejc001 = (String)queryLastEjc001.uniqueResult();
/* 245 */       if (ejc001.equals("1")) {
/* 246 */         return String.valueOf(DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4)) + "0001";
/*     */       }
/* 248 */       long next = Long.parseLong(ejc001);
/* 249 */       next++;
/* 250 */       return (new StringBuilder(String.valueOf(next))).toString();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 255 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String returnejc001(String ejc004) throws AppException {
/* 260 */     String ejc001 = null;
/*     */     
/* 262 */     ejc001 = getEjc001(ejc004, "0");
/* 263 */     return ejc001;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 269 */     HBSession sess = HBUtil.getHBSession();
/* 270 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/* 273 */     String hql1 = "from Ac01 a where a.aac001=:aac001 ";
/* 274 */     Query query1 = sess.createQuery(hql1);
/* 275 */     query1.setLong("aac001", this.unemploymentRegDTO.getAac001().longValue());
/* 276 */     List<Ac01> Ac01List = query1.list();
/* 277 */     Ac01 ac01 = new Ac01();
/* 278 */     BeanUtil.propertyCopy(Ac01List.get(0), ac01);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 284 */     this.unemploymentRegDTO.setAab301("330400");
/* 285 */     this.unemploymentRegDTO.setAae043(String.valueOf(DateUtil.getYM(syscal.getSysdate()).toString()) + "01");
/* 286 */     this.unemploymentRegDTO.setAac002(this.unemploymentRegDTO.getAae135());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 292 */     String hql = "from Dy01 a where a.id.aac003=:aac003 and  a.id.aac002=:aac002";
/* 293 */     Query query = sess.createQuery(hql);
/* 294 */     query.setString("aac003", this.unemploymentRegDTO.getAac003());
/* 295 */     query.setString("aac002", this.unemploymentRegDTO.getAac002());
/* 296 */     List<Dy01> Dy01List = query.list();
/*     */     
/* 298 */     if (Dy01List.size() == 0) {
/* 299 */       Dy01Id dy01Id = new Dy01Id();
/* 300 */       CopyIgnoreProperty.copy(ac01, dy01Id);
/* 301 */       Dy01 dy01 = new Dy01();
/* 302 */       CopyIgnoreProperty.copy(this.unemploymentRegDTO, dy01Id);
/* 303 */       dy01Id.setAac001(ac01.getEac001());
/* 304 */       dy01.setId(dy01Id);
/* 305 */       sess.save(dy01);
/*     */     } 
/*     */ 
/*     */     
/* 309 */     Dy011Id dy011Id = new Dy011Id();
/* 310 */     Dy011 dy011 = new Dy011();
/* 311 */     CopyIgnoreProperty.copy(ac01, dy011Id);
/* 312 */     CopyIgnoreProperty.copy(this.unemploymentRegDTO, dy011Id);
/* 313 */     dy011Id.setAac001(ac01.getEac001());
/* 314 */     dy011Id.setAac184(this.unemploymentRegDTO.getAac184());
/* 315 */     dy011Id.setAca111(this.unemploymentRegDTO.getAca111());
/* 316 */     dy011.setId(dy011Id);
/* 317 */     sess.save(dy011);
/*     */ 
/*     */     
/* 320 */     Dy012Id dy012Id = new Dy012Id();
/* 321 */     CopyIgnoreProperty.copy(ac01, dy012Id);
/* 322 */     Dy012 dy012 = new Dy012();
/* 323 */     CopyIgnoreProperty.copy(this.unemploymentRegDTO, dy012Id);
/* 324 */     dy012Id.setAac001(ac01.getEac001());
/* 325 */     dy012.setId(dy012Id);
/* 326 */     sess.save(dy012);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 331 */     String query2 = new String();
/* 332 */     String query3 = new String();
/*     */ 
/*     */     
/* 335 */     String adc001 = null;
/*     */ 
/*     */     
/* 338 */     query2 = "select a.adc001 from Dy013 a where a.aac003='" + this.unemploymentRegDTO.getAac003() + 
/* 339 */       "' and a.aac002='" + this.unemploymentRegDTO.getAac002() + "'";
/*     */     
/* 341 */     SQLQuery queryLastEjc001 = sess.createSQLQuery(query2);
/*     */ 
/*     */     
/* 344 */     String acd001_1 = (String)queryLastEjc001.uniqueResult();
/*     */ 
/*     */     
/* 347 */     if (acd001_1 != null) {
/* 348 */       adc001 = acd001_1;
/*     */     }
/*     */     else {
/*     */       
/* 352 */       Dy013Id dy013Id = new Dy013Id();
/* 353 */       CopyIgnoreProperty.copy(ac01, dy013Id);
/* 354 */       Dy013 dy013 = new Dy013();
/* 355 */       CopyIgnoreProperty.copy(this.unemploymentRegDTO, dy013Id);
/* 356 */       dy013Id.setAac001(ac01.getEac001());
/*     */ 
/*     */       
/* 359 */       String hqlJc23 = "from Jc23 a where a.id.aaa103=:aaa103 ";
/* 360 */       Query queryJc23 = sess.createQuery(hqlJc23);
/* 361 */       queryJc23.setString("aaa103", this.unemploymentRegDTO.getEab036());
/* 362 */       List<Jc23> Jc23List = queryJc23.list();
/*     */ 
/*     */ 
/*     */       
/* 366 */       query3 = "select SEQ_ADC001.NEXTVAL adc001 from dual";
/* 367 */       SQLQuery queryLastEjc002 = sess.createSQLQuery(query3);
/* 368 */       BigDecimal acd001_2 = (BigDecimal)queryLastEjc002.uniqueResult();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 377 */       adc001 = String.valueOf(
/* 378 */           Long.valueOf(
/*     */             
/* 380 */             "33040199" + 
/* 381 */             DateUtil.getYM(syscal.getSysdate()).toString().substring(2, 4) + 
/* 382 */             "000000").longValue() + 
/* 383 */           acd001_2.longValue());
/*     */ 
/*     */       
/* 386 */       dy013Id.setAdc001(adc001);
/* 387 */       dy013Id.setAaf011("鍢夊叴甯傚氨涓氱鐞嗘湇鍔″眬");
/* 388 */       dy013Id.setBcd028("");
/* 389 */       dy013Id.setAac187(String.valueOf(DateUtil.getYM(syscal.getSysdate()).toString()) + "01");
/* 390 */       dy013.setId(dy013Id);
/* 391 */       sess.save(dy013);
/*     */     } 
/*     */     
/* 394 */     Long aaz308 = this.unemploymentRegDTO.getAaz308();
/* 395 */     String sql1 = null;
/* 396 */     String sql2 = null;
/* 397 */     String sql3 = null;
/* 398 */     String sql4 = null;
/* 399 */     String sql5 = null;
/* 400 */     String sql6 = null;
/*     */ 
/*     */ 
/*     */     
/* 404 */     Dy015Id dy015Id = new Dy015Id();
/* 405 */     CopyIgnoreProperty.copy(ac01, dy015Id);
/* 406 */     Dy015 dy015 = new Dy015();
/* 407 */     CopyIgnoreProperty.copy(this.unemploymentRegDTO, dy015Id);
/* 408 */     dy015Id.setAac001(ac01.getEac001());
/* 409 */     dy015Id.setAdf210("330400");
/* 410 */     dy015.setId(dy015Id);
/* 411 */     sess.save(dy015);
/*     */ 
/*     */ 
/*     */     
/* 415 */     Dy016Id dy016Id = new Dy016Id();
/* 416 */     CopyIgnoreProperty.copy(ac01, dy016Id);
/* 417 */     Dy016 dy016 = new Dy016();
/* 418 */     CopyIgnoreProperty.copy(this.unemploymentRegDTO, dy016Id);
/* 419 */     dy016Id.setAac001(ac01.getEac001());
/* 420 */     dy016Id.setAae170("20");
/* 421 */     dy016Id.setAac021(this.unemploymentRegDTO.getEjc001());
/* 422 */     dy016Id.setAjc120(this.unemploymentRegDTO.getAjc092());
/* 423 */     dy016Id.setAjc055(this.unemploymentRegDTO.getAjc059());
/* 424 */     dy016Id.setAjc097(Long.valueOf(this.unemploymentRegDTO.getAaa111()));
/* 425 */     dy016Id.setAjc100(String.valueOf(this.unemploymentRegDTO.getEae007()));
/* 426 */     dy016Id.setAjc096(Double.valueOf(this.unemploymentRegDTO.getAjc097().longValue() * 894.0D));
/* 427 */     dy016Id.setAjc167(Double.valueOf(894.0D));
/* 428 */     dy016Id.setAjc098(this.unemploymentRegDTO.getAjc097());
/* 429 */     dy016Id.setAjc152(Double.valueOf(82.0D));
/* 430 */     dy016.setId(dy016Id);
/* 431 */     sess.save(dy016);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 440 */     Jc20 jc20 = new Jc20();
/* 441 */     BeanUtil.propertyCopy(this.unemploymentRegDTO, jc20);
/* 442 */     jc20.setEjc002(new Double("0"));
/* 443 */     jc20.setAae100("1");
/*     */     
/* 445 */     jc20.setAdc001(adc001);
/* 446 */     jc20.setAaf001("鍢夊叴甯傚氨涓氱鐞嗘湇鍔″眬");
/* 447 */     jc20.setAac187(String.valueOf(DateUtil.getYM(syscal.getSysdate()).toString()) + "01");
/* 448 */     jc20.setAdf210("330400");
/* 449 */     sess.save(jc20);
/*     */     
/* 451 */     Jc22 jc22 = new Jc22();
/* 452 */     jc22.setEje002(this.unemploymentRegDTO.getEje002());
/* 453 */     BeanUtil.propertyCopy(this.unemploymentRegDTO, jc22);
/* 454 */     sess.save(jc22);
/*     */     int i;
/* 456 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 457 */       Ac73 ac73 = new Ac73();
/* 458 */       Ac73Id ac73Id = new Ac73Id();
/* 459 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 460 */       ac73Id.setAaz308(this.unemploymentRegDTO.getAaz308());
/* 461 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 462 */       ac73.setId(ac73Id);
/* 463 */       sess.save(ac73);
/*     */     } 
/*     */ 
/*     */     
/* 467 */     for (i = 0; i < this.list.size(); i++) {
/* 468 */       Jc21 jc21 = new Jc21();
/* 469 */       Jc21Id id = new Jc21Id();
/* 470 */       BeanUtil.propertyCopy(this.list.get(i), jc21);
/* 471 */       BeanUtil.propertyCopy(this.list.get(i), id);
/* 472 */       id.setAaz308(this.unemploymentRegDTO.getAaz308());
/* 473 */       jc21.setId(id);
/* 474 */       sess.save(jc21);
/*     */     } 
/*     */     
/* 477 */     Ac72 ac72 = new Ac72();
/* 478 */     BeanUtil.propertyCopy(this.unemploymentRegDTO, ac72);
/* 479 */     sess.save(ac72);
/* 480 */     sess.flush();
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
/* 530 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 536 */     HBSession sess = HBUtil.getHBSession();
/* 537 */     Jc22 jc22 = (Jc22)sess.get(Jc22.class, aaz308);
/* 538 */     Ac72 ac72 = (Ac72)sess.get(Ac72.class, aaz308);
/* 539 */     this.unemploymentRegDTO = new UnemploymentRegDTO();
/*     */     
/* 541 */     BeanUtil.propertyCopy(jc22, this.unemploymentRegDTO);
/* 542 */     BeanUtil.propertyCopy(ac72, this.unemploymentRegDTO);
/* 543 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 544 */     query.setLong("aaz308", aaz308.longValue());
/* 545 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 546 */     this.ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 547 */     while (ac73Lst.hasNext()) {
/* 548 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 549 */       Ac73 ac73 = ac73Lst.next();
/* 550 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 551 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 552 */       benefitConfirmItemDTO.setAaa036(ac73.getId().getAaa036());
/* 553 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, benefitConfirmItemDTO.getAaa036());
/* 554 */       if (aa17.getEae004().equals("0")) {
/* 555 */         this.ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 563 */     HBSession sess = HBUtil.getHBSession();
/* 564 */     Jc10 jc10 = new Jc10();
/* 565 */     Query query = sess.createQuery("from Jc10 where aac001=:aac001");
/* 566 */     query.setLong("aac001", this.unemploymentRegDTO.getAac001().longValue());
/* 567 */     if (query.list().size() > 0) {
/* 568 */       Jc10 old_Jc10 = query.list().get(0);
/* 569 */       sess.delete(old_Jc10);
/*     */     } 
/* 571 */     BeanUtil.propertyCopy(this.unemploymentRegDTO, jc10);
/* 572 */     sess.save(jc10);
/*     */ 
/*     */     
/* 575 */     Ac60Id ac60Id = new Ac60Id();
/* 576 */     ac60Id.setAac001(this.unemploymentRegDTO.getAac001());
/* 577 */     ac60Id.setEae003("50");
/* 578 */     Ac60 old_Ac60 = (Ac60)sess.get(Ac60.class, (Serializable)ac60Id);
/* 579 */     if (old_Ac60 != null) {
/* 580 */       sess.delete(old_Ac60);
/*     */     }
/* 582 */     Ac60 ac60 = new Ac60();
/* 583 */     BeanUtil.propertyCopy(this.unemploymentRegDTO, ac60);
/* 584 */     ac60.setAae116("0");
/* 585 */     ac60.setId(ac60Id);
/* 586 */     sess.save(ac60);
/*     */ 
/*     */ 
/*     */     
/* 590 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003='50')")
/* 591 */       .setLong("aac001", this.unemploymentRegDTO.getAac001().longValue()).list(); int i;
/* 592 */     for (i = 0; i < ac61List.size(); i++) {
/* 593 */       sess.delete(ac61List.get(i));
/*     */     }
/* 595 */     sess.flush();
/* 596 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 597 */       BenefitConfirmItemDTO benefitConfirmItemDTO = this.ac73ItemLst.get(i);
/* 598 */       Ac61 ac61 = new Ac61();
/* 599 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 600 */       ac61.setAaz179(aaz179);
/* 601 */       ac61.setAac001(this.unemploymentRegDTO.getAac001());
/* 602 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 603 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 604 */       ac61.setAae041(Long.valueOf(this.unemploymentRegDTO.getEae007().longValue()));
/* 605 */       sess.save(ac61);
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
/*     */   public TotalMonthsDTO calcTotalMonth(Long aac001) throws AppException {
/* 619 */     HBSession sess = HBUtil.getHBSession();
/* 620 */     String queryString = "from Ac60 where aac001=:aac001 and eae003=:eae003";
/* 621 */     Query query = sess.createQuery(queryString);
/* 622 */     query.setLong("aac001", aac001.longValue());
/* 623 */     query.setString("eae003", "50");
/*     */     
/* 625 */     Long eae007 = null;
/* 626 */     Long eae008 = null;
/*     */     
/* 628 */     List<Ac60> list = query.list();
/* 629 */     if (list.size() != 0) {
/* 630 */       Ac60 ac60 = list.get(0);
/* 631 */       eae007 = ac60.getEae007();
/*     */     } 
/* 633 */     eae007 = null;
/* 634 */     KeyAndValueDTO<Long, Long> keyAndValueDTO = new KeyAndValueDTO();
/* 635 */     keyAndValueDTO = (new UnemploymentBS()).unemploymentSumContributionMonth(aac001, eae007, eae008);
/* 636 */     Long ajc092 = (Long)keyAndValueDTO.getKey();
/* 637 */     Long ejc006 = (Long)keyAndValueDTO.getValue();
/*     */     
/* 639 */     TotalMonthsDTO totalMonthsDTO = new TotalMonthsDTO();
/* 640 */     totalMonthsDTO.setAjc092(ajc092);
/* 641 */     totalMonthsDTO.setEjc006(ejc006);
/*     */     
/* 643 */     List<PayFeeRecordInfoDTO> payFeeLst = new ArrayList<PayFeeRecordInfoDTO>();
/* 644 */     payFeeLst = (new UnemploymentBS()).getPayFeeRecordInfoed(aac001, "50", eae007, eae008);
/* 645 */     List<UnemploymentPayFeeDTO> upfList = calcUmemploymentPayFee(payFeeLst);
/*     */     
/* 647 */     for (int i = 0; i < upfList.size(); i++) {
/* 648 */       Long aaz001 = ((UnemploymentPayFeeDTO)upfList.get(i)).getAaz001();
/* 649 */       OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 650 */       SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(aaz001);
/* 651 */       ((UnemploymentPayFeeDTO)upfList.get(i)).setAab001(orgInfoPublicDTO.getAab001());
/* 652 */       ((UnemploymentPayFeeDTO)upfList.get(i)).setAab004(orgInfoPublicDTO.getAab004());
/* 653 */       ((UnemploymentPayFeeDTO)upfList.get(i)).setFlag("0");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 659 */     CommonQueryBS query1 = new CommonQueryBS();
/* 660 */     query1.setConnection(sess.connection());
/*     */ 
/*     */     
/* 663 */     query1.setQuerySQL("select distinct a.aac001,b.aaz001,b.aae041,b.aae042,b.ajc092,b.ejc006,b.ejc013 from (select aac001,aaz308 from jca6 union select aac001,aaz308 from jc20 union select aac001,aaz308 from jca2) a,jc21 b where a.aaz308=b.aaz308 and a.aac001=" + aac001 + " order by b.aae041");
/*     */     
/* 665 */     Vector<?> vector = query1.query();
/* 666 */     Iterator<?> iterator = vector.iterator();
/* 667 */     List<UnemploymentPayFeeDTO> payFeeLst1 = new ArrayList<UnemploymentPayFeeDTO>();
/* 668 */     while (iterator.hasNext()) {
/* 669 */       UnemploymentPayFeeDTO dto = new UnemploymentPayFeeDTO();
/* 670 */       HashMap tmp = (HashMap)iterator.next();
/* 671 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 672 */       payFeeLst1.add(dto);
/*     */     } 
/*     */     
/* 675 */     List<UnemploymentPayFeeDTO> upfList_new = new ArrayList<UnemploymentPayFeeDTO>();
/*     */     
/* 677 */     for (int j = 0; j < payFeeLst1.size(); j++) {
/* 678 */       UnemploymentPayFeeDTO dto1 = new UnemploymentPayFeeDTO();
/* 679 */       CopyIgnoreProperty.copy(payFeeLst1.get(j), dto1);
/* 680 */       Long aaz001_1 = ((UnemploymentPayFeeDTO)payFeeLst1.get(j)).getAaz001();
/*     */       
/* 682 */       OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 683 */       SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(aaz001_1);
/* 684 */       dto1.setAab001(orgInfoPublicDTO.getAab001());
/* 685 */       dto1.setAab004(orgInfoPublicDTO.getAab004());
/* 686 */       if (dto1.getEjc013() != null && !dto1.getEjc013().equals("")) {
/* 687 */         dto1.setFlag("1");
/*     */       }
/* 689 */       upfList_new.add(dto1);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 698 */     for (UnemploymentPayFeeDTO dto : upfList) {
/* 699 */       boolean flag = true;
/* 700 */       for (UnemploymentPayFeeDTO dto1 : payFeeLst1) {
/* 701 */         if (dto1.getAaz001().longValue() == dto.getAaz001().longValue() && 
/* 702 */           dto1.getAae041().longValue() == dto.getAae041().longValue() && 
/* 703 */           dto1.getAae042().longValue() == dto.getAae042().longValue()) {
/* 704 */           flag = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 709 */       if (flag) {
/* 710 */         UnemploymentPayFeeDTO dto2 = new UnemploymentPayFeeDTO();
/* 711 */         CopyIgnoreProperty.copy(dto, dto2);
/* 712 */         upfList_new.add(dto2);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 719 */     totalMonthsDTO.setPayFeeLst(upfList_new);
/* 720 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 721 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(aac001, "50");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 726 */     String hql_ac43 = "from Ac43 a where a.aac001=:aac001 and a.aae140='50'  order by a.aae003 desc ";
/* 727 */     Query query_ac43 = sess.createQuery(hql_ac43);
/* 728 */     query_ac43.setLong("aac001", aac001.longValue());
/* 729 */     List<Ac43> list_ac43 = query_ac43.list();
/* 730 */     if (!list_ac43.isEmpty()) {
/* 731 */       String hql_ab01 = "from Ab01 a where a.aaz001=:aaz001";
/* 732 */       Query query_ab01 = sess.createQuery(hql_ab01);
/* 733 */       query_ab01.setLong("aaz001", ((Ac43)list_ac43.get(0)).getAaz001().longValue());
/* 734 */       Ab01 ab01 = (Ab01)query_ab01.uniqueResult();
/* 735 */       totalMonthsDTO.setAab001(ab01.getAab001());
/*     */     } else {
/* 737 */       Ab01 ab01 = (Ab01)sess.load(Ab01.class, ((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/* 738 */       totalMonthsDTO.setAab001(ab01.getAab001());
/*     */     } 
/*     */     
/* 741 */     totalMonthsDTO.setAjc059(new Long(calcLastBenefit(aac001)));
/*     */     
/* 743 */     return totalMonthsDTO;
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
/*     */   public List<UnemploymentPayFeeDTO> calcUmemploymentPayFee(List<PayFeeRecordInfoDTO> payFeeList) {
/* 755 */     List<UnemploymentPayFeeDTO> upfList = new ArrayList<UnemploymentPayFeeDTO>();
/* 756 */     if (payFeeList == null) {
/* 757 */       return upfList;
/*     */     }
/*     */     
/* 760 */     long preaaz001 = 0L;
/* 761 */     int aae041 = 0;
/* 762 */     int aae042 = 0;
/* 763 */     int ajc092 = 0;
/* 764 */     int ejc006 = 0;
/*     */     
/* 766 */     for (PayFeeRecordInfoDTO pfr : payFeeList) {
/*     */       
/* 768 */       if (pfr.getEac003().intValue() == 0) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 775 */       if (preaaz001 == 0L) {
/* 776 */         preaaz001 = pfr.getAaz001().longValue();
/* 777 */         aae041 = pfr.getAae003().intValue();
/* 778 */         aae042 = DateUtil.addMonths(pfr.getAae003().intValue(), pfr.getEac003().intValue() - 1);
/* 779 */         if (pfr.getAaz289().longValue() == 5001L || pfr.getAaz289().longValue() == 5003L) {
/* 780 */           ajc092 = pfr.getEac003().intValue();
/* 781 */           ejc006 = 0; continue;
/* 782 */         }  if (pfr.getAaz289().longValue() == 5002L) {
/* 783 */           ajc092 = 0;
/* 784 */           ejc006 = pfr.getEac003().intValue();
/*     */         } 
/*     */         
/*     */         continue;
/*     */       } 
/* 789 */       if (pfr.getAaz001().longValue() != preaaz001 || DateUtil.addMonths(aae042, 1) != pfr.getAae003().intValue()) {
/* 790 */         UnemploymentPayFeeDTO upf = new UnemploymentPayFeeDTO();
/* 791 */         upf.setAaz001(new Long(preaaz001));
/* 792 */         upf.setAae041(new Long(aae041));
/* 793 */         upf.setAae042(new Long(aae042));
/* 794 */         upf.setAjc092(new Long(ajc092));
/* 795 */         upf.setEjc006(new Long(ejc006));
/* 796 */         upfList.add(upf);
/* 797 */         preaaz001 = pfr.getAaz001().longValue();
/* 798 */         aae041 = pfr.getAae003().intValue();
/* 799 */         aae042 = DateUtil.addMonths(pfr.getAae003().intValue(), pfr.getEac003().intValue() - 1);
/* 800 */         if (pfr.getAaz289().longValue() == 5001L || pfr.getAaz289().longValue() == 5003L) {
/* 801 */           ajc092 = pfr.getEac003().intValue();
/* 802 */           ejc006 = 0; continue;
/* 803 */         }  if (pfr.getAaz289().longValue() == 5002L) {
/* 804 */           ajc092 = 0;
/* 805 */           ejc006 = pfr.getEac003().intValue();
/*     */         } 
/*     */         
/*     */         continue;
/*     */       } 
/* 810 */       aae042 = DateUtil.addMonths(pfr.getAae003().intValue(), pfr.getEac003().intValue() - 1);
/* 811 */       if (pfr.getAaz289().longValue() == 5001L || pfr.getAaz289().longValue() == 5003L) {
/* 812 */         ajc092 += pfr.getEac003().intValue(); continue;
/* 813 */       }  if (pfr.getAaz289().longValue() == 5002L) {
/* 814 */         ejc006 += pfr.getEac003().intValue();
/*     */       }
/*     */     } 
/*     */     
/* 818 */     if (preaaz001 != 0L) {
/* 819 */       UnemploymentPayFeeDTO upf = new UnemploymentPayFeeDTO();
/* 820 */       upf.setAaz001(new Long(preaaz001));
/* 821 */       upf.setAae041(new Long(aae041));
/* 822 */       upf.setAae042(new Long(aae042));
/* 823 */       upf.setAjc092(new Long(ajc092));
/* 824 */       upf.setEjc006(new Long(ejc006));
/* 825 */       upfList.add(upf);
/*     */     } 
/*     */     
/* 828 */     return upfList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int calcLastBenefit(Long aac001) throws AppException {
/* 839 */     HBSession sess = HBUtil.getHBSession();
/* 840 */     int last = 0;
/*     */     
/* 842 */     String qs1 = "from Jc10 t where t.aac001 =:aac001";
/* 843 */     Query query = sess.createQuery(qs1);
/* 844 */     query.setLong("aac001", aac001.longValue());
/* 845 */     List<Jc10> list1 = query.list();
/* 846 */     if (list1.size() != 0) {
/* 847 */       Jc10 jc10 = list1.get(0);
/* 848 */       Long ajc097 = jc10.getAjc097();
/*     */       
/* 850 */       String qs2 = "from Ac60 t where t.id.aac001 = :aac001 and t.id.eae003 =:eae003 order by t.eae007";
/* 851 */       query = sess.createQuery(qs2);
/* 852 */       query.setLong("aac001", aac001.longValue());
/* 853 */       query.setString("eae003", "50");
/* 854 */       List<?> list2 = query.list();
/* 855 */       if (list2.size() > 0) {
/* 856 */         Ac60 ac60 = (Ac60)list2.get(0);
/* 857 */         Long start = ac60.getEae007();
/* 858 */         String qs3 = "select count(*) as cnt from (select b.eac064 from Ac82 a,Ac83 b where a.eaz047 = b.eaz047 and aaa036 = :aaa036 and a.aac001 = :aac001 and b.eac064 >= :start group by eac064 having sum(aae019) > 0)";
/*     */ 
/*     */         
/* 861 */         SQLQuery query1 = sess.createSQLQuery(qs3);
/* 862 */         query1.setString("aaa036", "500001");
/* 863 */         query1.setLong("aac001", aac001.longValue());
/* 864 */         query1.setLong("start", start.longValue());
/* 865 */         query1.addScalar("cnt", (Type)Hibernate.LONG);
/* 866 */         Long a = Long.valueOf(ajc097.longValue() - ((Long)query1.uniqueResult()).longValue());
/* 867 */         last = a.intValue();
/*     */       } 
/*     */     } else {
/*     */       
/* 871 */       last = 0;
/*     */     } 
/*     */     
/* 874 */     return last;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcUnemploymentBenefitOutDTO calcUnemploymentBenefit(Long aac001, Long ajc092, Long ajc059, Long ejc006, String eje002) throws AppException {
/* 880 */     CalcUnemploymentBenefitOutDTO calcBenefitDTO = new CalcUnemploymentBenefitOutDTO();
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
/* 897 */     if (ejc006.longValue() % 2L > 0L) {
/* 898 */       ejc006 = Long.valueOf(ejc006.longValue() + 1L);
/*     */     }
/* 900 */     int lowMonth = (int)(ejc006.longValue() / 2L);
/* 901 */     int normalMonth = calcBenefitMonth(Long.valueOf(ajc092.longValue() + lowMonth));
/* 902 */     int ajc097 = ajc059.intValue() + normalMonth;
/* 903 */     calcBenefitDTO.setAaa111(normalMonth);
/*     */     
/* 905 */     if (normalMonth == 0) {
/* 906 */       ajc097 = ajc059.intValue() + normalMonth;
/* 907 */       calcBenefitDTO.setAaa111(normalMonth);
/*     */     } 
/*     */     
/* 910 */     if (ajc097 > 24) {
/* 911 */       calcBenefitDTO.setAjc097(24);
/*     */     } else {
/* 913 */       calcBenefitDTO.setAjc097(ajc097);
/*     */     } 
/*     */     
/* 916 */     Double ajc151 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("12", new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())));
/* 917 */     calcBenefitDTO.setAjc151(ajc151);
/* 918 */     Double ajc076 = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("13", new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())));
/*     */ 
/*     */     
/* 921 */     calcBenefitDTO.setAjc076(ajc076);
/*     */     
/* 923 */     Long a = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/* 924 */     if (calcBenefitDTO.getAjc097() > 0) {
/* 925 */       calcBenefitDTO.setEae007(String.valueOf(DateUtil.addMonths(
/* 926 */               a.intValue(), 1)));
/* 927 */       calcBenefitDTO.setEae008(String.valueOf(DateUtil.addMonths(
/* 928 */               a.intValue(), calcBenefitDTO.getAjc097())));
/*     */     } else {
/*     */       
/* 931 */       throw new AppException("娌℃湁澶变笟寰呴亣鍙互浜彈锛?);
/*     */     } 
/*     */     
/* 934 */     if (eje002.equals("1")) {
/*     */       
/* 936 */       calcBenefitDTO.setEac046(Double.valueOf(Math.ceil(Arith.mul(Arith.mul(ajc151.doubleValue(), (ajc059.intValue() + normalMonth + lowMonth)), 0.4D))));
/*     */     } else {
/* 938 */       calcBenefitDTO.setEac046(new Double(0.0D));
/*     */     } 
/*     */     
/* 941 */     Aa01 aa01 = ComParameter.getAa01("UNEMPLOY_ADDRESS");
/* 942 */     if (eje002.equals("1")) {
/* 943 */       calcBenefitDTO.setEjc017(aa01.getAaa005());
/*     */     } else {
/* 945 */       calcBenefitDTO.setEjc017("");
/*     */     } 
/*     */     
/* 948 */     return calcBenefitDTO;
/*     */   }
/*     */   
/*     */   public int calcBenefitMonth(Long monthNum) throws AppException {
/* 952 */     int num = 0;
/* 953 */     if (monthNum.longValue() < 12L) {
/* 954 */       num = 0;
/*     */     } else {
/* 956 */       int temp = (monthNum.intValue() - 12) / 8;
/* 957 */       int residue = (monthNum.intValue() - 12) % 8;
/* 958 */       if (residue >= 4) {
/* 959 */         num = temp + 3;
/*     */       } else {
/* 961 */         num = temp + 2;
/*     */       } 
/*     */     } 
/* 964 */     return num;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/* 968 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/* 972 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */   
/*     */   public String checkaae013(Long aac001) {
/* 976 */     HBSession session = HBUtil.getHBSession();
/* 977 */     String aae013 = "";
/* 978 */     StringBuffer sb = new StringBuffer("from Ac01 a where a.aac001=:aac001");
/* 979 */     String hql = sb.toString();
/* 980 */     Query query = session.createQuery(hql);
/* 981 */     query.setLong("aac001", aac001.longValue());
/* 982 */     List<Ac01> list_ac01 = query.list();
/* 983 */     if (((Ac01)list_ac01.get(0)).getAae013() != null && !((Ac01)list_ac01.get(0)).getAae013().equals("")) {
/* 984 */       aae013 = ((Ac01)list_ac01.get(0)).getAae013();
/*     */     }
/* 986 */     return aae013;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\UnemploymentRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
