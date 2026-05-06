/*     */ package WEB.com.insigma.siis.local.business.xianshangylzy.ybzr;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedTransinApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Kc06;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac28;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic04;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Kc05;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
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
/*     */ public class MedTransinApplyEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private MedTransinApplyDTO medTransinApplyDTO;
/*     */   private Kc05 kc05;
/*     */   private List<Kc06> list_kc06;
/*     */   
/*     */   public void audit() throws AppException {
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     SysCal syscal = new SysCal();
/*  48 */     if (this.kc05 != null) {
/*  49 */       Ac02 ac02 = (Ac02)sess.load(Ac02.class, this.kc05.getAaz159());
/*  50 */       String ezd001 = (new ShuXingAlterBS()).getPersonReg(this.kc05.getAaz159(), "1");
/*     */       
/*  52 */       if (this.kc05.getAkc111().doubleValue() != 0.0D)
/*  53 */         MedicalAccountBS.medAccountTransfer(this.kc05.getAac001(), this.kc05.getAaz159(), ac02.getAae140(), ezd001, "009", this.kc05.getAkc111(), this.kc05.getAaz308(), Long.valueOf(0L)); 
/*  54 */       if (this.kc05.getAae200() == null || this.kc05.getAae200().toString().equalsIgnoreCase("")) {
/*  55 */         ac02.setAic001(Long.valueOf(0L));
/*     */       } else {
/*  57 */         ac02.setAic001(this.kc05.getAae200());
/*     */       } 
/*  59 */       if (this.kc05.getAae201() == null)
/*  60 */         this.kc05.setAae201(Long.valueOf(0L)); 
/*  61 */       if (this.kc05.getAae201().longValue() != 0L) {
/*  62 */         Query query = sess.createQuery("from Ac20ac25 a where a.aaz159=:aaz159");
/*  63 */         query.setLong("aaz159", this.kc05.getAaz159().longValue());
/*  64 */         List<Ac20ac25> ac20Lst = query.list();
/*  65 */         Ac43 ac43 = new Ac43();
/*  66 */         ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/*  67 */         ac43.setEaz058(Long.valueOf(0L));
/*  68 */         ac43.setEaz035(Long.valueOf(0L));
/*  69 */         if (ac20Lst == null || ac20Lst.isEmpty()) {
/*  70 */           ac43.setAic020(Double.valueOf(0.0D));
/*  71 */           ac43.setAaz289(Long.valueOf(0L));
/*  72 */           ac43.setEzd001("00");
/*     */         } else {
/*  74 */           ac43.setAaa027(((Ac20ac25)ac20Lst.get(0)).getAaa027());
/*  75 */           ac43.setAic020(((Ac20ac25)ac20Lst.get(0)).getAic020());
/*  76 */           ac43.setEac066(((Ac20ac25)ac20Lst.get(0)).getEac066());
/*  77 */           ac43.setAac013(((Ac20ac25)ac20Lst.get(0)).getAac013());
/*  78 */           ac43.setAaz157(((Ac20ac25)ac20Lst.get(0)).getAaz157());
/*  79 */           ac43.setAaz289(((Ac20ac25)ac20Lst.get(0)).getAaz289());
/*  80 */           ac43.setEzd001(((Ac20ac25)ac20Lst.get(0)).getEzd001());
/*     */         } 
/*     */         
/*  83 */         ac43.setAaz001(Long.valueOf("12172"));
/*  84 */         ac43.setAae002(syscal.getOpym());
/*  85 */         ac43.setAae003(syscal.getOpym());
/*  86 */         ac43.setAaa115("009");
/*  87 */         ac43.setAab033("3");
/*  88 */         ac43.setAac001(this.kc05.getAac001());
/*  89 */         ac43.setAae140(ac02.getAae140());
/*  90 */         ac43.setEac002("0");
/*  91 */         ac43.setEac003(Long.valueOf(0L));
/*  92 */         ac43.setAae020(Double.valueOf(0.0D));
/*  93 */         ac43.setAae021(Double.valueOf(0.0D));
/*  94 */         ac43.setAae022(Double.valueOf(0.0D));
/*  95 */         ac43.setAae023(Double.valueOf(this.kc05.getAkc111().doubleValue()));
/*  96 */         ac43.setAae024(Double.valueOf(0.0D));
/*  97 */         ac43.setAae025(Double.valueOf(0.0D));
/*  98 */         ac43.setAae026(Double.valueOf(0.0D));
/*  99 */         ac43.setAae027(Double.valueOf(0.0D));
/* 100 */         ac43.setAae028(Double.valueOf(0.0D));
/* 101 */         ac43.setAae029(Double.valueOf(0.0D));
/* 102 */         ac43.setAae058(Double.valueOf(0.0D));
/* 103 */         ac43.setAaz159(this.kc05.getAaz159());
/* 104 */         ac43.setAae017("0");
/* 105 */         ac43.setAae078("1");
/* 106 */         ac43.setAaz308(this.kc05.getAaz308());
/* 107 */         ac43.setAae079(syscal.getSysdate());
/* 108 */         sess.save(ac43);
/*     */ 
/*     */         
/* 111 */         if (this.list_kc06 != null && !this.list_kc06.isEmpty())
/*     */         {
/* 113 */           for (int i = 0; i < this.list_kc06.size(); i++) {
/* 114 */             for (int j = ((Kc06)this.list_kc06.get(i)).getAae041().intValue(); j <= ((Kc06)this.list_kc06.get(i)).getAae042().intValue(); j = DateUtil.addMonths(j, 1)) {
/* 115 */               Ac43 ac43_1 = new Ac43();
/* 116 */               ac43_1.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 117 */               ac43_1.setEaz058(Long.valueOf(0L));
/* 118 */               ac43_1.setEaz035(Long.valueOf(0L));
/* 119 */               if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 120 */                 ac43_1.setAic020(Double.valueOf(0.0D));
/* 121 */                 ac43_1.setAaz289(Long.valueOf(0L));
/* 122 */                 ac43_1.setEzd001("00");
/*     */               } else {
/* 124 */                 ac43_1.setAic020(((Ac20ac25)ac20Lst.get(0)).getAic020());
/* 125 */                 ac43_1.setEac066(((Ac20ac25)ac20Lst.get(0)).getEac066());
/* 126 */                 ac43_1.setAac013(((Ac20ac25)ac20Lst.get(0)).getAac013());
/* 127 */                 ac43_1.setAaz289(((Ac20ac25)ac20Lst.get(0)).getAaz289());
/* 128 */                 ac43_1.setEzd001(((Ac20ac25)ac20Lst.get(0)).getEzd001());
/*     */               } 
/*     */               
/* 131 */               ac43_1.setAaz001(Long.valueOf("12172"));
/* 132 */               ac43_1.setAaz157(Long.valueOf(0L));
/* 133 */               ac43_1.setAaa027(((Kc06)this.list_kc06.get(i)).getAaa027());
/* 134 */               ac43_1.setAae002(syscal.getOpym());
/* 135 */               ac43_1.setAae003(Long.valueOf(j));
/* 136 */               ac43_1.setAaa115("010");
/* 137 */               ac43_1.setAab033("3");
/* 138 */               ac43_1.setAac001(this.kc05.getAac001());
/* 139 */               ac43_1.setAae140(ac02.getAae140());
/* 140 */               ac43_1.setEac002("0");
/* 141 */               if (checkAc43Aae003(this.kc05.getAaz159(), ac43_1.getAae003())) {
/* 142 */                 ac43_1.setEac003(Long.valueOf(1L));
/*     */               } else {
/* 144 */                 ac43_1.setEac003(Long.valueOf(0L));
/*     */               } 
/* 146 */               ac43_1.setAae020(Double.valueOf(0.0D));
/* 147 */               ac43_1.setAae021(Double.valueOf(0.0D));
/* 148 */               ac43_1.setAae022(Double.valueOf(0.0D));
/* 149 */               ac43_1.setAae023(Double.valueOf(0.0D));
/* 150 */               ac43_1.setAae024(Double.valueOf(0.0D));
/* 151 */               ac43_1.setAae025(Double.valueOf(0.0D));
/* 152 */               ac43_1.setAae026(Double.valueOf(0.0D));
/* 153 */               ac43_1.setAae027(Double.valueOf(0.0D));
/* 154 */               ac43_1.setAae028(Double.valueOf(0.0D));
/* 155 */               ac43_1.setAae029(Double.valueOf(0.0D));
/* 156 */               ac43_1.setAae058(Double.valueOf(0.0D));
/* 157 */               ac43_1.setAaz159(this.kc05.getAaz159());
/* 158 */               ac43_1.setAae017("0");
/* 159 */               ac43_1.setAae078("1");
/* 160 */               ac43_1.setAaz308(this.kc05.getAaz308());
/* 161 */               ac43_1.setAae079(syscal.getSysdate());
/* 162 */               sess.save(ac43_1);
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 172 */       sess.update(ac02);
/* 173 */       if (this.kc05.getEad137() != null && this.kc05.getEad137().longValue() > 0L) {
/* 174 */         FundTransInRegEventBS bs = new FundTransInRegEventBS();
/* 175 */         bs.updateAd55(this.kc05.getEad137(), "1");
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
/*     */   public void load(Long aaz308) throws AppException {
/* 194 */     HBSession sess = HBUtil.getHBSession();
/* 195 */     Query query = sess.createQuery("from Kc05 a where a.aaz308=:aaz308");
/* 196 */     query.setLong("aaz308", aaz308.longValue());
/* 197 */     List<Kc05> kc05Lst = query.list();
/* 198 */     if (kc05Lst.size() > 0) {
/* 199 */       this.kc05 = kc05Lst.get(0);
/* 200 */       query = sess.createQuery("from Kc06 a where a.aaz308=:aaz308");
/* 201 */       query.setLong("aaz308", aaz308.longValue());
/* 202 */       this.list_kc06 = query.list();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void saveError() throws AppException {
/* 207 */     HBSession sess = HBUtil.getHBSession();
/* 208 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 209 */     eventDto.setAaz002(this.medTransinApplyDTO.getAaz002());
/* 210 */     eventDto.setAaz309("CW28");
/*     */ 
/*     */     
/*     */     try {
/* 214 */       Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 215 */     } catch (Exception e) {
/* 216 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/* 228 */     HBSession sess = HBUtil.getHBSession();
/* 229 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 230 */     eventDto.setAaz002(this.medTransinApplyDTO.getAaz002());
/* 231 */     eventDto.setAaz309("AC28");
/*     */ 
/*     */     
/*     */     try {
/* 235 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 236 */     } catch (Exception e) {
/* 237 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 239 */     Long aaz265 = new Long(HBUtil.getSequence("SQ_AAZ265"));
/* 240 */     Ac28 ac28 = new Ac28();
/* 241 */     Kc05 kc05 = new Kc05();
/* 242 */     CopyIgnoreProperty.copy(this.medTransinApplyDTO, ac28);
/* 243 */     ac28.setAaz308(aaz308);
/* 244 */     ac28.setAae035(DateUtil.sysDateToNum());
/* 245 */     sess.save(ac28);
/*     */     
/* 247 */     CopyIgnoreProperty.copy(this.medTransinApplyDTO, kc05);
/* 248 */     kc05.setAaz265(aaz265);
/* 249 */     kc05.setAaz308(aaz308);
/* 250 */     sess.save(kc05);
/*     */     
/* 252 */     JSONArray jList = JSONArray.fromObject(this.medTransinApplyDTO.getAccountinData());
/* 253 */     for (int i = 0; i < jList.size(); i++) {
/* 254 */       JSONObject jObj = jList.getJSONObject(i);
/* 255 */       Long eaz289 = new Long(HBUtil.getSequence("SQ_EAZ289"));
/* 256 */       Kc06 kc06 = new Kc06();
/* 257 */       kc06.setEaz289(eaz289);
/* 258 */       kc06.setAaz308(aaz308);
/* 259 */       kc06.setAae041(Long.valueOf(jObj.getLong("aae041")));
/* 260 */       kc06.setAae042(Long.valueOf(jObj.getLong("aae042")));
/* 261 */       kc06.setAaa027(jObj.getString("aaa027"));
/* 262 */       if (jObj.containsKey("aac013")) {
/* 263 */         kc06.setAac013(jObj.getString("aac013"));
/*     */       }
/* 265 */       sess.save(kc06);
/*     */     } 
/*     */     
/* 268 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean checkAc43Aae003(Long aaz159, Long aae003) throws AppException {
/* 273 */     HBSession sess = HBUtil.getHBSession();
/* 274 */     Query query = sess.createQuery("from Ac43 a where a.aaz159=:aaz159 and a.aae003=:aae003 and a.eac002='0' and a.aae017='0' and a.eac003=1 ");
/* 275 */     query.setLong("aaz159", aaz159.longValue());
/* 276 */     query.setLong("aae003", aae003.longValue());
/* 277 */     List<Ac43> ac43Lst = query.list();
/* 278 */     if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 279 */       return false;
/*     */     }
/* 281 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkKc05(Long aac001, Double akc111) throws AppException {
/* 287 */     HBSession sess = HBUtil.getHBSession();
/* 288 */     Query query = sess.createQuery("from Kc05 a where a.aac001=:aac001 and a.akc111=:akc111 ");
/* 289 */     query.setLong("aac001", aac001.longValue());
/* 290 */     query.setDouble("akc111", akc111.doubleValue());
/* 291 */     List<Kc05> kc05Lst = query.list();
/* 292 */     if (kc05Lst != null && !kc05Lst.isEmpty()) {
/* 293 */       String jyxx = "鏈湴宸插瓨鍦ㄧ浉鍚岄噾棰濈殑杞叆璁板綍";
/* 294 */       return jyxx;
/*     */     } 
/* 296 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public MedTransinApplyDTO getSIInfo(String aac079) throws AppException {
/* 301 */     MedTransinApplyDTO outDTO = new MedTransinApplyDTO();
/* 302 */     HBSession session = HBUtil.getHBSession();
/* 303 */     SQLQuery queryIc04 = null;
/* 304 */     queryIc04 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004 from ic04 where aaz266 = (select aaz266 from (select aaz266 from ic04 where aac079 = '" + 
/* 305 */         aac079 + "' and eac075 = '2' order by aaz266 desc) where rownum =1)");
/* 306 */     Object[] objIc04 = (Object[])queryIc04.uniqueResult();
/* 307 */     if (objIc04 != null) {
/* 308 */       if (objIc04[0] != null) {
/* 309 */         outDTO.setAac077(objIc04[0].toString());
/*     */       }
/* 311 */       if (objIc04[1] != null) {
/* 312 */         outDTO.setAac076(objIc04[1].toString());
/*     */       }
/* 314 */       if (objIc04[2] != null) {
/* 315 */         outDTO.setAac079(objIc04[2].toString());
/*     */       }
/* 317 */       if (objIc04[3] != null) {
/* 318 */         outDTO.setAae004(objIc04[3].toString());
/*     */       }
/*     */     } 
/* 321 */     return outDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveSIInfo(MedTransinApplyDTO dto) throws AppException {
/* 326 */     HBSession sess = HBUtil.getHBSession();
/* 327 */     String aac079 = dto.getAac079().toString();
/* 328 */     Query query = sess.createQuery("from Ic04 a where a.aac079=:aac079 and a.eac075='2' order by a.aaz266 desc");
/* 329 */     query.setString("aac079", aac079);
/* 330 */     List<Ic04> ic04Lst = query.list();
/* 331 */     if (ic04Lst != null && !ic04Lst.isEmpty()) {
/* 332 */       Ic04 ic04 = new Ic04();
/* 333 */       ic04 = ic04Lst.get(0);
/*     */       
/* 335 */       ic04.setAac076(dto.getAac076());
/* 336 */       ic04.setAac077(dto.getAac077());
/* 337 */       ic04.setAac078(dto.getAac078());
/* 338 */       ic04.setAac079(dto.getAac079());
/* 339 */       ic04.setAac080(dto.getAac080());
/* 340 */       ic04.setAae004(dto.getAae004());
/* 341 */       ic04.setEac071(dto.getEac071());
/* 342 */       ic04.setEac073(dto.getEac073());
/* 343 */       ic04.setEac075("2");
/* 344 */       sess.update(ic04);
/*     */     } else {
/* 346 */       Ic04 ic04 = new Ic04();
/* 347 */       ic04.setAaz266(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ266"))));
/* 348 */       ic04.setAac076(dto.getAac076());
/* 349 */       ic04.setAac077(dto.getAac077());
/* 350 */       ic04.setAac078(dto.getAac078());
/* 351 */       ic04.setAac079(dto.getAac079());
/* 352 */       ic04.setAac080(dto.getAac080());
/* 353 */       ic04.setAae004(dto.getAae004());
/* 354 */       ic04.setEac071(dto.getEac071());
/* 355 */       ic04.setEac073(dto.getEac073());
/* 356 */       ic04.setEac075("2");
/* 357 */       sess.save(ic04);
/*     */     } 
/*     */   }
/*     */   
/*     */   public MedTransinApplyDTO getMedTransinApplyDTO() {
/* 362 */     return this.medTransinApplyDTO;
/*     */   }
/*     */   
/*     */   public void setMedTransinApplyDTO(MedTransinApplyDTO medTransinApplyDTO) {
/* 366 */     this.medTransinApplyDTO = medTransinApplyDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Kc05 getKc05() {
/* 377 */     return this.kc05;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setKc05(Kc05 kc05) {
/* 388 */     this.kc05 = kc05;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\xianshangylzy\ybzr\MedTransinApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
