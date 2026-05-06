/*     */ package WEB.com.insigma.siis.local.business.xianshangylzy.xsryend;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureChangeEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.xianshangylzy.xsryend.Ab02DataDTO;
/*     */ import com.insigma.siis.local.business.xianshangylzy.xsryend.CutInsureDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EndInsureEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   private List<Ac24> ac24List;
/*     */   
/*     */   public EndInsureEventBS() {
/*  50 */     if (this.ac05List == null)
/*  51 */       this.ac05List = new ArrayList<Ac05>(); 
/*  52 */     if (this.ac24List == null)
/*  53 */       this.ac24List = new ArrayList<Ac24>(); 
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  57 */     HBSession session = HBUtil.getHBSession();
/*  58 */     SysCal syscal = new SysCal();
/*  59 */     int glof = 0;
/*  60 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/*  61 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/*  62 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  63 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*  64 */     List<Ac02DTO> list1 = new ArrayList<Ac02DTO>();
/*  65 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/*  66 */     for (int i = 0; i < this.ac05List.size(); i++) {
/*  67 */       if (((Ac05)this.ac05List.get(i)).getAaz159() != null) {
/*  68 */         if (list1 == null || list1.isEmpty()) {
/*  69 */           Query query_ac02 = session.createQuery("from Ac02 a where a.aac008='1' and a.aaz159=:aaz159");
/*  70 */           query_ac02.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/*  71 */           List<Ac02> ac02Lst = query_ac02.list();
/*  72 */           Ac02 ac02 = ac02Lst.get(0);
/*  73 */           Ac02DTO ac02dto = new Ac02DTO();
/*  74 */           CopyEventBeanExtends.copy(ac02, ac02dto);
/*  75 */           ac02dto.setAac008("4");
/*  76 */           ac02dto.setEaz132("1");
/*  77 */           ac02dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/*  78 */           ac02dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/*  79 */           ac02dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  80 */           ac02dto.setAae036(HBUtil.getSysdate());
/*  81 */           Ac02DTO ac02_new = new Ac02DTO();
/*  82 */           CopyEventBeanExtends.copy(ac02dto, ac02_new);
/*  83 */           if (((Ac05)this.ac05List.get(i)).getAac050().equals("06")) {
/*  84 */             ac02_new.setEac040("3");
/*  85 */           } else if (((Ac05)this.ac05List.get(i)).getAac050().equals("07")) {
/*  86 */             ac02_new.setEac040("2");
/*  87 */           } else if (((Ac05)this.ac05List.get(i)).getAac050().equals("34")) {
/*  88 */             ac02_new.setEac040("2");
/*     */           } 
/*  90 */           list_ac02.add(ac02_new);
/*  91 */           list1.add(ac02dto);
/*     */         } else {
/*  93 */           int flag = 0;
/*  94 */           for (int n = 0; n < list1.size(); n++) {
/*  95 */             if (((Ac02DTO)list1.get(n)).getAaz159().equals(((Ac05)this.ac05List.get(i)).getAaz159())) {
/*  96 */               flag = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 100 */           if (flag == 0) {
/* 101 */             Query query_ac02 = session.createQuery("from Ac02 a where a.aac008='1' and  a.aaz159=:aaz159");
/* 102 */             query_ac02.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/* 103 */             List<Ac02> ac02Lst = query_ac02.list();
/* 104 */             Ac02 ac02 = ac02Lst.get(0);
/* 105 */             Ac02DTO ac02dto = new Ac02DTO();
/* 106 */             CopyEventBeanExtends.copy(ac02, ac02dto);
/* 107 */             ac02dto.setAac008("4");
/* 108 */             ac02dto.setEaz132("1");
/* 109 */             ac02dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 110 */             ac02dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 111 */             ac02dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 112 */             ac02dto.setAae036(HBUtil.getSysdate());
/* 113 */             Ac02DTO ac02_new = new Ac02DTO();
/* 114 */             CopyEventBeanExtends.copy(ac02dto, ac02_new);
/* 115 */             if (((Ac05)this.ac05List.get(i)).getAac050().equals("06")) {
/* 116 */               ac02_new.setEac040("3");
/* 117 */             } else if (((Ac05)this.ac05List.get(i)).getAac050().equals("07")) {
/* 118 */               ac02_new.setEac040("2");
/* 119 */             } else if (((Ac05)this.ac05List.get(i)).getAac050().equals("34")) {
/* 120 */               ac02_new.setEac040("2");
/*     */             } 
/* 122 */             list_ac02.add(ac02_new);
/* 123 */             list1.add(ac02dto);
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/* 128 */     List<Ac05> list2 = new ArrayList<Ac05>();
/* 129 */     for (int j = 0; j < this.ac05List.size(); j++) {
/* 130 */       if (list2 == null || list2.isEmpty()) {
/* 131 */         if (((Ac05)this.ac05List.get(j)).getAaz159() != null) {
/* 132 */           list2.add(this.ac05List.get(j));
/* 133 */           Query query_ac20 = session.createQuery("from Ac20 a where a.aac031='1' and a.aaz159=:aaz159");
/* 134 */           query_ac20.setLong("aaz159", ((Ac05)this.ac05List.get(j)).getAaz159().longValue());
/* 135 */           List<Ac20> ac20Lst = query_ac20.list();
/* 136 */           if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 137 */             for (int n = 0; n < ac20Lst.size(); n++) {
/* 138 */               Ac20 ac20 = ac20Lst.get(n);
/*     */ 
/*     */               
/* 141 */               ac20.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 142 */               session.update(ac20);
/*     */               
/* 144 */               Ac20DTO ac20dto = new Ac20DTO();
/* 145 */               CopyEventBeanExtends.copy(ac20, ac20dto);
/* 146 */               ac20dto.setAac031("3");
/* 147 */               ac20dto.setEaz132("1");
/* 148 */               ac20dto.setAae031(((Ac05)this.ac05List.get(j)).getAae035());
/* 149 */               ac20dto.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 150 */               ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 151 */               ac20dto.setAae036(HBUtil.getSysdate());
/* 152 */               list_ac20.add(ac20dto);
/* 153 */               list.add(ac20dto);
/*     */             } 
/*     */           }
/* 156 */           Query query_ac25 = session.createQuery("from Ac25 a where a.aac031='1' and a.aaz159=:aaz159");
/* 157 */           query_ac25.setLong("aaz159", ((Ac05)this.ac05List.get(j)).getAaz159().longValue());
/* 158 */           List<Ac25> ac25Lst = query_ac25.list();
/* 159 */           if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 160 */             for (int n = 0; n < ac25Lst.size(); n++) {
/* 161 */               Ac25 ac25 = ac25Lst.get(n);
/* 162 */               Ac20DTO ac20dto = new Ac20DTO();
/* 163 */               CopyEventBeanExtends.copy(ac25, ac20dto);
/* 164 */               list.add(ac20dto);
/* 165 */               Ea31 ea31 = new Ea31();
/* 166 */               CopyEventBeanExtends.copy(ac25, ea31);
/* 167 */               ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 168 */               ea31.setAae031(((Ac05)this.ac05List.get(n)).getAae035());
/* 169 */               ea31.setAae002(syscal.getOpym());
/* 170 */               session.save(ea31);
/* 171 */               ac25.setAac031("3");
/* 172 */               ac25.setEaz132("2");
/* 173 */               ac25.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 174 */               ac25.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 175 */               ac25.setAae036(HBUtil.getSysdate());
/* 176 */               ac25.setAae002(syscal.getOpym());
/* 177 */               if (ac25.getAae140().equalsIgnoreCase("20")) {
/* 178 */                 glof = 1;
/*     */               }
/* 180 */               session.update(ac25);
/*     */             }
/*     */           
/*     */           }
/*     */         } 
/*     */       } else {
/*     */         
/* 187 */         int flag = 0;
/* 188 */         for (int n = 0; n < list2.size(); n++) {
/* 189 */           if (((Ac05)list2.get(n)).getAaz159().equals(((Ac05)this.ac05List.get(j)).getAaz159())) {
/* 190 */             flag = 1;
/*     */             break;
/*     */           } 
/*     */         } 
/* 194 */         if (flag == 0 && (
/* 195 */           (Ac05)this.ac05List.get(j)).getAaz159() != null) {
/* 196 */           list2.add(this.ac05List.get(j));
/* 197 */           Query query_ac20 = session.createQuery("from Ac20 a where a.aac031='1' and a.aaz159=:aaz159");
/* 198 */           query_ac20.setLong("aaz159", ((Ac05)this.ac05List.get(j)).getAaz159().longValue());
/* 199 */           List<Ac20> ac20Lst = query_ac20.list();
/* 200 */           if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 201 */             for (int i1 = 0; i1 < ac20Lst.size(); i1++) {
/* 202 */               Ac20 ac20 = ac20Lst.get(i1);
/*     */ 
/*     */               
/* 205 */               ac20.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 206 */               session.update(ac20);
/*     */               
/* 208 */               Ac20DTO ac20dto = new Ac20DTO();
/* 209 */               CopyEventBeanExtends.copy(ac20, ac20dto);
/* 210 */               ac20dto.setAac031("3");
/* 211 */               ac20dto.setEaz132("1");
/* 212 */               ac20dto.setAae031(((Ac05)this.ac05List.get(j)).getAae035());
/* 213 */               ac20dto.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 214 */               ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 215 */               ac20dto.setAae036(HBUtil.getSysdate());
/* 216 */               list_ac20.add(ac20dto);
/* 217 */               list.add(ac20dto);
/*     */             } 
/*     */           } else {
/*     */             
/* 221 */             Query query_ac20zd = session.createQuery("from Ac20 a where a.aac031='3' and a.aaz159=:aaz159");
/* 222 */             query_ac20zd.setLong("aaz159", ((Ac05)this.ac05List.get(j)).getAaz159().longValue());
/* 223 */             List<Ac20> ac20Lstzd = query_ac20zd.list();
/* 224 */             if (ac20Lstzd != null && !ac20Lstzd.isEmpty()) {
/* 225 */               for (int i1 = 0; i1 < ac20Lstzd.size(); i1++) {
/* 226 */                 Ac20 ac20 = ac20Lstzd.get(i1);
/* 227 */                 Ac20DTO ac20dto = new Ac20DTO();
/* 228 */                 CopyEventBeanExtends.copy(ac20, ac20dto);
/* 229 */                 list.add(ac20dto);
/*     */               } 
/*     */             }
/*     */           } 
/*     */           
/* 234 */           Query query_ac25 = session.createQuery("from Ac25 a where a.aac031='1' and a.aaz159=:aaz159");
/* 235 */           query_ac25.setLong("aaz159", ((Ac05)this.ac05List.get(j)).getAaz159().longValue());
/* 236 */           List<Ac25> ac25Lst = query_ac25.list();
/* 237 */           if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 238 */             for (int i1 = 0; i1 < ac25Lst.size(); i1++) {
/* 239 */               Ac25 ac25 = ac25Lst.get(i1);
/* 240 */               Ac20DTO ac20dto = new Ac20DTO();
/* 241 */               CopyEventBeanExtends.copy(ac25, ac20dto);
/* 242 */               list.add(ac20dto);
/* 243 */               Ea31 ea31 = new Ea31();
/* 244 */               CopyEventBeanExtends.copy(ac25, ea31);
/* 245 */               ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 246 */               ea31.setAae031(((Ac05)this.ac05List.get(i1)).getAae035());
/* 247 */               ea31.setAae002(syscal.getOpym());
/* 248 */               session.save(ea31);
/* 249 */               ac25.setAac031("3");
/* 250 */               ac25.setEaz132("2");
/* 251 */               ac25.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 252 */               ac25.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 253 */               ac25.setAae036(HBUtil.getSysdate());
/* 254 */               ac25.setAae002(syscal.getOpym());
/* 255 */               if (ac25.getAae140().equalsIgnoreCase("20")) {
/* 256 */                 glof = 1;
/*     */               }
/* 258 */               session.update(ac25);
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
/* 271 */     OrgInsureChangeEventBS ocbs = new OrgInsureChangeEventBS();
/* 272 */     ocbs.clearmedaccount(list_ac20);
/*     */ 
/*     */     
/* 275 */     session.flush();
/*     */ 
/*     */     
/* 278 */     if (list_ac20 != null && !list_ac20.isEmpty()) {
/* 279 */       bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 280 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } else {
/* 282 */       bs.insuredRelationMaintain(list_ac02, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } 
/* 284 */     session.flush();
/*     */ 
/*     */     
/* 287 */     if (glof == 0) {
/* 288 */       Personmedaccounthandle(aaz002);
/*     */     }
/*     */ 
/*     */     
/* 292 */     for (int k = 0; k < list_ac02.size(); k++) {
/* 293 */       if (((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("10") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("11")) {
/* 294 */         ppbs.createElementInfo(((Ac02DTO)list_ac02.get(0)).getAac001(), ((Ac02DTO)list_ac02.get(k)).getAae140(), aaz002, Long.valueOf(DateUtil.addMonths(syscal.getOpym().intValue(), -1)));
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 301 */     int h = 0;
/* 302 */     for (int m = 0; m < list.size(); m++) {
/* 303 */       if (((Ac20DTO)list.get(m)).getAae140().substring(0, 1).equals("2")) {
/* 304 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 308 */     if (h == 1) {
/* 309 */       String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 310 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(((Ac20DTO)list.get(0)).getAac001());
/* 311 */       Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */ 
/*     */       
/*     */       try {
/* 315 */         if (((Ac05)this.ac05List.get(0)).getAae160().equals("70")) {
/* 316 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(((Ac20DTO)list.get(0)).getAac001()), "4", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/*     */           
/* 318 */           HBSession sess = HBUtil.getHBSession();
/* 319 */           Query queryKc51 = sess.createQuery("from Kc51 a where a.aae100='1' and a.aae140='25' and a.aac001=:aac001 and to_char(sysdate,'yyyymmdd')>=aae030 and (to_char(sysdate,'yyyymmdd')<=aae031 or aae031 is null)");
/* 320 */           queryKc51.setLong("aac001", ((Ac20DTO)list.get(0)).getAac001().longValue());
/* 321 */           List<Kc51> kc51List = queryKc51.list();
/* 322 */           if (kc51List.size() > 0) {
/* 323 */             ((Kc51)kc51List.get(0)).setAae031(Long.valueOf(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/* 324 */             ((Kc51)kc51List.get(0)).setAae013("鑱屼繚浜哄憳姝讳骸缁堟");
/* 325 */             ((Kc51)kc51List.get(0)).setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 326 */             ((Kc51)kc51List.get(0)).setAae036(HBUtil.getSysdate());
/* 327 */             sess.update(kc51List.get(0));
/* 328 */             sess.flush();
/*     */           } 
/*     */         } else {
/* 331 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(((Ac20DTO)list.get(0)).getAac001()), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/*     */         } 
/* 333 */       } catch (Exception e) {
/* 334 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 336 */       if (akc021 != null) {
/* 337 */         if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 338 */           Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 339 */           query_ac10.setLong("aac001", ((Ac20DTO)list.get(0)).getAac001().longValue());
/* 340 */           Ac10 ac10 = query_ac10.list().get(0);
/* 341 */           ac10.setAac156(akc021);
/* 342 */           session.update(ac10);
/* 343 */         } else if (dto_old.getAkc021() == null) {
/* 344 */           Ac10 ac10 = new Ac10();
/* 345 */           ac10.setAac155("AKC021");
/* 346 */           ac10.setAac156(akc021);
/* 347 */           ac10.setAac001(((Ac20DTO)list.get(0)).getAac001());
/* 348 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 349 */           session.save(ac10);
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
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 366 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 367 */         "from Ac05 a where a.aaz308=:aaz308");
/* 368 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 369 */     List<Ac05> list = query_ac05.list();
/* 370 */     if (list != null && !list.isEmpty())
/* 371 */       this.ac05List.addAll(list); 
/* 372 */     Query query_ac24 = HBUtil.getHBSession().createQuery(
/* 373 */         "from Ac24 a where a.aaz308=:aaz308");
/* 374 */     query_ac24.setLong("aaz308", aaz308.longValue());
/* 375 */     List<Ac24> ac24list = query_ac24.list();
/* 376 */     this.ac24List.addAll(ac24list);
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
/*     */   public Object save(CutInsureDTO dto) throws AppException {
/* 395 */     HBSession sess = HBUtil.getHBSession();
/* 396 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 397 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 398 */     SysCal syscal = new SysCal();
/* 399 */     for (int i = 0; i < dto.getAb02List().size(); i++) {
/* 400 */       Long aaz159 = Long.valueOf(((Ab02DataDTO)dto.getAb02List().get(i)).getAaz159());
/* 401 */       Long aaz308 = null;
/* 402 */       eventDto.setAaz002(dto.getAaz002());
/* 403 */       eventDto.setAaz309("AC05");
/*     */       try {
/* 405 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 406 */       } catch (Exception e) {
/* 407 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 409 */       Ac05 ac05 = new Ac05();
/* 410 */       ac05.setAaz308(aaz308);
/* 411 */       ac05.setAac050(dto.getAac050());
/* 412 */       ac05.setAaz159(aaz159);
/* 413 */       if (((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("10") || ((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("11")) {
/* 414 */         ac05.setAae035(Long.valueOf(dto.getAae035()));
/*     */       } else {
/* 416 */         ac05.setAae035(syscal.getOpym());
/*     */       } 
/* 418 */       ac05.setAae160(dto.getAae160());
/* 419 */       ac05.setAae036(HBUtil.getSysdate());
/* 420 */       ac05.setAae011(name);
/* 421 */       sess.save(ac05);
/*     */ 
/*     */       
/* 424 */       Ac24 ac24_n = new Ac24();
/* 425 */       ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 426 */       ac24_n.setAaz308(aaz308);
/* 427 */       ac24_n.setEae001("AC02");
/* 428 */       ac24_n.setAae122("AAC008");
/* 429 */       ac24_n.setAae123(((Ab02DataDTO)dto.getAb02List().get(i)).getAac008());
/* 430 */       ac24_n.setAae124("4");
/* 431 */       ac24_n.setAae121("浜哄憳鍙備繚鐘舵€?);
/* 432 */       sess.save(ac24_n);
/* 433 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159");
/* 434 */       query_ac20.setLong("aaz159", aaz159.longValue());
/* 435 */       List<Ac20> ac20Lst = query_ac20.list();
/* 436 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 437 */         for (int k = 0; k < ac20Lst.size(); k++) {
/* 438 */           Ac24 ac24 = new Ac24();
/* 439 */           ac24.setAaz308(aaz308);
/* 440 */           ac24.setEae001("AC20");
/* 441 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 442 */           ac24.setAae122("AAC031");
/* 443 */           ac24.setAae123(((Ac20)ac20Lst.get(k)).getAac031());
/* 444 */           ac24.setAae124("3");
/* 445 */           ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 446 */           sess.save(ac24);
/*     */         } 
/*     */       }
/* 449 */       Query query_ac25 = sess.createQuery("from Ac25 a where a.aaz159=:aaz159");
/* 450 */       query_ac25.setLong("aaz159", aaz159.longValue());
/* 451 */       List<Ac25> ac25Lst = query_ac25.list();
/* 452 */       if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 453 */         for (int k = 0; k < ac25Lst.size(); k++) {
/* 454 */           Ac24 ac24 = new Ac24();
/* 455 */           ac24.setAaz308(aaz308);
/* 456 */           ac24.setEae001("AC25");
/* 457 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 458 */           ac24.setAae122("AAC031");
/* 459 */           ac24.setAae123(((Ac25)ac25Lst.get(k)).getAac031());
/* 460 */           ac24.setAae124("3");
/* 461 */           ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 462 */           sess.save(ac24);
/*     */         } 
/*     */       }
/*     */     } 
/* 466 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void Personmedaccounthandle(Long aaz002) throws AppException {
/* 472 */     HBSession session = HBUtil.getHBSession();
/* 473 */     SysCal syscal = new SysCal();
/* 474 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     try {
/* 476 */       CallableStatement proc = session.connection().prepareCall(
/* 477 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?)}");
/* 478 */       proc.setLong(1, aaz002.longValue());
/* 479 */       proc.setLong(2, syscal.getOpym().longValue());
/* 480 */       proc.setString(3, aae011);
/* 481 */       proc.registerOutParameter(4, 4);
/* 482 */       proc.registerOutParameter(5, 12);
/* 483 */       proc.execute();
/* 484 */       int return_ret = proc.getInt(4);
/* 485 */       String return_msg = proc.getString(5);
/* 486 */       proc.close();
/* 487 */       if (return_ret == -1) {
/* 488 */         throw new AppException(return_msg);
/*     */       }
/* 490 */     } catch (Exception e) {
/* 491 */       throw new AppException("璋冪敤鍖讳繚涓笎缁堟娓呴€€瀛樺偍杩囩▼寮傚父", e);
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
/*     */   public String getJBInfo(Long aac001) throws AppException {
/* 503 */     Ac01 ac01 = (Ac01)HBUtil.getHBSession().load(Ac01.class, aac001);
/* 504 */     return ac01.getEac068();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\xianshangylzy\xsryend\EndInsureEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
