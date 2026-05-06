/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac34DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac34;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PersonInfoAlterEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private PersonInfoAlterDTO PersonInfoAlterDTO;
/*     */   private List<Ac31> ac31Lst;
/*     */   private Ac30 ac30;
/*     */   
/*     */   public PersonInfoAlterDTO getPersonInfo(Long aac001) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     PersonInfoAlterDTO dto = new PersonInfoAlterDTO();
/*  46 */     Query query_ac01 = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/*  47 */     query_ac01.setLong("aac001", aac001.longValue());
/*  48 */     List<Ac01> ac01Lst = query_ac01.list();
/*  49 */     Ac01 ac01 = new Ac01();
/*  50 */     if (ac01Lst.size() > 0) {
/*  51 */       ac01 = ac01Lst.get(0);
/*     */     } else {
/*  53 */       throw new AppException("娌¤浜哄憳淇℃伅锛?);
/*     */     } 
/*  55 */     CopyIgnoreProperty.copy(ac01, dto);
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
/*  72 */     Query query_ac34 = sess
/*  73 */       .createQuery("from Ac34 a where a.aac001=:aac001 and a.aaz222=(select max(b.aaz222) from Ac34 b where b.aac001=:aac001)");
/*  74 */     query_ac34.setLong("aac001", aac001.longValue());
/*  75 */     List<Ac34> ac34Lst = query_ac34.list();
/*  76 */     Ac34 ac34 = new Ac34();
/*  77 */     if (ac34Lst.size() > 0) {
/*  78 */       ac34 = ac34Lst.get(0);
/*     */     }
/*  80 */     CopyIgnoreProperty.copy(ac34, dto);
/*     */     
/*  82 */     Query query_ac10 = sess
/*  83 */       .createQuery("from Ac10 a where a.aac001=:aac001");
/*  84 */     query_ac10.setLong("aac001", aac001.longValue());
/*  85 */     List<Ac10> ac10Lst = query_ac10.list();
/*  86 */     for (int i = 0; i < ac10Lst.size(); i++) {
/*  87 */       CopyEventBean.eventCopyToBasicFinally(dto, (
/*  88 */           (Ac10)ac10Lst.get(i)).getAac155(), ((Ac10)ac10Lst.get(i)).getAac156());
/*     */     }
/*     */     
/*  91 */     return dto;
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
/*     */   public void audit() throws AppException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     Ac01DTO ac01dto = new Ac01DTO();
/* 107 */     Long aac001 = this.ac30.getAac001();
/* 108 */     Long aaz308 = this.ac30.getAaz308();
/* 109 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 110 */     if (ac01 == null)
/* 111 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 112 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 113 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 114 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 115 */     sess.update(ac01);
/*     */     
/* 117 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 a where aac001=" + ac01.getAac001() + " and aae100='1' ").uniqueResult();
/* 118 */     if (hkc1 != null) {
/* 119 */       hkc1.setHkc070(ac01dto.getAac003());
/* 120 */       hkc1.setHkc071(ac01dto.getAae135());
/* 121 */       sess.update(hkc1);
/*     */     } 
/*     */     
/* 124 */     Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 a where aac001=" + ac01.getAac001() + " and aae100='1' ").uniqueResult();
/* 125 */     if (hk01 != null) {
/* 126 */       hk01.setHkc070(ac01dto.getAac003());
/* 127 */       hk01.setHkc071(ac01dto.getAae135());
/* 128 */       sess.update(hk01);
/*     */     } 
/*     */     
/* 131 */     Query query_ac34 = sess.createQuery("from Ac34 a where a.aac001=:aac001 and a.aaz222=(select max(b.aaz222) from Ac34 b where b.aac001=:aac001)");
/* 132 */     query_ac34.setLong("aac001", aac001.longValue());
/* 133 */     List<Ac34> ac34Lst = query_ac34.list();
/* 134 */     if (ac34Lst.size() > 0) {
/* 135 */       Ac34 ac34 = ac34Lst.get(0);
/* 136 */       Ac34DTO ac34dto = new Ac34DTO();
/* 137 */       CopyEventBeanExtends.copy(ac34, ac34dto);
/* 138 */       ac34dto = (Ac34DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac34dto, "aae122", "aae124");
/* 139 */       Ac34 ac34_new = new Ac34();
/* 140 */       ac34dto.setAaz222(Long.valueOf(HBUtil.getSequence("SQ_AAZ222")));
/* 141 */       CopyEventBeanExtends.copy(ac34dto, ac34_new);
/* 142 */       if (ac34_new.getAac001().longValue() != ac34.getAac001().longValue() || 
/* 143 */         !ac34_new.getAac054().equals(ac34.getAac054()) || 
/* 144 */         !ac34_new.getAaa154().equals(ac34.getAaa154()))
/*     */       {
/*     */         
/* 147 */         sess.save(ac34_new); } 
/*     */     } else {
/* 149 */       Ac34 ac34 = new Ac34();
/* 150 */       ac34 = (Ac34)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac34, "aae122", "aae124");
/* 151 */       ac34.setAaz222(Long.valueOf(HBUtil.getSequence("SQ_AAZ222")));
/* 152 */       ac34.setAac001(aac001);
/* 153 */       if (!ac34.getAaa154().equals("000")) {
/* 154 */         sess.save(ac34);
/*     */       }
/*     */     } 
/*     */     
/* 158 */     ArchivesPublicBS apbs = new ArchivesPublicBS();
/* 159 */     List<KeyAndValueDTO<String, String>> list = apbs.personnelSpecialProperty(aaz308);
/* 160 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 161 */     query_ac10.setLong("aac001", aac001.longValue());
/* 162 */     List<Ac10> list_ac10 = query_ac10.list();
/* 163 */     if (list != null && list.size() > 0) {
/* 164 */       for (int i = 0; i < list.size(); i++) {
/* 165 */         if (list_ac10 != null && list_ac10.size() > 0) {
/* 166 */           String aac155 = (String)((KeyAndValueDTO)list.get(i)).getKey();
/* 167 */           String aac156 = (String)((KeyAndValueDTO)list.get(i)).getValue();
/* 168 */           Ac10 ac10_old = new Ac10();
/* 169 */           int flag = 1;
/* 170 */           for (int j = 0; j < list_ac10.size(); j++) {
/* 171 */             if (aac155.equalsIgnoreCase(((Ac10)list_ac10.get(j)).getAac155())) {
/*     */ 
/*     */               
/* 174 */               ac10_old = list_ac10.get(j);
/* 175 */               flag = 2;
/*     */               break;
/*     */             } 
/*     */           } 
/* 179 */           if (flag == 2) {
/* 180 */             if (aac155.equalsIgnoreCase("EAC151") && (aac156.equalsIgnoreCase("") || aac156 == null)) {
/* 181 */               sess.delete(ac10_old);
/*     */             } else {
/* 183 */               ac10_old.setAac156(aac156);
/* 184 */               sess.update(ac10_old);
/*     */             }
/*     */           
/* 187 */           } else if (flag == 1 && 
/* 188 */             !aac156.equalsIgnoreCase("") && aac156 != null) {
/* 189 */             Ac10 ac10 = new Ac10();
/* 190 */             ac10.setAac155(aac155);
/* 191 */             ac10.setAac156(aac156);
/* 192 */             ac10.setAac001(aac001);
/* 193 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 194 */             sess.save(ac10);
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 199 */           Ac10 ac10 = new Ac10();
/* 200 */           ac10.setAac001(aac001);
/* 201 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 202 */           ac10.setAac155((String)((KeyAndValueDTO)list.get(i)).getKey());
/* 203 */           ac10.setAac156((String)((KeyAndValueDTO)list.get(i)).getValue());
/* 204 */           sess.save(ac10);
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
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 220 */     Query query_ac30 = HBUtil.getHBSession().createQuery(
/* 221 */         "from Ac30 a where a.aaz308=:aaz308");
/* 222 */     query_ac30.setLong("aaz308", aaz308.longValue());
/* 223 */     this.ac30 = (Ac30)query_ac30.uniqueResult();
/* 224 */     Query query_ac31 = HBUtil.getHBSession().createQuery(
/* 225 */         "from Ac31 a where a.aaz308=:aaz308");
/* 226 */     query_ac31.setLong("aaz308", aaz308.longValue());
/* 227 */     this.ac31Lst = query_ac31.list();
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
/*     */   public Object save(PersonInfoAlterDTO savedto) throws AppException {
/* 240 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 242 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 243 */     eventDto.setAaz002(savedto.getAaz002());
/* 244 */     eventDto.setAaz309("AC30");
/* 245 */     Long aaz308 = null;
/*     */     try {
/* 247 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 248 */     } catch (Exception e) {
/* 249 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 251 */     Long aaz308_final = aaz308;
/*     */     
/* 253 */     com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoAlterEventBS bs = new com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoAlterEventBS();
/* 254 */     PersonInfoAlterDTO dto = bs.getPersonInfo(this.PersonInfoAlterDTO.getAac001());
/*     */     
/* 256 */     boolean checked = false;
/* 257 */     if (dto.getEac077() != null || dto.getEac076() != null || dto.getEac078() != null) {
/* 258 */       if (dto.getEac077() != null && !dto.getEac077().equalsIgnoreCase(savedto.getEac077())) {
/* 259 */         checked = true;
/* 260 */       } else if (dto.getEac076() != null && !dto.getEac076().equalsIgnoreCase(savedto.getEac076())) {
/* 261 */         checked = true;
/* 262 */       } else if (dto.getEac078() != null && !dto.getEac078().equalsIgnoreCase(savedto.getEac078())) {
/* 263 */         checked = true;
/*     */       }
/*     */     
/*     */     }
/* 267 */     else if (!savedto.getEac077().equalsIgnoreCase("0") || !savedto.getEac076().equalsIgnoreCase("00") || !savedto.getEac078().equalsIgnoreCase("0")) {
/* 268 */       checked = true;
/*     */     } 
/*     */     
/* 271 */     if (checked) {
/*     */       String akc021;
/* 273 */       Date aae035 = DateUtil.compactStringToDate(savedto.getAae035().toString());
/*     */       try {
/* 275 */         akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(this.PersonInfoAlterDTO.getAac001()), "3", savedto.getEac076(), savedto.getEac078(), savedto.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 276 */       } catch (Exception e) {
/* 277 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 279 */       savedto.setAkc021(akc021);
/*     */     } 
/*     */ 
/*     */     
/* 283 */     savedto.setAaz308(aaz308);
/* 284 */     List<Ac31> list = null;
/*     */     try {
/* 286 */       list = CopyEventBeanExtends.sidelongToLongitudinals(true, dto, 
/* 287 */           savedto, Ac31.class, 
/* 288 */           (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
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
/*     */     }
/* 306 */     catch (Exception e) {
/* 307 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */     } 
/* 309 */     Ac30 ac30 = new Ac30();
/* 310 */     ac30.setAaz308(aaz308);
/* 311 */     ac30.setAac001(Long.valueOf(savedto.getAac001().longValue()));
/* 312 */     ac30.setAae035(Long.valueOf(savedto.getAae035().longValue()));
/* 313 */     ac30.setAae160(savedto.getAae160());
/* 314 */     sess.save(ac30);
/* 315 */     for (int i = 0; i < list.size(); i++) {
/* 316 */       Ac31 ac31 = list.get(i);
/* 317 */       if (ac31.getAaz205() != null)
/*     */       {
/*     */         
/* 320 */         sess.save(ac31); } 
/*     */     } 
/* 322 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonInfoAlterDTO getPersonInfoAlterDTO() {
/* 328 */     return this.PersonInfoAlterDTO;
/*     */   }
/*     */   
/*     */   public void setPersonInfoAlterDTO(PersonInfoAlterDTO personInfoAlterDTO) {
/* 332 */     this.PersonInfoAlterDTO = personInfoAlterDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\PersonInfoAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
