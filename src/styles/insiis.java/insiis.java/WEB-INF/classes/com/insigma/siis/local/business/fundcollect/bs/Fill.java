/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillCalculate;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.util.ReturnParameters;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Fill
/*     */   extends FillCalculate
/*     */ {
/*     */   private Long sno;
/*     */   private ReturnParameters<Long> rp;
/*     */   private List<Parameters> list;
/*     */   private List<Ac45> lists;
/*     */   
/*     */   private List<Ac45DTO> calculate(String aaa121, Parameters p, boolean flag, String eab026) throws AppException {
/*  60 */     List<Ac45DTO> lists = calculates(aaa121, Parameters.access$0(p), Parameters.access$1(p), Parameters.access$2(p), Parameters.access$3(p), Parameters.access$4(p), Parameters.access$5(p), Parameters.access$6(p), Parameters.access$7(p), Parameters.access$8(p), Parameters.access$9(p), Parameters.access$10(p), Parameters.access$11(p), flag, eab026);
/*  61 */     return lists;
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
/*     */   public Long save(String aaa121, List<Parameters> list, String eab026) throws AppException {
/*  75 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  76 */     logDto.setAaa121(aaa121);
/*     */     
/*     */     try {
/*  79 */       this.sno = BusinessLogBS.initializeBusLog(aaa121, "1");
/*  80 */     } catch (Exception e) {
/*  81 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  83 */     List<Ac45DTO> listac45dto = calculateExtends(aaa121, list, false, eab026);
/*  84 */     for (int i = 0; i < listac45dto.size(); i++) {
/*  85 */       Ac45DTO ac45dto = listac45dto.get(i);
/*  86 */       ac45dto.setSno(this.sno);
/*  87 */       save(ac45dto);
/*     */     } 
/*  89 */     return this.sno;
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
/*     */   public Long save(Long sno, String aaa121, List<Parameters> list, boolean flag, String eab026) throws AppException {
/* 102 */     List<Ac45DTO> listac45dto = calculateExtends(aaa121, list, flag, eab026);
/* 103 */     for (int i = 0; i < listac45dto.size(); i++) {
/* 104 */       Ac45DTO ac45dto = listac45dto.get(i);
/* 105 */       ac45dto.setSno(sno);
/* 106 */       save(ac45dto);
/*     */     } 
/* 108 */     return sno;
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
/*     */   public List<Ac45DTO> calculateExtends(String aaa121, List<Parameters> list, boolean flag, String eab026) throws AppException {
/* 124 */     List<Ac45DTO> listac45dto = null;
/* 125 */     if (list == null) {
/* 126 */       throw new AppException("涓汉鍙備繚淇℃伅涓嶈兘涓虹┖!");
/*     */     }
/* 128 */     listac45dto = new LinkedList<Ac45DTO>();
/* 129 */     for (Parameters p : list) {
/* 130 */       listac45dto.addAll(calculate(aaa121, p, flag, eab026));
/*     */     }
/* 132 */     return listac45dto;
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
/*     */   public Long save(String aaa121, List<Parameters> list, double adjust) throws AppException {
/* 145 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 146 */     logDto.setAaa121(aaa121);
/*     */     
/*     */     try {
/* 149 */       this.sno = BusinessLogBS.initializeBusLog(aaa121, "1");
/* 150 */     } catch (Exception e) {
/* 151 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 153 */     List<Ac45DTO> listac45dto = calculateExtends(aaa121, list, adjust, false, "0");
/* 154 */     for (int i = 0; i < listac45dto.size(); i++) {
/* 155 */       Ac45DTO ac45dto = listac45dto.get(i);
/* 156 */       ac45dto.setSno(this.sno);
/* 157 */       save(ac45dto);
/*     */     } 
/* 159 */     return this.sno;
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
/*     */   private List<Ac45DTO> calculateExtends(String aaa121, List<Parameters> list, double adjust, boolean flag, String eab026) throws AppException {
/* 172 */     List<Ac45DTO> listac45dto = null;
/* 173 */     if (list == null) {
/* 174 */       throw new AppException("涓汉鍙備繚淇℃伅涓嶈兘涓虹┖!");
/*     */     }
/* 176 */     listac45dto = new LinkedList<Ac45DTO>();
/* 177 */     for (Parameters p : list) {
/* 178 */       listac45dto.addAll(calculate(aaa121, p, adjust, flag, eab026));
/*     */     }
/* 180 */     return listac45dto;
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
/*     */   private List<Ac45DTO> calculate(String aaa121, Parameters p, double adjust, boolean flag, String eab026) throws AppException {
/* 194 */     List<Ac45DTO> listac45dto = calculates(aaa121, Parameters.access$0(p), Parameters.access$1(p), Parameters.access$2(p), Parameters.access$3(p), Parameters.access$4(p), Parameters.access$5(p), Parameters.access$6(p), Parameters.access$7(p), Parameters.access$8(p), Parameters.access$9(p), Parameters.access$10(p), Parameters.access$11(p), flag, eab026);
/* 195 */     if ((aaa121.equalsIgnoreCase("A20057") || aaa121.equalsIgnoreCase("A20058")) && Parameters.access$5(p).equalsIgnoreCase("10") && adjust != 0.0D && 
/* 196 */       listac45dto != null && listac45dto.size() > 0) {
/* 197 */       Ac45DTO ac45dto = new Ac45DTO();
/* 198 */       ac45dto.setAaa121(aaa121);
/* 199 */       ac45dto.setAaz001(((Ac45DTO)listac45dto.get(listac45dto.size() - 1)).getAaz001());
/* 200 */       ac45dto.setAac001(((Ac45DTO)listac45dto.get(listac45dto.size() - 1)).getAac001());
/* 201 */       ac45dto.setAaz157(((Ac45DTO)listac45dto.get(listac45dto.size() - 1)).getAaz157());
/* 202 */       ac45dto.setAab033(((Ac45DTO)listac45dto.get(listac45dto.size() - 1)).getAab033());
/* 203 */       ac45dto.setEaa035(((Ac45DTO)listac45dto.get(listac45dto.size() - 1)).getEaa035());
/*     */       
/* 205 */       ac45dto.setAaz314(Long.valueOf(0L));
/* 206 */       ac45dto.setAae140(Parameters.access$5(p));
/* 207 */       ac45dto.setEaz036(Parameters.access$1(p));
/* 208 */       ac45dto.setEaz037(Parameters.access$1(p));
/* 209 */       ac45dto.setEac003(Long.valueOf(0L));
/* 210 */       ac45dto.setAae020(Double.valueOf(adjust));
/* 211 */       ac45dto.setAae021(Double.valueOf(0.0D));
/* 212 */       ac45dto.setAae022(Double.valueOf(0.0D));
/* 213 */       ac45dto.setAae023(Double.valueOf(0.0D));
/* 214 */       ac45dto.setAae024(Double.valueOf(0.0D));
/* 215 */       ac45dto.setAae025(Double.valueOf(0.0D));
/* 216 */       ac45dto.setAae026(Double.valueOf(0.0D));
/* 217 */       ac45dto.setAae027(Double.valueOf(0.0D));
/* 218 */       ac45dto.setAae028(Double.valueOf(0.0D));
/* 219 */       ac45dto.setAae029(Double.valueOf(0.0D));
/* 220 */       ac45dto.setAaa115("82");
/*     */       
/* 222 */       listac45dto.add(ac45dto);
/*     */     } 
/*     */     
/* 225 */     return listac45dto;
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
/*     */   public List<Parameters> getParameterList(Long aae041, Long aae042, double aae180, Long aaz157, Long aaz159, String aae140, String aab033, Long eac003, String eaa035) throws AppException {
/* 375 */     if (this.list == null)
/* 376 */       this.list = new LinkedList<Parameters>(); 
/* 377 */     this.list.add(new Parameters(this, aae041, aae042, aae180, aaz157, aaz159, aae140, aab033, eac003, eaa035, null));
/* 378 */     return this.list;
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
/*     */   public List<Parameters> getParameterList(Long aae041, Long aae042, double aae180, Long aaz157, Long aaz159, String aae140, String aab033, Long eac003, Long aac001, Long aaz001, boolean status, String eaa035) throws AppException {
/* 401 */     if (this.list == null)
/* 402 */       this.list = new LinkedList<Parameters>(); 
/* 403 */     this.list.add(new Parameters(this, aae041, aae042, aae180, aaz157, aaz159, aae140, aab033, eac003, aac001, aaz001, status, eaa035, null));
/* 404 */     return this.list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<Ac45> myAudit(Long aaz308) throws AppException {
/* 413 */     load(aaz308);
/* 414 */     return getList();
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
/*     */   public double PayFeedTotal(Long aac001, String aae140, Long begin, Long end) throws AppException {
/* 429 */     double sum = 0.0D;
/* 430 */     if (aac001 == null || aac001.longValue() == 0L)
/* 431 */       throw new AppException("浜哄憳ID涓嶈兘绌?); 
/* 432 */     if (aae140 == null || aae140.equalsIgnoreCase(""))
/* 433 */       throw new AppException("闄╃绫诲瀷涓嶈兘绌?); 
/* 434 */     aae140 = aae140.replaceAll("'", "'");
/* 435 */     StringBuffer buff = new StringBuffer();
/* 436 */     buff.append("Select nvl(Sum(a.Aae020+a.Aae022),0.00) total From Ac43 a Where a.aaz159 In ( Select b.aaz159 From Ac02 b Where b.Aac001 = ");
/* 437 */     buff.append(aac001);
/* 438 */     buff.append(" And b.aae140 ='");
/* 439 */     buff.append(aae140);
/* 440 */     buff.append("' And  b.Aac008<> '1' )");
/* 441 */     if (begin != null && begin.longValue() != 0L && end != null && end.longValue() != 0L) {
/* 442 */       buff.append(" And a.aae003 Between ");
/* 443 */       buff.append(begin);
/* 444 */       buff.append(" and ");
/* 445 */       buff.append(end);
/*     */     } 
/* 447 */     if (begin != null && begin.longValue() != 0L && end == null && end.longValue() == 0L) {
/* 448 */       buff.append(" And a.aae003 >= ");
/* 449 */       buff.append(begin);
/*     */     } 
/* 451 */     if (begin == null && begin.longValue() == 0L && end != null && end.longValue() != 0L) {
/* 452 */       buff.append(" And a.aae003 <= ");
/* 453 */       buff.append(end);
/*     */     } 
/* 455 */     HBSession session = HBUtil.getHBSession();
/* 456 */     CommonQueryBS query = new CommonQueryBS();
/* 457 */     query.setConnection(session.connection());
/* 458 */     query.setQuerySQL(buff.toString());
/* 459 */     Vector<?> vector = query.query();
/* 460 */     Iterator<?> iterator = vector.iterator();
/* 461 */     if (iterator.hasNext()) {
/* 462 */       while (iterator.hasNext()) {
/* 463 */         HashMap tmp = (HashMap)iterator.next();
/* 464 */         sum = Double.valueOf(tmp.get("total").toString()).doubleValue();
/*     */       } 
/*     */     }
/* 467 */     return sum;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSno(Long sno) {
/* 476 */     this.sno = sno;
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
/*     */   public void audit() throws AppException {
/* 488 */     Query query = HBUtil.getHBSession().createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 489 */     query.setLong("aaz002", this.sno.longValue());
/* 490 */     List<Aa50> listAa50 = query.list();
/* 491 */     if (listAa50.size() <= 0) {
/* 492 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 494 */     this.lists = new ArrayList<Ac45>();
/* 495 */     for (int i = 0; i < listAa50.size(); i++) {
/* 496 */       Aa50 aa50 = listAa50.get(i);
/* 497 */       if (aa50.getAaz309().equalsIgnoreCase("AC45"))
/* 498 */         this.lists.addAll(myAudit(aa50.getAaz308())); 
/*     */     } 
/* 500 */     this.rp = new ReturnParameters();
/* 501 */     getRp().setParameterone(saveAc43(this.lists));
/*     */   }
/*     */ 
/*     */   
/*     */   public ReturnParameters<Long> getRp() {
/* 506 */     return this.rp;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\Fill.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
