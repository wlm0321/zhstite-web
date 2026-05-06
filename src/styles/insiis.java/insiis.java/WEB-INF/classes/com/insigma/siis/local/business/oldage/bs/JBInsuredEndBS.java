/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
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
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbinsuredend.JBInsuredEndDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class JBInsuredEndBS
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   private List<Ac24> ac24List;
/*     */   
/*     */   public JBInsuredEndBS() {
/*  50 */     if (this.ac05List == null)
/*  51 */       this.ac05List = new ArrayList<Ac05>(); 
/*  52 */     if (this.ac24List == null) {
/*  53 */       this.ac24List = new ArrayList<Ac24>();
/*     */     }
/*     */   }
/*     */   
/*     */   public List<Ac02DTO> findInsureInfo(Long aac001) throws AppException {
/*  58 */     StringBuffer sql = new StringBuffer();
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     sql
/*  61 */       .append("select distinct a.* from Ac02 a where  a.aac008='1' and a.aae140 in('12','17') and a.aac001=" + 
/*  62 */         aac001 + " order by a.aae140");
/*  63 */     CommonQueryBS query = new CommonQueryBS();
/*  64 */     query.setConnection(sess.connection());
/*  65 */     query.setQuerySQL(sql.toString());
/*  66 */     Vector<?> vector = query.query();
/*  67 */     Iterator<?> iterator = vector.iterator();
/*  68 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/*  69 */     if (iterator.hasNext()) {
/*  70 */       while (iterator.hasNext()) {
/*  71 */         HashMap tmp = (HashMap)iterator.next();
/*  72 */         Ac02DTO dto = new Ac02DTO();
/*  73 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  74 */         list.add(dto);
/*     */       } 
/*     */     } else {
/*  77 */       throw new AppException("娌℃湁姝ｅ父灞呬繚鐨勯櫓绉嶏紒");
/*     */     } 
/*  79 */     return list;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  83 */     HBSession session = HBUtil.getHBSession();
/*  84 */     SysCal syscal = new SysCal();
/*  85 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  86 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/*  87 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/*  88 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  89 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*  90 */     List<Ac02DTO> list1 = new ArrayList<Ac02DTO>();
/*  91 */     List<Ac20DTO> list = new ArrayList<Ac20DTO>();
/*  92 */     for (int i = 0; i < this.ac05List.size(); i++) {
/*  93 */       if (((Ac05)this.ac05List.get(i)).getAaz159() != null) {
/*  94 */         if (list1 == null || list1.isEmpty()) {
/*  95 */           Query query_ac02 = session.createQuery("from Ac02 a where a.aac008='1' and a.aaz159=:aaz159");
/*  96 */           query_ac02.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/*  97 */           List<Ac02> ac02Lst = query_ac02.list();
/*  98 */           Ac02 ac02 = ac02Lst.get(0);
/*  99 */           Ac02DTO ac02dto = new Ac02DTO();
/* 100 */           CopyEventBeanExtends.copy(ac02, ac02dto);
/* 101 */           ac02dto.setAac008("4");
/* 102 */           ac02dto.setEaz132("1");
/* 103 */           ac02dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 104 */           ac02dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 105 */           ac02dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 106 */           ac02dto.setAae036(HBUtil.getSysdate());
/* 107 */           Ac02DTO ac02_new = new Ac02DTO();
/* 108 */           CopyEventBeanExtends.copy(ac02dto, ac02_new);
/* 109 */           if (((Ac05)this.ac05List.get(i)).getAac050().equals("06")) {
/* 110 */             ac02_new.setEac040("3");
/* 111 */           } else if (((Ac05)this.ac05List.get(i)).getAac050().equals("07")) {
/* 112 */             ac02_new.setEac040("2");
/*     */           } 
/* 114 */           list_ac02.add(ac02_new);
/* 115 */           list1.add(ac02dto);
/*     */         } else {
/* 117 */           int flag = 0;
/* 118 */           for (int n = 0; n < list1.size(); n++) {
/* 119 */             if (((Ac02DTO)list1.get(n)).getAaz159().equals(((Ac05)this.ac05List.get(i)).getAaz159())) {
/* 120 */               flag = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 124 */           if (flag == 0) {
/* 125 */             Query query_ac02 = session.createQuery("from Ac02 a where a.aac008='1' and  a.aaz159=:aaz159");
/* 126 */             query_ac02.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/* 127 */             List<Ac02> ac02Lst = query_ac02.list();
/* 128 */             Ac02 ac02 = ac02Lst.get(0);
/* 129 */             Ac02DTO ac02dto = new Ac02DTO();
/* 130 */             CopyEventBeanExtends.copy(ac02, ac02dto);
/* 131 */             ac02dto.setAac008("4");
/* 132 */             ac02dto.setEaz132("1");
/* 133 */             ac02dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 134 */             ac02dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 135 */             ac02dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 136 */             ac02dto.setAae036(HBUtil.getSysdate());
/* 137 */             Ac02DTO ac02_new = new Ac02DTO();
/* 138 */             CopyEventBeanExtends.copy(ac02dto, ac02_new);
/* 139 */             if (((Ac05)this.ac05List.get(i)).getAac050().equals("06")) {
/* 140 */               ac02_new.setEac040("3");
/* 141 */             } else if (((Ac05)this.ac05List.get(i)).getAac050().equals("07")) {
/* 142 */               ac02_new.setEac040("2");
/*     */             } 
/* 144 */             list_ac02.add(ac02_new);
/* 145 */             list1.add(ac02dto);
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/* 150 */     List<Ac05> list2 = new ArrayList<Ac05>();
/* 151 */     for (int j = 0; j < this.ac05List.size(); j++) {
/* 152 */       if (list2 == null || list2.isEmpty()) {
/* 153 */         if (((Ac05)this.ac05List.get(j)).getAaz159() != null) {
/* 154 */           list2.add(this.ac05List.get(j));
/* 155 */           Query query_ac20 = session.createQuery("from Ac20 a where a.aac031='1' and a.aaz159=:aaz159");
/* 156 */           query_ac20.setLong("aaz159", ((Ac05)this.ac05List.get(j)).getAaz159().longValue());
/* 157 */           List<Ac20> ac20Lst = query_ac20.list();
/* 158 */           if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 159 */             for (int n = 0; n < ac20Lst.size(); n++) {
/* 160 */               Ac20 ac20 = ac20Lst.get(n);
/* 161 */               Ac20DTO ac20dto = new Ac20DTO();
/* 162 */               CopyEventBeanExtends.copy(ac20, ac20dto);
/* 163 */               ac20dto.setAac031("3");
/* 164 */               ac20dto.setEaz132("1");
/* 165 */               ac20dto.setAae031(((Ac05)this.ac05List.get(j)).getAae035());
/* 166 */               ac20dto.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 167 */               ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 168 */               ac20dto.setAae036(HBUtil.getSysdate());
/* 169 */               list_ac20.add(ac20dto);
/* 170 */               list.add(ac20dto);
/*     */             } 
/*     */           }
/* 173 */           Query query_ac25 = session.createQuery("from Ac25 a where a.aac031='1' and a.aaz159=:aaz159");
/* 174 */           query_ac25.setLong("aaz159", ((Ac05)this.ac05List.get(j)).getAaz159().longValue());
/* 175 */           List<Ac25> ac25Lst = query_ac25.list();
/* 176 */           if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 177 */             for (int n = 0; n < ac25Lst.size(); n++) {
/* 178 */               Ac25 ac25 = ac25Lst.get(n);
/* 179 */               Ea31 ea31 = new Ea31();
/* 180 */               CopyEventBeanExtends.copy(ac25, ea31);
/* 181 */               ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 182 */               ea31.setAae031(((Ac05)this.ac05List.get(n)).getAae035());
/* 183 */               ea31.setAae002(syscal.getOpym());
/* 184 */               session.save(ea31);
/* 185 */               ac25.setAac031("3");
/* 186 */               ac25.setEaz132("2");
/* 187 */               ac25.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 188 */               ac25.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 189 */               ac25.setAae036(HBUtil.getSysdate());
/* 190 */               ac25.setAae002(syscal.getOpym());
/* 191 */               session.update(ac25);
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } else {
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
/* 212 */               Ac20DTO ac20dto = new Ac20DTO();
/* 213 */               CopyEventBeanExtends.copy(ac20, ac20dto);
/* 214 */               ac20dto.setAac031("3");
/* 215 */               ac20dto.setEaz132("1");
/* 216 */               ac20dto.setAae031(((Ac05)this.ac05List.get(j)).getAae035());
/* 217 */               ac20dto.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 218 */               ac20dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 219 */               ac20dto.setAae036(HBUtil.getSysdate());
/* 220 */               list_ac20.add(ac20dto);
/* 221 */               list.add(ac20dto);
/*     */             } 
/*     */           }
/* 224 */           Query query_ac25 = session.createQuery("from Ac25 a where a.aac031='1' and a.aaz159=:aaz159");
/* 225 */           query_ac25.setLong("aaz159", ((Ac05)this.ac05List.get(j)).getAaz159().longValue());
/* 226 */           List<Ac25> ac25Lst = query_ac25.list();
/* 227 */           if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 228 */             for (int i1 = 0; i1 < ac25Lst.size(); i1++) {
/* 229 */               Ac25 ac25 = ac25Lst.get(i1);
/* 230 */               Ea31 ea31 = new Ea31();
/* 231 */               CopyEventBeanExtends.copy(ac25, ea31);
/* 232 */               ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 233 */               ea31.setAae031(((Ac05)this.ac05List.get(i1)).getAae035());
/* 234 */               ea31.setAae002(syscal.getOpym());
/* 235 */               session.save(ea31);
/* 236 */               ac25.setAac031("3");
/* 237 */               ac25.setEaz132("2");
/* 238 */               ac25.setAaz308(((Ac05)this.ac05List.get(j)).getAaz308());
/* 239 */               ac25.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 240 */               ac25.setAae036(HBUtil.getSysdate());
/* 241 */               ac25.setAae002(syscal.getOpym());
/* 242 */               session.update(ac25);
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 252 */     OrgInsureChangeEventBS ocbs = new OrgInsureChangeEventBS();
/* 253 */     ocbs.clearmedaccount(list_ac20);
/*     */ 
/*     */     
/* 256 */     session.flush();
/*     */ 
/*     */     
/* 259 */     if (list_ac20 != null && !list_ac20.isEmpty()) {
/* 260 */       bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 261 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } else {
/* 263 */       bs.insuredRelationMaintain(list_ac02, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } 
/* 265 */     session.flush();
/*     */ 
/*     */     
/* 268 */     Personmedaccounthandle(aaz002);
/*     */ 
/*     */     
/* 271 */     for (int k = 0; k < list_ac02.size(); k++) {
/* 272 */       if (((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("10") || ((Ac02DTO)list_ac02.get(k)).getAae140().equalsIgnoreCase("11")) {
/* 273 */         ppbs.createElementInfo(((Ac02DTO)list_ac02.get(0)).getAac001(), ((Ac02DTO)list_ac02.get(k)).getAae140(), aaz002, Long.valueOf(DateUtil.addMonths(syscal.getOpym().intValue(), -1)));
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 280 */     int h = 0;
/* 281 */     for (int m = 0; m < list_ac20.size(); m++) {
/* 282 */       if (((Ac20DTO)list_ac20.get(m)).getAae140().substring(0, 1).equals("2")) {
/* 283 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 287 */     if (h == 1) {
/* 288 */       String akc021; ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 289 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(((Ac20DTO)list_ac20.get(0)).getAac001());
/* 290 */       Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*     */ 
/*     */       
/*     */       try {
/* 294 */         if (((Ac05)this.ac05List.get(0)).getAae160().equals("70")) {
/* 295 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(((Ac20DTO)list_ac20.get(0)).getAac001()), "4", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/*     */         } else {
/* 297 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(((Ac20DTO)list_ac20.get(0)).getAac001()), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/*     */         } 
/* 299 */       } catch (Exception e) {
/* 300 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/* 302 */       if (akc021 != null) {
/* 303 */         if (dto_old.getAkc021() != null && !dto_old.getAkc021().equals("akc021")) {
/* 304 */           Query query_ac10 = session.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 305 */           query_ac10.setLong("aac001", ((Ac20DTO)list_ac20.get(0)).getAac001().longValue());
/* 306 */           Ac10 ac10 = query_ac10.list().get(0);
/* 307 */           ac10.setAac156(akc021);
/* 308 */           session.update(ac10);
/* 309 */         } else if (dto_old.getAkc021() == null) {
/* 310 */           Ac10 ac10 = new Ac10();
/* 311 */           ac10.setAac155("AKC021");
/* 312 */           ac10.setAac156(akc021);
/* 313 */           ac10.setAac001(((Ac20DTO)list_ac20.get(0)).getAac001());
/* 314 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 315 */           session.save(ac10);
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
/* 332 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 333 */         "from Ac05 a where a.aaz308=:aaz308");
/* 334 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 335 */     List<Ac05> list = query_ac05.list();
/* 336 */     if (list != null && !list.isEmpty())
/* 337 */       this.ac05List.addAll(list); 
/* 338 */     Query query_ac24 = HBUtil.getHBSession().createQuery(
/* 339 */         "from Ac24 a where a.aaz308=:aaz308");
/* 340 */     query_ac24.setLong("aaz308", aaz308.longValue());
/* 341 */     List<Ac24> ac24list = query_ac24.list();
/* 342 */     this.ac24List.addAll(ac24list);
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
/*     */   public Object save(JBInsuredEndDTO dto) throws AppException {
/* 361 */     HBSession sess = HBUtil.getHBSession();
/* 362 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 363 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 364 */     SysCal syscal = new SysCal();
/* 365 */     for (int i = 0; i < dto.getAb02List().size(); i++) {
/* 366 */       Long aaz159 = Long.valueOf(((Ab02DataDTO)dto.getAb02List().get(i)).getAaz159());
/* 367 */       Long aaz308 = null;
/* 368 */       eventDto.setAaz002(dto.getAaz002());
/* 369 */       eventDto.setAaz309("AC05");
/*     */       try {
/* 371 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 372 */       } catch (Exception e) {
/* 373 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 375 */       Ac05 ac05 = new Ac05();
/* 376 */       ac05.setAaz308(aaz308);
/* 377 */       ac05.setAac050(dto.getAac050());
/* 378 */       ac05.setAaz159(aaz159);
/* 379 */       if (((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("10") || ((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("11")) {
/* 380 */         ac05.setAae035(Long.valueOf(dto.getAae035()));
/*     */       } else {
/* 382 */         ac05.setAae035(syscal.getOpym());
/*     */       } 
/* 384 */       ac05.setAae160(dto.getAae160());
/* 385 */       ac05.setAae036(HBUtil.getSysdate());
/* 386 */       ac05.setAae011(name);
/* 387 */       sess.save(ac05);
/*     */ 
/*     */       
/* 390 */       Ac24 ac24_n = new Ac24();
/* 391 */       ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 392 */       ac24_n.setAaz308(aaz308);
/* 393 */       ac24_n.setEae001("AC02");
/* 394 */       ac24_n.setAae122("AAC008");
/* 395 */       ac24_n.setAae123(((Ab02DataDTO)dto.getAb02List().get(i)).getAac008());
/* 396 */       ac24_n.setAae124("4");
/* 397 */       ac24_n.setAae121("浜哄憳鍙備繚鐘舵€?);
/* 398 */       sess.save(ac24_n);
/* 399 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159");
/* 400 */       query_ac20.setLong("aaz159", aaz159.longValue());
/* 401 */       List<Ac20> ac20Lst = query_ac20.list();
/* 402 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 403 */         for (int k = 0; k < ac20Lst.size(); k++) {
/* 404 */           Ac24 ac24 = new Ac24();
/* 405 */           ac24.setAaz308(aaz308);
/* 406 */           ac24.setEae001("AC20");
/* 407 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 408 */           ac24.setAae122("AAC031");
/* 409 */           ac24.setAae123(((Ac20)ac20Lst.get(k)).getAac031());
/* 410 */           ac24.setAae124("3");
/* 411 */           ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 412 */           sess.save(ac24);
/*     */         } 
/*     */       }
/* 415 */       Query query_ac25 = sess.createQuery("from Ac25 a where a.aaz159=:aaz159");
/* 416 */       query_ac25.setLong("aaz159", aaz159.longValue());
/* 417 */       List<Ac25> ac25Lst = query_ac25.list();
/* 418 */       if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 419 */         for (int k = 0; k < ac25Lst.size(); k++) {
/* 420 */           Ac24 ac24 = new Ac24();
/* 421 */           ac24.setAaz308(aaz308);
/* 422 */           ac24.setEae001("AC25");
/* 423 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 424 */           ac24.setAae122("AAC031");
/* 425 */           ac24.setAae123(((Ac25)ac25Lst.get(k)).getAac031());
/* 426 */           ac24.setAae124("3");
/* 427 */           ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 428 */           sess.save(ac24);
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 434 */     if ("J2".equals(dto.getAae160())) {
/* 435 */       Query queryKc51 = sess.createQuery("from Kc51 a where a.aae100='1' and a.aae140='25' and a.aac001=:aac001 and to_char(sysdate,'yyyymmdd')>=aae030 and (to_char(sysdate,'yyyymmdd')<=aae031 or aae031 is null)");
/* 436 */       queryKc51.setLong("aac001", dto.getAac001().longValue());
/* 437 */       List<Kc51> kc51List = queryKc51.list();
/* 438 */       if (kc51List.size() > 0) {
/* 439 */         ((Kc51)kc51List.get(0)).setAae031(Long.valueOf(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/* 440 */         ((Kc51)kc51List.get(0)).setAae013("灞呬繚浜哄憳姝讳骸缁堟");
/* 441 */         ((Kc51)kc51List.get(0)).setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 442 */         ((Kc51)kc51List.get(0)).setAae036(HBUtil.getSysdate());
/* 443 */         sess.update(kc51List.get(0));
/* 444 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */     
/* 448 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void Personmedaccounthandle(Long aaz002) throws AppException {
/* 454 */     HBSession session = HBUtil.getHBSession();
/* 455 */     SysCal syscal = new SysCal();
/* 456 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     try {
/* 458 */       CallableStatement proc = session.connection().prepareCall(
/* 459 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?)}");
/* 460 */       proc.setLong(1, aaz002.longValue());
/* 461 */       proc.setLong(2, syscal.getOpym().longValue());
/* 462 */       proc.setString(3, aae011);
/* 463 */       proc.registerOutParameter(4, 4);
/* 464 */       proc.registerOutParameter(5, 12);
/* 465 */       proc.execute();
/* 466 */       int return_ret = proc.getInt(4);
/* 467 */       String return_msg = proc.getString(5);
/* 468 */       proc.close();
/* 469 */       if (return_ret == -1) {
/* 470 */         throw new AppException(return_msg);
/*     */       }
/* 472 */     } catch (Exception e) {
/* 473 */       throw new AppException("璋冪敤鍖讳繚涓笎缁堟娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String findPersonJBBZ(Long aac001) throws AppException {
/* 484 */     Ac01 ac01 = (Ac01)HBUtil.getHBSession().load(Ac01.class, aac001);
/* 485 */     return ac01.getEac068();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBInsuredEndBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
