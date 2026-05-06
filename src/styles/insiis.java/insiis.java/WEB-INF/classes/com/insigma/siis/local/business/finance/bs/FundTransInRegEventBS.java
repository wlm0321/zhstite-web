/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.entity.VAa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad54DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad55DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInDetailDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.InterfaceEvent;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad54;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad55;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad91;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FundTransInRegEventBS
/*     */   extends BSSupport
/*     */   implements InterfaceEvent
/*     */ {
/*     */   private Ad54DTO ad54DTO;
/*     */   private Long aaz308;
/*     */   
/*     */   public FundTransInRegEventBS() {}
/*     */   
/*     */   public FundTransInRegEventBS(Ad54DTO ad54DTO) {
/*  69 */     this.ad54DTO = ad54DTO;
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
/*     */   public void audit(long eventId) throws AppException {
/*  81 */     load(eventId);
/*  82 */     HBSession session = HBUtil.getHBSession();
/*  83 */     Aa50 aa50 = (Aa50)session.load(Aa50.class, Long.valueOf(eventId));
/*     */     
/*  85 */     String json = null;
/*  86 */     InnerAd54 ad54 = new InnerAd54(this, null);
/*  87 */     ad54.setAaz002(aa50.getAaz002());
/*  88 */     ad54.setAae002((new SysCal()).getOpym());
/*  89 */     ad54.setAab033("3");
/*  90 */     ad54.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  91 */     ad54.setAaa121(getAd54DTO().getAaa121());
/*  92 */     ad54.setAae022(this.ad54DTO.getEad041());
/*  93 */     ad54.setEad138(getAd54DTO().getEad138());
/*  94 */     ad54.setEad018(this.ad54DTO.getEad041());
/*  95 */     if (ad54.getAaa121().equalsIgnoreCase("D10031"))
/*  96 */       ad54.setAab019("90"); 
/*  97 */     Query query = session.createQuery("select a from VAa10  a where a.id.aaa100 = 'EAD134' and a.id.aaa102 =:aaa102");
/*  98 */     query.setString("aaa102", getAd54DTO().getEad134());
/*  99 */     List<VAa10> list = query.list();
/* 100 */     if (!((VAa10)list.get(0)).getAaa105().equals("500003")) {
/* 101 */       ad54.setAaa157(((VAa10)list.get(0)).getAaa105());
/* 102 */       ad54.setAae140(ad54.getAaa157().substring(0, 2));
/* 103 */       json = String.valueOf(JSONObject.fromObject(ad54).toString()) + ";" + 
/* 104 */         JSONArray.fromObject(ad54) + ";" + JSONObject.fromObject(ad54).toString();
/* 105 */       FinanceInterface fi = new FinanceInterface();
/* 106 */       KeyAndValueDTO<HBSession, String> dto = fi.financeInterface(json);
/* 107 */       ((HBSession)dto.getKey()).flush();
/* 108 */       JSONObject obj = JSONObject.fromObject(dto.getValue());
/* 109 */       Long ead001 = Long.valueOf(obj.getLong("ead001"));
/* 110 */       financeArriveAccount((HBSession)dto.getKey(), Long.valueOf(eventId), ead001);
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
/*     */   public void financeArriveAccount(HBSession session, Long aaz308, Long ead001) throws AppException {
/* 124 */     CallableStatement proc = null;
/*     */ 
/*     */     
/*     */     try {
/* 128 */       proc = session.connection().prepareCall("{ call SBP_FINANCE.p_Finacefundtransin(?,?,?,?) }");
/* 129 */       proc.setLong(1, aaz308.longValue());
/* 130 */       proc.setLong(2, ead001.longValue());
/* 131 */       proc.registerOutParameter(3, 4);
/* 132 */       proc.registerOutParameter(4, 12);
/* 133 */       proc.execute();
/* 134 */       int ret = proc.getInt(3);
/* 135 */       String msg = proc.getString(4);
/* 136 */       if (ret == -1)
/* 137 */         throw new AppException("璋冪敤璐㈠姟鍒拌处澶辫触!" + msg); 
/* 138 */     } catch (Exception e) {
/* 139 */       throw new AppException("璋冪敤璐㈠姟鍒拌处澶辫触!", e);
/*     */     } finally {
/*     */       try {
/* 142 */         proc.close();
/*     */       }
/* 144 */       catch (SQLException e) {
/* 145 */         throw new AppException("璋冪敤璐㈠姟鍒拌处澶辫触!", e);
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
/*     */ 
/*     */   
/*     */   public void load(long eventId) throws AppException {
/* 313 */     HBSession session = HBUtil.getHBSession();
/* 314 */     Ad54 ad54 = (Ad54)session.load(Ad54.class, Long.valueOf(eventId));
/* 315 */     if (this.ad54DTO == null)
/* 316 */       this.ad54DTO = new Ad54DTO(); 
/* 317 */     BeanUtil.propertyCopy(ad54, this.ad54DTO);
/* 318 */     Query query = session.createQuery("select a from Ad55 a where a.aaz308 = " + eventId);
/* 319 */     List<Ad55> list = query.list();
/* 320 */     List<Ad55DTO> ad55DTOList = new LinkedList<Ad55DTO>();
/* 321 */     for (int i = 0; i < list.size(); i++) {
/* 322 */       Ad55DTO ad55DTO = new Ad55DTO();
/* 323 */       BeanUtil.propertyCopy(list.get(i), ad55DTO);
/* 324 */       ad55DTOList.add(ad55DTO);
/*     */     } 
/* 326 */     this.ad54DTO.setAd55DTOList(ad55DTOList);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save() throws AppException {
/* 337 */     Ad54 ad54 = new Ad54();
/* 338 */     HBSession session = HBUtil.getHBSession();
/* 339 */     BeanUtil.propertyCopy(this.ad54DTO, ad54);
/* 340 */     if (ad54.getAaz308().longValue() == 0L) {
/* 341 */       BusinessEventDTO eventDto = new BusinessEventDTO();
/* 342 */       eventDto.setAaz002(this.ad54DTO.getSno());
/* 343 */       eventDto.setAaz309("AD54");
/*     */       try {
/* 345 */         this.aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 346 */       } catch (Exception e) {
/* 347 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */       } 
/* 349 */       ad54.setAaz308(this.aaz308);
/* 350 */       session.save(ad54);
/*     */     } else {
/* 352 */       session.update(ad54);
/*     */     } 
/* 354 */     for (int i = 0; i < this.ad54DTO.getAd55DTOList().size(); i++) {
/* 355 */       Ad55 ad55 = new Ad55();
/* 356 */       BeanUtil.propertyCopy(this.ad54DTO.getAd55DTOList().get(i), ad55);
/* 357 */       ad55.setAaz308(ad54.getAaz308());
/* 358 */       if (ad55.getEad137().longValue() == 0L) {
/* 359 */         String ead137 = HBUtil.getSequence("SQ_EAD137");
/* 360 */         ad55.setEad137(Long.valueOf(ead137));
/* 361 */         ad55.setEad164("0");
/*     */       } 
/* 363 */       session.saveOrUpdate(ad55);
/* 364 */       Query ad91query = session.createQuery("from Ad91 a where a.aaz308=:aaz308");
/* 365 */       ad91query.setLong("aaz308", ((Ad55DTO)this.ad54DTO.getAd55DTOList().get(i)).getAaz308().longValue());
/* 366 */       List<Ad91> ad91list = ad91query.list();
/* 367 */       if (ad91list.size() > 0) {
/* 368 */         Ad91 ad91 = new Ad91();
/* 369 */         ad91 = ad91list.get(0);
/* 370 */         ad91.setEad164("1");
/* 371 */         session.update(ad91);
/*     */       } 
/*     */     } 
/* 374 */     session.flush();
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
/*     */   public List<FundTransInDetailDTO> fundTransInDetail(String ead134, String aaa121, String ead164, String aac003) throws AppException {
/* 388 */     HBSession session = HBUtil.getHBSession();
/* 389 */     CommonQueryBS query = new CommonQueryBS();
/* 390 */     query.setConnection(session.connection());
/* 391 */     List<FundTransInDetailDTO> list = null;
/* 392 */     StringBuffer buff = new StringBuffer();
/* 393 */     buff.append("Select a.aaz308,a.aaa121,a.ead134,a.ead041,a.ead138,a.ead014,a.ead131,b.ead137,b.aac003,b.aaa157,b.ead041 ead041_s ,b.aae135,b.ead164 From Ad54 a,Ad55 b Where a.aaz308 = b.aaz308 ");
/*     */ 
/*     */     
/* 396 */     if (ead134 != null && !ead134.trim().equals("")) {
/* 397 */       ead134 = ead134.replaceAll("'", "'");
/* 398 */       buff.append(" and a.ead134 ='" + ead134 + "'");
/*     */     } 
/* 400 */     if (aaa121 != null && !aaa121.trim().equals("")) {
/* 401 */       aaa121 = aaa121.replaceAll("'", "'");
/* 402 */       buff.append(" and a.aaa121 ='" + aaa121 + "'");
/*     */     } 
/* 404 */     if (ead164 != null && !ead164.trim().equals("")) {
/* 405 */       ead164 = ead164.replaceAll("'", "'");
/* 406 */       buff.append(" and b.ead164 ='" + ead164 + "'");
/*     */     } 
/* 408 */     if (aac003 != null && !aac003.trim().equals("")) {
/* 409 */       aac003 = aac003.replaceAll("'", "'");
/* 410 */       buff.append(" and b.aac003 ='" + aac003 + "'");
/*     */     } 
/* 412 */     query.setQuerySQL(buff.toString());
/* 413 */     Vector<?> vector = query.query();
/* 414 */     Iterator<?> iterator = vector.iterator();
/* 415 */     if (iterator.hasNext()) {
/* 416 */       list = new ArrayList<FundTransInDetailDTO>();
/* 417 */       while (iterator.hasNext()) {
/* 418 */         FundTransInDetailDTO dto = new FundTransInDetailDTO();
/* 419 */         HashMap tmp = (HashMap)iterator.next();
/* 420 */         Ad55DTO ad55Dto = new Ad55DTO();
/* 421 */         CopyIgnoreProperty.copyHashMap(tmp, ad55Dto);
/* 422 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 423 */         dto.setDto(ad55Dto);
/* 424 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 427 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aae140) throws AppException {
/*     */     String sql;
/* 438 */     List<KeyAndValueDTO<String, String>> list = null;
/* 439 */     aae140 = aae140.replaceAll("'", "'");
/* 440 */     HBSession session = HBUtil.getHBSession();
/* 441 */     CommonQueryBS query = new CommonQueryBS();
/* 442 */     query.setConnection(session.connection());
/*     */     
/* 444 */     if (aae140.equals("20")) {
/* 445 */       sql = "select a.aaa102,a.aaa103 from v_aa10 a where a.aaa100 ='EAD134' and a.aaa102='2003' and Sbp_Public.f_Isbeingintersection('" + aae140 + "',substr(a.aaa105,1,2),',') = 1 order by aaa102 ";
/*     */     } else {
/* 447 */       sql = "select a.aaa102,a.aaa103 from v_aa10 a where a.aaa100 ='EAD134' and a.aaa102<>'2003' and Sbp_Public.f_Isbeingintersection('" + aae140 + "',substr(a.aaa105,1,2),',') = 1 order by aaa102 ";
/*     */     } 
/* 449 */     query.setQuerySQL(sql);
/* 450 */     Vector<?> vector = query.query();
/* 451 */     Iterator<?> iterator = vector.iterator();
/* 452 */     if (iterator.hasNext()) {
/* 453 */       list = new LinkedList<KeyAndValueDTO<String, String>>();
/* 454 */       while (iterator.hasNext()) {
/* 455 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 456 */         HashMap tmp = (HashMap)iterator.next();
/* 457 */         dto.setKey(tmp.get("aaa102").toString());
/* 458 */         dto.setValue(tmp.get("aaa103").toString());
/* 459 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 462 */     return list;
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
/*     */   public boolean checkdetails(String parm, String aac003, Double ead041) throws AppException {
/* 474 */     HBSession session = HBUtil.getHBSession();
/* 475 */     Query query = session.createQuery("from Ad54 a,Ad55 b where a.aaz308=b.aaz308 and b.aac003=:aac003 and b.ead041=:ead041 and Sbp_Public.f_Isbeingintersection('" + 
/* 476 */         parm + "',a.aaa121,',') =1 ");
/* 477 */     query.setString("aac003", aac003);
/* 478 */     query.setDouble("ead041", ead041.doubleValue());
/* 479 */     List<?> list = query.list();
/* 480 */     if (list.size() <= 0) {
/* 481 */       return true;
/*     */     }
/* 483 */     return false;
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
/*     */   public void updateAd55(Long ead137, String ead164) throws AppException {
/* 497 */     HBSession session = HBUtil.getHBSession();
/* 498 */     Ad55 ad55 = (Ad55)session.load(Ad55.class, ead137);
/* 499 */     ad55.setEad164(ead164);
/* 500 */     session.update(ad55);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ad54DTO getAd54DTO() {
/* 507 */     return this.ad54DTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz308() {
/* 514 */     return this.aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAd54DTO(Ad54DTO newVal) {
/* 523 */     this.ad54DTO = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkAc43(Long aae041, Long aae042, String aae140, Long aac001) throws AppException {
/* 532 */     HBSession session = HBUtil.getHBSession();
/* 533 */     CommonQueryBS query = new CommonQueryBS();
/* 534 */     query.setConnection(session.connection());
/*     */     
/* 536 */     String sql = "select b.aae003 from ac02 a,ac43 b where a.aaz159=b.aaz159 and a.aac001=" + aac001 + " and a.aae140='" + aae140 + "' and b.aae017='0' and b.eac002='0' and b.aae003>=" + aae041 + " and b.aae003<=" + aae042 + " order by b.aae003";
/* 537 */     query.setQuerySQL(sql);
/* 538 */     Vector<?> vector = query.query();
/* 539 */     Iterator<?> iterator = vector.iterator();
/* 540 */     String time = "";
/* 541 */     if (iterator.hasNext()) {
/* 542 */       while (iterator.hasNext()) {
/* 543 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 544 */         HashMap tmp = (HashMap)iterator.next();
/* 545 */         String tt = tmp.get("aae003").toString();
/* 546 */         time = String.valueOf(time) + tt + ",";
/*     */       } 
/* 548 */       return time;
/*     */     } 
/* 550 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FundTransInRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
