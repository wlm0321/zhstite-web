/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMed;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class FillmedYearApplyBS
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public FillmedYearApplyBS() {}
/*     */   
/*     */   public FillmedYearApplyBS(Long aaz002) {
/*  41 */     this.sno = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Long, Long> getAae200AndAae030(Long aaz157) throws AppException {
/*  51 */     HBSession session = HBUtil.getHBSession();
/*  52 */     CommonQueryBS query = new CommonQueryBS();
/*  53 */     query.setConnection(session.connection());
/*  54 */     String sql = "select a.aae041,a.aae200 from Ac02 a,Ac20 b where a.aaz159 = b.aaz159 and b.aaz157 = " + aaz157;
/*  55 */     query.setQuerySQL(sql);
/*  56 */     Vector<?> vector = query.query();
/*  57 */     Iterator<?> iterator = vector.iterator();
/*  58 */     List<KeyAndValueDTO<Long, Long>> list = null;
/*  59 */     if (iterator.hasNext()) {
/*  60 */       list = new LinkedList<KeyAndValueDTO<Long, Long>>();
/*  61 */       KeyAndValueDTO<Long, Long> dto = new KeyAndValueDTO();
/*  62 */       while (iterator.hasNext()) {
/*  63 */         HashMap tmp = (HashMap)iterator.next();
/*  64 */         if (tmp.get("aae041") == null) {
/*  65 */           dto.setKey(null);
/*     */         } else {
/*  67 */           dto.setKey(Long.valueOf(tmp.get("aae041").toString()));
/*  68 */         }  if (tmp.get("aae200") == null) {
/*  69 */           dto.setValue(Long.valueOf(0L));
/*     */         } else {
/*  71 */           dto.setValue(Long.valueOf(tmp.get("aae200").toString()));
/*  72 */         }  list.add(dto);
/*     */       } 
/*     */     } 
/*  75 */     return list.get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getMedicalAccounMonths(Long aac001) throws Exception {
/*  86 */     Integer month = Integer.valueOf(0);
/*  87 */     HBSession session = HBUtil.getHBSession();
/*  88 */     Long aaz159 = ((ArchiveregDTO.ArchiveInsurePara)(new PersonnelInsuranceBS()).getPersonnelInsuranceInfo(aac001, "1", null, "20").get(0)).getAaz159();
/*     */     
/*  90 */     Query monthQuery = session.createQuery("select sum(a.eac003) from Ac43 a where a.aae078 <> '0' and eac002<>'4' and a.aae140 = '20' and  a.aaz159 =:aaz159 ");
/*  91 */     monthQuery.setLong("aaz159", aaz159.longValue());
/*  92 */     List<Long> monthList = monthQuery.list();
/*  93 */     if (monthList == null) {
/*  94 */       month = Integer.valueOf(0);
/*  95 */     } else if (monthList != null && monthList.size() <= 0) {
/*  96 */       month = Integer.valueOf(0);
/*     */     }
/*  98 */     else if (monthList.get(0) != null) {
/*  99 */       month = Integer.valueOf(((Long)monthList.get(0)).intValue());
/*     */     } 
/*     */     
/* 102 */     if (month.intValue() < 0) {
/* 103 */       month = Integer.valueOf(0);
/*     */     }
/* 105 */     Query query = session.createQuery("select nvl(a.aic001,0) from Ac02 a where a.aac008 = '1' and a.aae140 = '20' and  a.aac001 =:aac001 ");
/* 106 */     query.setLong("aac001", aac001.longValue());
/* 107 */     List<Long> list = query.list();
/* 108 */     if (list == null)
/* 109 */       return month; 
/* 110 */     if (list != null && list.size() <= 0) {
/* 111 */       return month;
/*     */     }
/* 113 */     return Integer.valueOf(month.intValue() + ((Long)list.get(0)).intValue());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getCollectMonths(Long aac001) throws AppException {
/* 124 */     HBSession session = HBUtil.getHBSession();
/* 125 */     Query query = session.createQuery("select nvl(sum(b.eac003),0) from Ac43 a, Ac52 b, Ac02 c where a.aaz223=b.aaz223 and a.aac001=:aac001 and a.aae140='20' and b.eac074<>'0' and a.aaz159=c.aaz159 and a.aac001=c.aac001 and a.aae140=c.aae140 and c.aac008='1'");
/*     */ 
/*     */     
/* 128 */     query.setLong("aac001", aac001.longValue());
/* 129 */     List<Long> list = query.list();
/* 130 */     return list.get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab454(Long aaz001) throws AppException {
/* 141 */     HBSession session = HBUtil.getHBSession();
/* 142 */     Query query = session.createQuery("select a.aab454 from Ab01 a where a.aaz001=:aaz001");
/* 143 */     query.setLong("aaz001", aaz001.longValue());
/* 144 */     List<String> list = query.list();
/* 145 */     if (list.size() <= 0) {
/* 146 */       throw new AppException("鏈壘鍒拌鍗曚綅锛?);
/*     */     }
/* 148 */     return list.get(0);
/*     */   }
/*     */   
/*     */   public void save(List<Ac45DTO> list) throws AppException {
/* 152 */     HBSession session = HBUtil.getHBSession();
/* 153 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 154 */     Long aaz308 = null;
/* 155 */     if (list == null || list.isEmpty())
/*     */       return; 
/* 157 */     for (int i = 0; i < list.size(); i++) {
/* 158 */       eventDto.setAaz002(this.sno);
/* 159 */       eventDto.setAaz309("AC45");
/* 160 */       Ac45 ac45 = new Ac45();
/*     */       
/* 162 */       if (((Ac45DTO)list.get(i)).getAab033().equalsIgnoreCase("2") && ((Ac45DTO)list.get(i)).getEzd001().equalsIgnoreCase("29") && ((Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20033")) {
/* 163 */         ((Ac45DTO)list.get(i)).setEzd001("20");
/*     */       }
/*     */       
/*     */       try {
/* 167 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 168 */       } catch (Exception e) {
/* 169 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */       } 
/* 171 */       ((Ac45DTO)list.get(i)).setAaz308(aaz308);
/* 172 */       CopyEventBeanExtends.copy(list.get(i), ac45);
/* 173 */       session.save(ac45);
/*     */     } 
/* 175 */     session.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(SubsequentCollectionCalculateIntFace ifs) throws AppException {
/* 180 */     Query query = HBUtil.getHBSession().createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 181 */     query.setLong("aaz002", this.sno.longValue());
/* 182 */     List<Aa50> listAa50 = query.list();
/* 183 */     if (listAa50.size() <= 0) {
/*     */       return;
/*     */     }
/* 186 */     List<Ac45> list = new ArrayList<Ac45>();
/* 187 */     for (int i = 0; i < listAa50.size(); i++) {
/* 188 */       Aa50 aa50 = listAa50.get(i);
/* 189 */       if (aa50.getAaz309().equalsIgnoreCase("AC45"))
/* 190 */         list.addAll(getAc45(aa50.getAaz308())); 
/*     */     } 
/* 192 */     (new StaffFillMed()).audit(list, ifs);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac45> getAc45(Long aaz308) throws AppException {
/* 197 */     HBSession session = HBUtil.getHBSession();
/* 198 */     Query query = session.createQuery("from Ac45 where aaz308=:aaz308");
/* 199 */     query.setLong("aaz308", aaz308.longValue());
/* 200 */     List<Ac45> list = new ArrayList<Ac45>();
/* 201 */     list = query.list();
/* 202 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void printFillYear(Long businessID) throws AppException {
/* 212 */     HBSession session = HBUtil.getHBSession();
/* 213 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 214 */     query.setLong("aaz002", businessID.longValue());
/* 215 */     List<Aa50> listAa50 = query.list();
/* 216 */     if (listAa50.size() <= 0) {
/* 217 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 219 */     Ac45 ac45 = (Ac45)session.get(Ac45.class, ((Aa50)listAa50.get(0)).getAaz308());
/* 220 */     if (ac45 == null) {
/* 221 */       throw new AppException("鎵句笉鍒拌ˉ缂翠簨浠朵俊鎭?");
/*     */     }
/* 223 */     if (ac45.getAab033().equals("1") && ac45.getEaa035().equalsIgnoreCase("2")) {
/* 224 */       PrintManager.addBillPrint("YW01010044", "", "sno " + businessID + " xz " + "*", true, 1);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void printFill(Long businessID) throws AppException {
/* 235 */     HBSession session = HBUtil.getHBSession();
/* 236 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 237 */     query.setLong("aaz002", businessID.longValue());
/* 238 */     List<Aa50> listAa50 = query.list();
/* 239 */     if (listAa50.size() <= 0) {
/* 240 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 242 */     Ac45 ac45 = (Ac45)session.get(Ac45.class, ((Aa50)listAa50.get(0)).getAaz308());
/* 243 */     if (ac45 == null) {
/* 244 */       throw new AppException("鎵句笉鍒拌ˉ缂翠簨浠朵俊鎭?");
/*     */     }
/* 246 */     if (ac45.getAab033().equals("3") && ac45.getEaa035().equalsIgnoreCase("2") && (ac45.getAae140().equals("10") || ac45.getAae140().equals("11")))
/* 247 */       if (ac45.getAaa121().equalsIgnoreCase("A20057") || ac45.getAaa121().equalsIgnoreCase("A20058")) {
/* 248 */         PrintManager.addBillPrint("YW01010013", "", "sno " + businessID, true, 1);
/*     */       } else {
/* 250 */         PrintManager.addBillPrint("YW01010018", "", "sno " + businessID, true, 1);
/*     */       }  
/* 252 */     if (ac45.getAab033().equals("1") && ac45.getEaa035().equalsIgnoreCase("2")) {
/* 253 */       PrintManager.addBillPrint("YW01010044", "", "sno " + businessID + " xz " + "*", true, 1);
/*     */     }
/*     */   }
/*     */   
/*     */   public Long getSno() {
/* 258 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void setSno(Long sno) {
/* 262 */     this.sno = sno;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\FillmedYearApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
