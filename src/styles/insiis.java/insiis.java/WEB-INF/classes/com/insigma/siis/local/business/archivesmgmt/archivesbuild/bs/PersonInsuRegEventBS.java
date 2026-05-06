/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelPropertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Aa04;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac34;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac54;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90Id;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PersonInsuRegEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private ArchiveregDTO archiveregDto;
/*     */   private InsureDTO insureDto;
/*     */   private List<Ac54> ac54List;
/*     */   private List<Ac21> ac21List;
/*     */   private String eventFlag;
/*     */   
/*     */   public void audit() throws AppException {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     Long aac001 = null;
/*  64 */     Ac10 ac10 = null;
/*  65 */     Ac54 ac54 = null;
/*  66 */     Ac02 ac02 = null;
/*  67 */     Ac03 ac03 = null;
/*  68 */     Ac21 ac21 = null;
/*  69 */     Ac34 ac34 = null;
/*     */     
/*  71 */     List<Ac10> ac10List = new ArrayList<Ac10>();
/*  72 */     if (aac001 == null || aac001.toString().equalsIgnoreCase("")) {
/*  73 */       for (int m = 0; m < this.ac54List.size(); m++) {
/*  74 */         ac54 = this.ac54List.get(m);
/*  75 */         if (ac54.getAaz312().equalsIgnoreCase("AAC001")) {
/*  76 */           aac001 = Long.valueOf(ac54.getAaz313());
/*  77 */           Query query = sess.createQuery("from Ac10 a where a.aac001 =:aac001");
/*  78 */           query.setLong("aac001", aac001.longValue());
/*  79 */           ac10List = query.list();
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*  86 */     for (int i = 0; i < ac10List.size(); i++) {
/*  87 */       Ac10 ac10_old = ac10List.get(i);
/*  88 */       if (!ac10_old.getAac155().equalsIgnoreCase("EAC101") && !ac10_old.getAac155().equalsIgnoreCase("EAC113")) {
/*     */ 
/*     */         
/*  91 */         sess.delete(ac10_old);
/*  92 */         sess.flush();
/*     */       } 
/*  94 */     }  for (int j = 0; j < this.ac54List.size(); j++) {
/*  95 */       if (ac10List.size() > 0) {
/*  96 */         ac54 = this.ac54List.get(j);
/*  97 */         ac10 = new Ac10();
/*  98 */         if (!ac54.getAaz312().equalsIgnoreCase("AAC001")) {
/*  99 */           Long aaz305 = Long.valueOf(HBUtil.getSequence("SQ_AAZ305"));
/* 100 */           ac10.setAac001(aac001);
/* 101 */           ac10.setAac155(ac54.getAaz312());
/* 102 */           ac10.setAac156(ac54.getAaz313());
/* 103 */           ac10.setAaz305(aaz305);
/* 104 */           sess.save(ac10);
/*     */         } else {
/* 106 */           Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 107 */           Long aaz305 = Long.valueOf(HBUtil.getSequence("SQ_AAZ305"));
/* 108 */           ac10.setAac001(aac001);
/* 109 */           ac10.setAac155("EAC114");
/* 110 */           ac10.setAac156(ac01.getEac001());
/* 111 */           ac10.setAaz305(aaz305);
/* 112 */           sess.save(ac10);
/*     */         } 
/*     */         
/* 115 */         if ("AAA154".equalsIgnoreCase(ac54.getAaz312())) {
/* 116 */           if (ac34 == null) {
/* 117 */             ac34 = new Ac34();
/*     */           }
/* 119 */           ac34.setAaa154(ac54.getAaz313());
/*     */         } 
/* 121 */         if ("AAA054".equalsIgnoreCase(ac54.getAaz312())) {
/* 122 */           if (ac34 == null) {
/* 123 */             ac34 = new Ac34();
/*     */           }
/* 125 */           if (ac54.getAaz313().length() == 6) {
/* 126 */             String aaa054 = String.valueOf(ac54.getAaz313().substring(0, 4)) + "-" + ac54.getAaz313().substring(4, 6);
/* 127 */             ac54.setAaz313(aaa054);
/*     */           } 
/* 129 */           ac34.setAac054(DateUtil.strDateToNum(ac54.getAaz313().substring(0, 7)).toString());
/* 130 */           ac34.setAac001(aac001);
/*     */         } 
/* 132 */         if (ac34 != null && ac34.getAaa154() != null && ac34.getAac054() != null) {
/* 133 */           Long aaz222 = Long.valueOf(HBUtil.getSequence("SQ_AAZ222"));
/* 134 */           ac34.setAaz222(aaz222);
/* 135 */           sess.save(ac34);
/* 136 */           ac34 = new Ac34();
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 141 */         ac54 = this.ac54List.get(j);
/* 142 */         ac10 = new Ac10();
/* 143 */         if (!ac54.getAaz312().equalsIgnoreCase("AAC001")) {
/* 144 */           Long aaz305 = Long.valueOf(HBUtil.getSequence("SQ_AAZ305"));
/* 145 */           ac10.setAac001(aac001);
/* 146 */           ac10.setAac155(ac54.getAaz312());
/* 147 */           ac10.setAac156(ac54.getAaz313());
/* 148 */           ac10.setAaz305(aaz305);
/* 149 */           sess.save(ac10);
/*     */         } else {
/* 151 */           Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/* 152 */           Long aaz305 = Long.valueOf(HBUtil.getSequence("SQ_AAZ305"));
/* 153 */           ac10.setAac001(aac001);
/* 154 */           ac10.setAac155("EAC114");
/* 155 */           ac10.setAac156(ac01.getEac001());
/* 156 */           ac10.setAaz305(aaz305);
/* 157 */           sess.save(ac10);
/*     */         } 
/* 159 */         if ("AAA154".equalsIgnoreCase(ac54.getAaz312())) {
/* 160 */           if (ac34 == null) {
/* 161 */             ac34 = new Ac34();
/*     */           }
/* 163 */           ac34.setAaa154(ac54.getAaz313());
/*     */         } 
/* 165 */         if ("AAA054".equalsIgnoreCase(ac54.getAaz312())) {
/* 166 */           if (ac34 == null) {
/* 167 */             ac34 = new Ac34();
/*     */           }
/* 169 */           Long aaz222 = Long.valueOf(HBUtil.getSequence("SQ_AAZ222"));
/* 170 */           if (ac54.getAaz313().length() == 6) {
/* 171 */             String aaa054 = String.valueOf(ac54.getAaz313().substring(0, 4)) + "-" + ac54.getAaz313().substring(4, 6);
/* 172 */             ac54.setAaz313(aaa054);
/*     */           } 
/* 174 */           ac34.setAac054(DateUtil.strDateToNum(ac54.getAaz313().substring(0, 7)).toString());
/* 175 */           ac34.setAac001(aac001);
/* 176 */           ac34.setAaz222(aaz222);
/*     */         } 
/* 178 */         if (ac34 != null && ac34.getAaa154() != null && ac34.getAac054() != null) {
/* 179 */           sess.save(ac34);
/* 180 */           ac34 = new Ac34();
/*     */         } 
/*     */       } 
/*     */     } 
/* 184 */     for (int k = 0; k < this.ac21List.size(); k++) {
/* 185 */       ac21 = this.ac21List.get(k);
/* 186 */       Query query_ac02 = sess
/* 187 */         .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140");
/* 188 */       query_ac02.setLong("aac001", ac21.getAac001().longValue());
/* 189 */       query_ac02.setString("aae140", ac21.getAae140());
/* 190 */       List<Ac02> ac02Lst = query_ac02.list();
/* 191 */       String aac008 = null;
/* 192 */       for (int m = 0; m < ac02Lst.size(); m++) {
/* 193 */         aac008 = ((Ac02)ac02Lst.get(m)).getAac008();
/* 194 */         if (aac008.equalsIgnoreCase("2")) {
/* 195 */           throw new AppException("渚涘吇鐘舵€佷笉鍏佽鍙備繚,璇峰厛缁堟渚涘吇");
/*     */         }
/* 197 */         if (aac008.equalsIgnoreCase("1")) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 207 */       if (ac21.getAae140().equalsIgnoreCase("10") || ac21.getAae140().equalsIgnoreCase("11")) {
/* 208 */         Query query_ac02_1 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1'");
/* 209 */         query_ac02_1.setLong("aac001", ac21.getAac001().longValue());
/* 210 */         List<Ac02> ac02Lst_1 = query_ac02_1.list();
/* 211 */         Query query_ac02_2 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140 in ('12', '13', '15', '25', '26', '30')");
/* 212 */         query_ac02_2.setLong("aac001", ac21.getAac001().longValue());
/* 213 */         List<Ac02> ac02Lst_2 = query_ac02_2.list();
/*     */         
/* 215 */         if (ac02Lst_1.size() == ac02Lst_2.size() && ac02Lst_2.size() != 0) {
/* 216 */           Ac01 ac01 = (Ac01)sess.load(Ac01.class, ac21.getAac001());
/* 217 */           if (ac01 != null && ac01.getAac001() != null) {
/* 218 */             ac01.setAac007(ac21.getAae030());
/* 219 */             sess.update(ac01);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 224 */       if (ac02Lst.size() <= 0 || aac008.equalsIgnoreCase("4")) {
/* 225 */         SysCal sysCal = new SysCal();
/* 226 */         Query query_aa04 = sess
/* 227 */           .createQuery("from Aa04 a where a.aae140=:aae140");
/* 228 */         query_aa04.setString("aae140", ac21.getAae140());
/* 229 */         List<Aa04> aa04Lst = query_aa04.list();
/* 230 */         Long aae206 = null;
/* 231 */         if (aa04Lst.size() > 0) {
/* 232 */           Long aae140 = Long.valueOf(((Aa04)aa04Lst.get(0)).getAae140());
/* 233 */           if (aae140.longValue() >= 20L && aae140.longValue() < 30L)
/*     */           {
/* 235 */             aae206 = sysCal.getOpym();
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 242 */           if (aae140.longValue() == 20L) {
/* 243 */             aae206 = sysCal.getOpym();
/* 244 */             YearCal year = new YearCal();
/* 245 */             Long long_ = year.getYear("20", sysCal.getOpym());
/*     */           } 
/*     */ 
/*     */           
/* 249 */           if (aae140.longValue() >= 10L && aae140.longValue() < 20L) {
/* 250 */             aae206 = sysCal.getOpym();
/* 251 */             if (aae140.longValue() == 10L) {
/* 252 */               OldageAccountBS.initOldageAccount(ac21.getAac001(), ac21.getAaz159(), "10", ac21.getAac050());
/*     */             }
/* 254 */             if (aae140.longValue() == 11L) {
/* 255 */               OldageAccountBS.initOldageAccount(ac21.getAac001(), ac21.getAaz159(), "11", ac21.getAac050());
/*     */             }
/* 257 */             Query ac90Query = sess.createQuery("from Ac90 a where a.id.aac001=:aac001 and a.eac055='2' and a.eac054 not in ('3','4')");
/* 258 */             ac90Query.setLong("aac001", ac21.getAac001().longValue());
/* 259 */             List<Ac90> list = ac90Query.list();
/* 260 */             if (list.size() <= 0) {
/* 261 */               CardInfoBS bs = new CardInfoBS();
/* 262 */               Ac90 ac90 = new Ac90();
/* 263 */               Ac90Id ac90id = new Ac90Id();
/* 264 */               ac90id = new Ac90Id();
/* 265 */               ac90.setEac055("2");
/* 266 */               ac90.setEac054("0");
/* 267 */               ac90id.setAac001(ac21.getAac001());
/* 268 */               ac90id.setEac051(bs.getSocietyCardId());
/* 269 */               ac90.setId(ac90id);
/* 270 */               sess.save(ac90);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 279 */         Query query_ac02_check = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 280 */         query_ac02_check.setLong("aac001", ac21.getAac001().longValue());
/* 281 */         query_ac02_check.setString("aae140", ac21.getAae140());
/* 282 */         List<Ac02> ac02Lst_check = query_ac02_check.list();
/* 283 */         if (ac02Lst_check.size() > 0) {
/* 284 */           throw new AppException("浜哄憳鍙備繚闄╃ID閲嶅锛屽彇浜哄憳鍙備繚闄╃ID閿欒");
/*     */         }
/*     */         
/* 287 */         ac02 = new Ac02();
/* 288 */         ac02.setAaz159(ac21.getAaz159());
/* 289 */         ac02.setAaz308(ac21.getAaz308());
/* 290 */         ac02.setAac008("1");
/* 291 */         ac02.setAae140(ac21.getAae140());
/* 292 */         ac02.setAac001(ac21.getAac001());
/* 293 */         ac02.setAac033(ac21.getAac033());
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 298 */         sess.save(ac02);
/*     */         
/* 300 */         ac03 = new Ac03();
/* 301 */         ac03.setAaz159(ac21.getAaz159());
/* 302 */         ac03.setEac047(Long.valueOf("0"));
/* 303 */         ac03.setEac091(Long.valueOf("0"));
/* 304 */         sess.save(ac03);
/*     */       } 
/*     */     } 
/*     */     
/* 308 */     sess.flush();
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
/*     */   public void load(Long aaz308) throws AppException {
/* 320 */     Query query_ac54 = HBUtil.getHBSession().createQuery(
/* 321 */         "from Ac54 a where a.aaz308=:aaz308");
/* 322 */     query_ac54.setLong("aaz308", aaz308.longValue());
/* 323 */     this.ac54List = query_ac54.list();
/*     */     
/* 325 */     Query query_ac21 = HBUtil.getHBSession().createQuery(
/* 326 */         "from Ac21 a where a.aaz308=:aaz308");
/* 327 */     query_ac21.setLong("aaz308", aaz308.longValue());
/* 328 */     this.ac21List = query_ac21.list();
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
/*     */   public Object save() throws AppException {
/* 345 */     HBSession sess = HBUtil.getHBSession();
/* 346 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 347 */     eventDto.setAaz002(this.archiveregDto.getAaz002());
/* 348 */     eventDto.setAaz309("AC21");
/*     */     
/* 350 */     if (this.eventFlag.equalsIgnoreCase("0")) {
/*     */       Long aaz308;
/*     */       List<Ac54> eventLst;
/*     */       try {
/* 354 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 355 */       } catch (Exception e) {
/* 356 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 358 */       this.archiveregDto.setAaz308(aaz308);
/*     */       
/*     */       try {
/* 361 */         PersonnelPropertyDTO personProDto = new PersonnelPropertyDTO();
/* 362 */         CopyIgnoreProperty.copy(this.archiveregDto, personProDto);
/* 363 */         eventLst = CopyEventBean.basicCopyToEvent_Ac54(personProDto, 
/* 364 */             this.archiveregDto.getAaz308(), "SQ_EAZ075", 
/* 365 */             this.archiveregDto.getAac001());
/* 366 */       } catch (Exception e) {
/* 367 */         throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿?", e);
/*     */       } 
/*     */       
/* 370 */       for (int k = 0; k < eventLst.size(); k++) {
/* 371 */         Ac54 ac54 = eventLst.get(k);
/* 372 */         sess.save(ac54);
/*     */       } 
/*     */     } 
/*     */     
/* 376 */     if (this.eventFlag.equalsIgnoreCase("1")) {
/*     */       Long aaz308;
/*     */       try {
/* 379 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 380 */       } catch (Exception e) {
/* 381 */         List<Ac54> eventLst; throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!", eventLst);
/*     */       } 
/* 383 */       Ac21 ac21 = new Ac21();
/* 384 */       ac21.setAaz308(aaz308);
/* 385 */       ac21.setAaz159(Long.valueOf(this.archiveregDto.getAaz159()));
/*     */       
/* 387 */       ac21.setAac050(this.archiveregDto.getAac050());
/*     */       
/* 389 */       ac21.setAae140(this.insureDto.getAae140());
/* 390 */       ac21.setAac001(Long.valueOf(this.archiveregDto.getAac001()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 404 */       sess.save(ac21);
/*     */     } 
/* 406 */     return null;
/*     */   }
/*     */   
/*     */   public ArchiveregDTO getArchiveregDto() {
/* 410 */     return this.archiveregDto;
/*     */   }
/*     */   
/*     */   public void setArchiveregDto(ArchiveregDTO archiveregDto) {
/* 414 */     this.archiveregDto = archiveregDto;
/*     */   }
/*     */   
/*     */   public String getEventFlag() {
/* 418 */     return this.eventFlag;
/*     */   }
/*     */   
/*     */   public void setEventFlag(String eventFlag) {
/* 422 */     this.eventFlag = eventFlag;
/*     */   }
/*     */   
/*     */   public InsureDTO getInsureDto() {
/* 426 */     return this.insureDto;
/*     */   }
/*     */   
/*     */   public void setInsureDto(InsureDTO insureDto) {
/* 430 */     this.insureDto = insureDto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonInsuRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
