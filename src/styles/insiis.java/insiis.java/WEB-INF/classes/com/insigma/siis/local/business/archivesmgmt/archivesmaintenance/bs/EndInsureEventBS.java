/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CutInsureDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 183 */               if (ac25.getAaz289().longValue() == 2009L || ac25.getAaz289().equals("2009") || 
/* 184 */                 ac25.getAaz289().longValue() == 2010L || ac25.getAaz289().equals("2010") || 
/* 185 */                 ac25.getAaz289().longValue() == 2021L || ac25.getAaz289().equals("2021") || 
/* 186 */                 ac25.getAaz289().longValue() == 2022L || ac25.getAaz289().equals("2022")) {
/* 187 */                 glof = 1;
/*     */               }
/* 189 */               session.update(ac25);
/*     */             }
/*     */           
/*     */           }
/*     */         } 
/*     */       } else {
/*     */         
/* 196 */         int flag = 0;
/* 197 */         for (int n = 0; n < list2.size(); n++) {
/* 198 */           if (((Ac05)list2.get(n)).getAaz159().equals(((Ac05)this.ac05List.get(j)).getAaz159())) {
/* 199 */             flag = 1;
/*     */             break;
/*     */           } 
/*     */         } 
/* 203 */         if (flag == 0 && (
/* 204 */           (Ac05)this.ac05List.get(j)).getAaz159() != null) {
/* 205 */           list2.add(this.ac05List.get(j));
/* 206 */           Query query_ac20 = session.createQuery("from Ac20 a where a.aac031='1' and a.aaz159=:aaz159");
/* 207 */           query_ac20.setLong("aaz159", ((Ac05)this.ac05List.get(j)).getAaz159().longValue());
/* 208 */           List<Ac20> ac20Lst = query_ac20.list();
/* 209 */           if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 210 */             for (int i1 = 0; i1 < ac20Lst.size(); i1++) {
/* 211 */               Ac20 ac20 = ac20Lst.get(i1);
/*     */ 
/*     */               
/* 214 */               ac20.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 215 */               session.update(ac20);
/*     */               
/* 217 */               Ac20DTO ac20dto = new Ac20DTO();
/* 218 */               CopyEventBeanExtends.copy(ac20, ac20dto);
/* 219 */               ac20dto.setAac031("3");
/* 220 */               ac20dto.setEaz132("1");
/* 221 */               ac20dto.setAae031(((Ac05)this.ac05List.get(j)).getAae035());
/* 222 */               ac20dto.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 223 */               ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 224 */               ac20dto.setAae036(HBUtil.getSysdate());
/* 225 */               list_ac20.add(ac20dto);
/* 226 */               list.add(ac20dto);
/*     */             } 
/*     */           } else {
/*     */             
/* 230 */             Query query_ac20zd = session.createQuery("from Ac20 a where a.aac031='3' and a.aaz159=:aaz159");
/* 231 */             query_ac20zd.setLong("aaz159", ((Ac05)this.ac05List.get(j)).getAaz159().longValue());
/* 232 */             List<Ac20> ac20Lstzd = query_ac20zd.list();
/* 233 */             if (ac20Lstzd != null && !ac20Lstzd.isEmpty()) {
/* 234 */               for (int i1 = 0; i1 < ac20Lstzd.size(); i1++) {
/* 235 */                 Ac20 ac20 = ac20Lstzd.get(i1);
/* 236 */                 Ac20DTO ac20dto = new Ac20DTO();
/* 237 */                 CopyEventBeanExtends.copy(ac20, ac20dto);
/* 238 */                 list.add(ac20dto);
/*     */               } 
/*     */             }
/*     */           } 
/*     */           
/* 243 */           Query query_ac25 = session.createQuery("from Ac25 a where a.aac031='1' and a.aaz159=:aaz159");
/* 244 */           query_ac25.setLong("aaz159", ((Ac05)this.ac05List.get(j)).getAaz159().longValue());
/* 245 */           List<Ac25> ac25Lst = query_ac25.list();
/* 246 */           if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 247 */             for (int i1 = 0; i1 < ac25Lst.size(); i1++) {
/* 248 */               Ac25 ac25 = ac25Lst.get(i1);
/* 249 */               Ac20DTO ac20dto = new Ac20DTO();
/* 250 */               CopyEventBeanExtends.copy(ac25, ac20dto);
/* 251 */               list.add(ac20dto);
/* 252 */               Ea31 ea31 = new Ea31();
/* 253 */               CopyEventBeanExtends.copy(ac25, ea31);
/* 254 */               ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 255 */               ea31.setAae031(((Ac05)this.ac05List.get(i1)).getAae035());
/* 256 */               ea31.setAae002(syscal.getOpym());
/* 257 */               session.save(ea31);
/* 258 */               ac25.setAac031("3");
/* 259 */               ac25.setEaz132("2");
/* 260 */               ac25.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 261 */               ac25.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 262 */               ac25.setAae036(HBUtil.getSysdate());
/* 263 */               ac25.setAae002(syscal.getOpym());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 270 */               if (ac25.getAaz289().longValue() == 2009L || ac25.getAaz289().equals("2009") || 
/* 271 */                 ac25.getAaz289().longValue() == 2010L || ac25.getAaz289().equals("2010") || 
/* 272 */                 ac25.getAaz289().longValue() == 2021L || ac25.getAaz289().equals("2021") || 
/* 273 */                 ac25.getAaz289().longValue() == 2022L || ac25.getAaz289().equals("2022")) {
/* 274 */                 glof = 1;
/*     */               }
/* 276 */               session.update(ac25);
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
/* 289 */     OrgInsureChangeEventBS ocbs = new OrgInsureChangeEventBS();
/* 290 */     ocbs.clearmedaccount(list_ac20);
/*     */ 
/*     */     
/* 293 */     session.flush();
/*     */ 
/*     */     
/* 296 */     if (list_ac20 != null && !list_ac20.isEmpty()) {
/* 297 */       bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 298 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } else {
/* 300 */       bs.insuredRelationMaintain(list_ac02, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } 
/* 302 */     session.flush();
/*     */ 
/*     */     
/* 305 */     if (glof == 0) {
/* 306 */       Personmedaccounthandle(aaz002);
/*     */     }
/*     */ 
/*     */     
/* 310 */     for (int k = 0; k < list_ac02.size(); k++) {
/* 311 */       if (((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("10") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("11")) {
/* 312 */         ppbs.createElementInfo(((Ac02DTO)list_ac02.get(0)).getAac001(), ((Ac02DTO)list_ac02.get(k)).getAae140(), aaz002, Long.valueOf(DateUtil.addMonths(syscal.getOpym().intValue(), -1)));
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 319 */     int h = 0;
/* 320 */     for (int m = 0; m < list.size(); m++) {
/* 321 */       if (((Ac20DTO)list.get(m)).getAae140().substring(0, 1).equals("2")) {
/* 322 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 326 */     if (h == 1) {
/* 327 */       String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 328 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(((Ac20DTO)list.get(0)).getAac001());
/* 329 */       Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */ 
/*     */       
/*     */       try {
/* 333 */         if (((Ac05)this.ac05List.get(0)).getAae160().equals("70")) {
/* 334 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(((Ac20DTO)list.get(0)).getAac001()), "4", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/*     */           
/* 336 */           HBSession sess = HBUtil.getHBSession();
/* 337 */           Query queryKc51 = sess.createQuery("from Kc51 a where a.aae100='1' and a.aae140='25' and a.aac001=:aac001 and to_char(sysdate,'yyyymmdd')>=aae030 and (to_char(sysdate,'yyyymmdd')<=aae031 or aae031 is null)");
/* 338 */           queryKc51.setLong("aac001", ((Ac20DTO)list.get(0)).getAac001().longValue());
/* 339 */           List<Kc51> kc51List = queryKc51.list();
/* 340 */           if (kc51List.size() > 0) {
/* 341 */             ((Kc51)kc51List.get(0)).setAae031(Long.valueOf(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/* 342 */             ((Kc51)kc51List.get(0)).setAae013("鑱屼繚浜哄憳姝讳骸缁堟");
/* 343 */             ((Kc51)kc51List.get(0)).setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 344 */             ((Kc51)kc51List.get(0)).setAae036(HBUtil.getSysdate());
/* 345 */             sess.update(kc51List.get(0));
/* 346 */             sess.flush();
/*     */           } 
/*     */         } else {
/* 349 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(((Ac20DTO)list.get(0)).getAac001()), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/*     */         } 
/* 351 */       } catch (Exception e) {
/* 352 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 354 */       if (akc021 != null) {
/* 355 */         if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 356 */           Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 357 */           query_ac10.setLong("aac001", ((Ac20DTO)list.get(0)).getAac001().longValue());
/* 358 */           Ac10 ac10 = query_ac10.list().get(0);
/* 359 */           ac10.setAac156(akc021);
/* 360 */           session.update(ac10);
/* 361 */         } else if (dto_old.getAkc021() == null) {
/* 362 */           Ac10 ac10 = new Ac10();
/* 363 */           ac10.setAac155("AKC021");
/* 364 */           ac10.setAac156(akc021);
/* 365 */           ac10.setAac001(((Ac20DTO)list.get(0)).getAac001());
/* 366 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 367 */           session.save(ac10);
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
/* 384 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 385 */         "from Ac05 a where a.aaz308=:aaz308");
/* 386 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 387 */     List<Ac05> list = query_ac05.list();
/* 388 */     if (list != null && !list.isEmpty())
/* 389 */       this.ac05List.addAll(list); 
/* 390 */     Query query_ac24 = HBUtil.getHBSession().createQuery(
/* 391 */         "from Ac24 a where a.aaz308=:aaz308");
/* 392 */     query_ac24.setLong("aaz308", aaz308.longValue());
/* 393 */     List<Ac24> ac24list = query_ac24.list();
/* 394 */     this.ac24List.addAll(ac24list);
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
/* 413 */     HBSession sess = HBUtil.getHBSession();
/* 414 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 415 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 416 */     SysCal syscal = new SysCal();
/* 417 */     for (int i = 0; i < dto.getAb02List().size(); i++) {
/* 418 */       Long aaz159 = Long.valueOf(((Ab02DataDTO)dto.getAb02List().get(i)).getAaz159());
/* 419 */       Long aaz308 = null;
/* 420 */       eventDto.setAaz002(dto.getAaz002());
/* 421 */       eventDto.setAaz309("AC05");
/*     */       try {
/* 423 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 424 */       } catch (Exception e) {
/* 425 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 427 */       Ac05 ac05 = new Ac05();
/* 428 */       ac05.setAaz308(aaz308);
/* 429 */       ac05.setAac050(dto.getAac050());
/* 430 */       ac05.setAaz159(aaz159);
/* 431 */       if (((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("10") || ((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("11") || ((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("20") || ((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("21")) {
/* 432 */         ac05.setAae035(Long.valueOf(dto.getAae035()));
/*     */       } else {
/* 434 */         ac05.setAae035(syscal.getOpym());
/*     */       } 
/* 436 */       ac05.setAae160(dto.getAae160());
/* 437 */       ac05.setAae036(HBUtil.getSysdate());
/* 438 */       ac05.setAae011(name);
/* 439 */       sess.save(ac05);
/*     */ 
/*     */       
/* 442 */       Ac24 ac24_n = new Ac24();
/* 443 */       ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 444 */       ac24_n.setAaz308(aaz308);
/* 445 */       ac24_n.setEae001("AC02");
/* 446 */       ac24_n.setAae122("AAC008");
/* 447 */       ac24_n.setAae123(((Ab02DataDTO)dto.getAb02List().get(i)).getAac008());
/* 448 */       ac24_n.setAae124("4");
/* 449 */       ac24_n.setAae121("浜哄憳鍙備繚鐘舵€?);
/* 450 */       sess.save(ac24_n);
/* 451 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159");
/* 452 */       query_ac20.setLong("aaz159", aaz159.longValue());
/* 453 */       List<Ac20> ac20Lst = query_ac20.list();
/* 454 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 455 */         for (int k = 0; k < ac20Lst.size(); k++) {
/* 456 */           Ac24 ac24 = new Ac24();
/* 457 */           ac24.setAaz308(aaz308);
/* 458 */           ac24.setEae001("AC20");
/* 459 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 460 */           ac24.setAae122("AAC031");
/* 461 */           ac24.setAae123(((Ac20)ac20Lst.get(k)).getAac031());
/* 462 */           ac24.setAae124("3");
/* 463 */           ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 464 */           sess.save(ac24);
/*     */         } 
/*     */       }
/* 467 */       Query query_ac25 = sess.createQuery("from Ac25 a where a.aaz159=:aaz159");
/* 468 */       query_ac25.setLong("aaz159", aaz159.longValue());
/* 469 */       List<Ac25> ac25Lst = query_ac25.list();
/* 470 */       if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 471 */         for (int k = 0; k < ac25Lst.size(); k++) {
/* 472 */           Ac24 ac24 = new Ac24();
/* 473 */           ac24.setAaz308(aaz308);
/* 474 */           ac24.setEae001("AC25");
/* 475 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 476 */           ac24.setAae122("AAC031");
/* 477 */           ac24.setAae123(((Ac25)ac25Lst.get(k)).getAac031());
/* 478 */           ac24.setAae124("3");
/* 479 */           ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 480 */           sess.save(ac24);
/*     */         } 
/*     */       }
/*     */     } 
/* 484 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void Personmedaccounthandle(Long aaz002) throws AppException {
/* 490 */     HBSession session = HBUtil.getHBSession();
/* 491 */     SysCal syscal = new SysCal();
/* 492 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     try {
/* 494 */       CallableStatement proc = session.connection().prepareCall(
/* 495 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?)}");
/* 496 */       proc.setLong(1, aaz002.longValue());
/* 497 */       proc.setLong(2, syscal.getOpym().longValue());
/* 498 */       proc.setString(3, aae011);
/* 499 */       proc.registerOutParameter(4, 4);
/* 500 */       proc.registerOutParameter(5, 12);
/* 501 */       proc.execute();
/* 502 */       int return_ret = proc.getInt(4);
/* 503 */       String return_msg = proc.getString(5);
/* 504 */       proc.close();
/* 505 */       if (return_ret == -1) {
/* 506 */         throw new AppException(return_msg);
/*     */       }
/* 508 */     } catch (Exception e) {
/* 509 */       throw new AppException("璋冪敤鍖讳繚涓笎缁堟娓呴€€瀛樺偍杩囩▼寮傚父", e);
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
/* 521 */     Ac01 ac01 = (Ac01)HBUtil.getHBSession().load(Ac01.class, aac001);
/* 522 */     return ac01.getEac068();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\EndInsureEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
