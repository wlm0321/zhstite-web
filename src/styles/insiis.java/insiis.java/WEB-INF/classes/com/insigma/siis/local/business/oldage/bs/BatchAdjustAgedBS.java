/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace2;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ public class BatchAdjustAgedBS extends BSSupport implements IEvent {
/*  29 */   private List<BenefitBatchAdjustItemDTO> items = new ArrayList<BenefitBatchAdjustItemDTO>(); private BatchAdjustSaveDTO batchAdjustSaveDTO;
/*     */   
/*     */   public BatchAdjustSaveDTO getBatchAdjustSaveDTO() {
/*  32 */     return this.batchAdjustSaveDTO;
/*     */   }
/*     */   
/*     */   public void setBatchAdjustSaveDTO(BatchAdjustSaveDTO batchAdjustSaveDTO) {
/*  36 */     this.batchAdjustSaveDTO = batchAdjustSaveDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitBatchAdjustItemDTO> getItems() {
/*  40 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitBatchAdjustItemDTO> items) {
/*  44 */     this.items = items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static BatchAdjustQueryDTO getSignFromString(String str, int postion) throws AppException {
/*  50 */     BatchAdjustQueryDTO dto = new BatchAdjustQueryDTO();
/*     */     
/*  52 */     int pos1 = str.indexOf("ac61.a", postion);
/*  53 */     int pos2 = str.indexOf("tz", postion + 1);
/*     */     
/*  55 */     if (pos1 >= 0 && pos2 >= 0 && pos2 > pos1) {
/*  56 */       String sign = str.substring(pos1 + 6, pos2);
/*  57 */       dto.setStr(sign);
/*  58 */       dto.setPos(pos2);
/*     */     } 
/*  60 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInfoDTO> loadPersons(String eae003, String eae031) throws AppException {
/*  67 */     SysCal syscal = new SysCal();
/*     */     
/*  69 */     int temp_date = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/*     */     
/*  71 */     StringBuffer sb = new StringBuffer();
/*  72 */     sb.append("select ac01.aac001,ac60.aaz001,ac01.eac001,ac01.aac003,ac01.aac004,ac01.aae135,ac01.aac007,ac61.txgz aae019,nvl((select decode(nvl(ac61.eac046,0),0,0,decode(aae140,'11',ac61.eac046,ac61.eac046-119)) from ic10 where aac001=ac01.aac001 and aic161='10'),0)+nvl((select decode(nvl(ac61.eac046,0),0,0,decode(aae140,'11',ac61.eac046,ac61.eac046-110.5)) from ic10 where aac001=ac01.aac001 and aic161='28'),0)+nvl((select aae019 from lxry where aac001=ac01.aac001),0) eac046,nvl((select aac156 from ac10 where aac001=ac01.aac001 and aac155='ZFY100'),0) zfy100,ac60.eae007,ab01.aab001,ae10.aab004 from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,(select c.aac001,c.eae003,sum(a.aae019) txgz,sum(decode(b.eae050,'1',a.aae019,0)) eac046");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  81 */     BatchAdjustQueryDTO dto = getSignFromString(eae031, 0);
/*  82 */     while (dto.getStr() != null) {
/*  83 */       sb.append(",sum(decode(a.aaa036,'" + dto.getStr() + "',a.aae019,0)) a" + dto.getStr() + "tz");
/*  84 */       int pos = dto.getPos();
/*  85 */       dto = getSignFromString(eae031, pos);
/*     */     } 
/*  87 */     sb.append(" from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='" + eae003 + "' and " + temp_date + ">=a.aae041 and (" + temp_date + "<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61,");
/*     */     
/*  89 */     if (eae003.equals("30")) {
/*  90 */       sb.append("Lc01 lc01 where ");
/*  91 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=lc01.aac001 and ac60.eae003='");
/*  92 */       sb.append(eae003);
/*  93 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/*     */     }
/*  95 */     else if (eae003.equals("11")) {
/*  96 */       sb.append("Ic10 ic10 where ");
/*     */       
/*  98 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ic10.aae140='");
/*  99 */       sb.append(eae003);
/* 100 */       sb.append("' and ac60.eae003='");
/* 101 */       sb.append(eae003);
/* 102 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/* 103 */     } else if (eae003.equals("10") || eae003.equals("13") || eae003.equals("16")) {
/* 104 */       sb.append("Ic10 ic10,Ab03 ab03 where ");
/*     */       
/* 106 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ic10.aae140='");
/* 107 */       sb.append(eae003);
/* 108 */       sb.append("' and ac60.eae003='");
/* 109 */       sb.append(eae003);
/* 110 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and ab01.aaz001=ab03.aaz001 and ab03.aaz312='AAA111' ");
/* 111 */     } else if (eae003.equals("12")) {
/* 112 */       sb.append("Icn2 icn2 where ");
/* 113 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=icn2.aac001 and ac60.eae003='");
/* 114 */       sb.append(eae003);
/* 115 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/*     */     } else {
/* 117 */       sb.append("Ac62 ac62 where ");
/* 118 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ac62.aac001 and ac60.eae003='");
/* 119 */       sb.append(eae003);
/* 120 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/*     */     } 
/* 122 */     if (eae031 != null && !eae031.trim().equals("")) {
/* 123 */       sb.append("and ");
/* 124 */       sb.append(eae031);
/*     */     } 
/* 126 */     sb.append(" order by ab01.aab001,ac01.eac001");
/* 127 */     System.out.println(sb);
/* 128 */     List<PersonInfoDTO> items = new ArrayList<PersonInfoDTO>();
/* 129 */     PersonInfoDTO personInfoDTO = null;
/*     */     
/* 131 */     CommonQueryBS query = new CommonQueryBS();
/*     */     
/* 133 */     HBSession sess = HBUtil.getHBSession();
/* 134 */     query.setConnection(sess.connection());
/* 135 */     query.setQuerySQL(sb.toString());
/* 136 */     Vector<?> vector = query.query();
/* 137 */     Iterator<?> iterator = vector.iterator();
/* 138 */     while (iterator.hasNext()) {
/* 139 */       HashMap tmp = (HashMap)iterator.next();
/* 140 */       personInfoDTO = new PersonInfoDTO();
/* 141 */       CopyIgnoreProperty.copyHashMap(tmp, personInfoDTO);
/* 142 */       items.add(personInfoDTO);
/*     */     } 
/*     */     
/* 145 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 160 */     HBSession sess = HBUtil.getHBSession();
/* 161 */     Ace2 ace2 = new Ace2();
/* 162 */     BeanUtil.propertyCopy(this.batchAdjustSaveDTO, ace2);
/* 163 */     ace2.setEae022(Long.valueOf(0L));
/* 164 */     ace2.setAaa036("111806");
/* 165 */     ace2.setEae030(Double.valueOf(0.0D));
/* 166 */     sess.save(ace2);
/*     */     
/* 168 */     for (BenefitBatchAdjustItemDTO dto : this.items) {
/* 169 */       Ace3Id id = new Ace3Id();
/* 170 */       BeanUtil.propertyCopy(dto, id);
/* 171 */       Ace3 ace3 = new Ace3();
/* 172 */       ace3.setId(id);
/* 173 */       ace3.setEae034(dto.getEae034());
/* 174 */       sess.save(ace3);
/*     */     } 
/*     */     
/* 177 */     sess.flush();
/*     */ 
/*     */     
/* 180 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 183 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAY.P_BenefitAdj(?) }");
/* 184 */       proc.setLong(1, this.batchAdjustSaveDTO.getAaz308().longValue());
/* 185 */       proc.execute();
/* 186 */     } catch (Exception e) {
/* 187 */       throw new AppException("寰呴亣鎵归噺璋冩暣澶辫触", e);
/*     */     } 
/*     */     
/* 190 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BatchAdjustAgedBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
