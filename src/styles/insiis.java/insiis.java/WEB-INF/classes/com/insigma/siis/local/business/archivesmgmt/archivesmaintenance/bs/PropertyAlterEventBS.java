/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelPropertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac34;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.beans.BeanInfo;
/*     */ import java.beans.Introspector;
/*     */ import java.beans.PropertyDescriptor;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PropertyAlterEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private PersonnelPropertyDTO personnelPropertyDTO;
/*     */   private List<Ac31> ac31Lst;
/*     */   private Ac30 ac30;
/*     */   
/*     */   public void audit() throws AppException {
/*  50 */     PersonnelPropertyDTO dto = new PersonnelPropertyDTO();
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  53 */     for (int i = 0; i < this.ac31Lst.size(); i++) {
/*     */       try {
/*  55 */         CopyEventBean.eventCopyToBasicFinally(dto, (
/*  56 */             (Ac31)this.ac31Lst.get(i)).getAae122(), (
/*  57 */             (Ac31)this.ac31Lst.get(i)).getAae124());
/*  58 */       } catch (Exception e) {
/*  59 */         throw new AppException("浜嬩欢琛ㄤ繚瀛樺埌鍗曚綅琛ㄥ嚭閿?");
/*     */       } 
/*     */     } 
/*  62 */     List<Ac10> ac10Lst = null;
/*  63 */     Long aac001 = this.ac30.getAac001();
/*     */     
/*  65 */     if (dto.getAaa054() != null && !dto.getAaa054().equalsIgnoreCase("") && dto.getAaa154() != null && !dto.getAaa154().equalsIgnoreCase("")) {
/*  66 */       Ac34 ac34 = new Ac34();
/*  67 */       ac34.setAaa154(dto.getAaa154());
/*  68 */       if (dto.getAaa054().length() == 6) {
/*  69 */         ac34.setAac054(dto.getAaa054());
/*     */       } else {
/*  71 */         ac34.setAac054(DateUtil.strDateToNum(dto.getAaa054().substring(0, 7)).toString());
/*     */       } 
/*  73 */       ac34.setAac001(aac001);
/*  74 */       ac34.setAaz222(Long.valueOf(HBUtil.getSequence("SQ_AAZ222")));
/*  75 */       sess.save(ac34);
/*     */     } 
/*  77 */     Query quey_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/*  78 */     quey_ac10.setLong("aac001", aac001.longValue());
/*  79 */     ac10Lst = quey_ac10.list();
/*  80 */     BeanInfo fromBeanInfo = null;
/*     */     try {
/*  82 */       fromBeanInfo = Introspector.getBeanInfo(dto.getClass(), 
/*  83 */           Object.class);
/*  84 */       PropertyDescriptor[] fromProperties = fromBeanInfo
/*  85 */         .getPropertyDescriptors();
/*     */       
/*  87 */       for (int j = 0; j < fromProperties.length; j++) {
/*  88 */         Object fromValue = fromProperties[j].getReadMethod().invoke(dto, new Object[0]);
/*  89 */         if (fromValue != null && !fromValue.toString().equalsIgnoreCase("") && !fromValue.toString().equalsIgnoreCase("331023413400")) {
/*  90 */           if (ac10Lst.size() == 0) {
/*  91 */             Ac10 ac10 = new Ac10();
/*  92 */             ac10.setAac001(aac001);
/*  93 */             ac10.setAac155(fromProperties[j].getName().toUpperCase());
/*  94 */             ac10.setAac156(fromValue.toString());
/*  95 */             ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/*  96 */             sess.save(ac10);
/*     */           } else {
/*     */             
/*  99 */             for (int k = 0; k < ac10Lst.size(); k++) {
/* 100 */               Ac10 ac10_old = ac10Lst.get(k);
/* 101 */               if (fromProperties[j].getName().equalsIgnoreCase(ac10_old.getAac155())) {
/* 102 */                 ac10_old.setAac156(fromValue.toString());
/* 103 */                 sess.update(ac10_old);
/*     */                 break;
/*     */               } 
/* 106 */               if (k == ac10Lst.size() - 1) {
/* 107 */                 Ac10 ac10 = new Ac10();
/* 108 */                 ac10.setAac001(aac001);
/* 109 */                 ac10.setAac155(fromProperties[j].getName().toUpperCase());
/* 110 */                 ac10.setAac156(fromValue.toString());
/* 111 */                 ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 112 */                 sess.save(ac10);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/* 118 */       sess.flush();
/* 119 */     } catch (Exception e) {
/* 120 */       throw new AppException("淇敼浜哄憳灞炴€у嚭閿?, e);
/*     */     } 
/*     */ 
/*     */     
/* 124 */     quey_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 125 */     quey_ac10.setLong("aac001", aac001.longValue());
/* 126 */     ac10Lst = quey_ac10.list();
/*     */     
/* 128 */     if (dto.getEac113() != null && !dto.getEac113().equalsIgnoreCase("")) {
/* 129 */       for (int j = 0; j < ac10Lst.size(); j++) {
/* 130 */         Ac10 ac10_old = ac10Lst.get(j);
/* 131 */         if (ac10_old.getAac155().equalsIgnoreCase("EAC113")) {
/* 132 */           if ("1".equalsIgnoreCase(dto.getEac113()) || "2".equalsIgnoreCase(dto.getEac113())) {
/* 133 */             Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='23' and a.aac031  in ('1','4')");
/* 134 */             query.setLong("aac001", aac001.longValue());
/* 135 */             List<Ac20> list = query.list();
/* 136 */             if (list.size() > 0) {
/*     */               break;
/*     */             }
/* 139 */             query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='20' and a.aac031  in ('1','4')");
/* 140 */             query.setLong("aac001", aac001.longValue());
/* 141 */             list = query.list();
/*     */ 
/*     */             
/*     */             break;
/*     */           } 
/*     */ 
/*     */           
/* 148 */           Query quey_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='23' and a.aac031 ='4'");
/* 149 */           quey_ac20.setLong("aac001", aac001.longValue());
/* 150 */           List<Ac20> ac20Lst = quey_ac20.list();
/* 151 */           for (int k = 0; k < ac20Lst.size(); k++) {
/* 152 */             Ac20 ac20 = ac20Lst.get(k);
/* 153 */             ac20.setAae036(HBUtil.getSysdate());
/* 154 */             ac20.setAac031("3");
/*     */           } 
/*     */           break;
/*     */         } 
/* 158 */         if (j == ac10Lst.size() - 1) {
/* 159 */           Ac10 ac10 = new Ac10();
/* 160 */           ac10.setAac001(aac001);
/* 161 */           ac10.setAac155("EAC113");
/* 162 */           ac10.setAac156(dto.getEac113());
/* 163 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 164 */           sess.save(ac10);
/* 165 */           if (!"1".equalsIgnoreCase(dto.getEac113()) && !"2".equalsIgnoreCase(dto.getEac113())) {
/*     */ 
/*     */             
/* 168 */             Query quey_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='23' and aac031 in ('1','4')");
/* 169 */             quey_ac20.setLong("aac001", aac001.longValue());
/* 170 */             List<Ac20> ac20Lst = quey_ac20.list();
/* 171 */             for (int k = 0; k < ac20Lst.size(); k++) {
/* 172 */               Ac20 ac20 = ac20Lst.get(k);
/* 173 */               ac20.setAae036(HBUtil.getSysdate());
/* 174 */               ac20.setAac031("3");
/*     */             } 
/*     */           } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 217 */     Query query_ac31 = HBUtil.getHBSession().createQuery(
/* 218 */         "from Ac31 a where a.aaz308=:aaz308");
/* 219 */     query_ac31.setLong("aaz308", aaz308.longValue());
/* 220 */     this.ac31Lst = query_ac31.list();
/* 221 */     Query query_ac30 = HBUtil.getHBSession().createQuery(
/* 222 */         "from Ac30 a where a.aaz308=:aaz308");
/* 223 */     query_ac30.setLong("aaz308", aaz308.longValue());
/* 224 */     this.ac30 = (Ac30)query_ac30.uniqueResult();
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
/*     */   public Object save() throws AppException {
/* 238 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 240 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 241 */     eventDto.setAaz002(this.personnelPropertyDTO.getAaz002());
/* 242 */     eventDto.setAaz309("AC30");
/* 243 */     Long aaz308 = null;
/*     */     try {
/* 245 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 246 */     } catch (Exception e) {
/* 247 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/* 249 */     Long aaz308_final = aaz308;
/*     */     
/* 251 */     PersonPublicBS bs = new PersonPublicBS();
/* 252 */     PersonnelPropertyDTO dto = bs.getPersonnelProperty(
/* 253 */         Long.valueOf(this.personnelPropertyDTO.getAac001()));
/* 254 */     List<Ac31> ac31Lst = null;
/*     */     try {
/* 256 */       ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto, 
/* 257 */           this.personnelPropertyDTO, Ac31.class, 
/* 258 */           (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 323 */     catch (Exception e) {
/* 324 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */     } 
/* 326 */     Ac30 ac30 = new Ac30();
/* 327 */     ac30.setAaz308(aaz308);
/* 328 */     ac30.setAac001(Long.valueOf(this.personnelPropertyDTO.getAac001()));
/* 329 */     ac30.setAae035(DateUtil.sysDateToNum());
/* 330 */     sess.save(ac30);
/*     */     
/* 332 */     for (int i = 0; i < ac31Lst.size(); i++) {
/* 333 */       Ac31 ac31 = ac31Lst.get(i);
/* 334 */       if (ac31.getAaz205() != null)
/*     */       {
/*     */         
/* 337 */         sess.save(ac31);
/*     */       }
/*     */     } 
/* 340 */     Query quey_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 in ('20','22','23') and aac031 in ('1','4') order by a.aae140 desc");
/* 341 */     quey_ac20.setLong("aac001", Long.valueOf(this.personnelPropertyDTO.getAac001()).longValue());
/* 342 */     List<Ac20> ac20Lst = quey_ac20.list();
/* 343 */     String eac066 = null;
/* 344 */     String aae140 = null;
/* 345 */     if (ac20Lst.size() > 0) {
/* 346 */       Ac20 ac20 = ac20Lst.get(0);
/* 347 */       eac066 = ac20.getEac066();
/* 348 */       aae140 = ac20.getAae140();
/*     */     } 
/*     */     
/* 351 */     String aaa179 = this.personnelPropertyDTO.getAaa179();
/* 352 */     String akc021 = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 358 */     Long aae030 = DateUtil.sysDateToNum();
/* 359 */     this.personnelPropertyDTO.setAkc021(akc021);
/*     */     
/* 361 */     if (akc021 != null) {
/* 362 */       ArchivesCommonBS.setMediclPersonState(Long.valueOf(this.personnelPropertyDTO.getAac001()), aae030, akc021);
/*     */     }
/*     */     
/* 365 */     Query quey_ac10 = sess
/* 366 */       .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='AKC021'");
/* 367 */     quey_ac10.setLong("aac001", Long.valueOf(
/* 368 */           this.personnelPropertyDTO.getAac001()).longValue());
/* 369 */     Ac10 ac10 = (Ac10)quey_ac10.uniqueResult();
/* 370 */     if (ac10 != null) {
/* 371 */       Ac31 ac31 = new Ac31();
/* 372 */       ac31.setAae121("鍖荤枟浜哄憳绫诲埆");
/* 373 */       ac31.setAae122("AKC021");
/* 374 */       ac31.setAae123(ac10.getAac156());
/* 375 */       ac31.setAae124(akc021);
/* 376 */       ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 377 */       ac31.setAaz308(aaz308);
/* 378 */       sess.save(ac31);
/*     */     } 
/* 380 */     return null;
/*     */   }
/*     */   
/*     */   public PersonnelPropertyDTO getPersonnelPropertyDTO() {
/* 384 */     return this.personnelPropertyDTO;
/*     */   }
/*     */   
/*     */   public void setPersonnelPropertyDTO(PersonnelPropertyDTO personnelPropertyDTO) {
/* 388 */     this.personnelPropertyDTO = personnelPropertyDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\PropertyAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
