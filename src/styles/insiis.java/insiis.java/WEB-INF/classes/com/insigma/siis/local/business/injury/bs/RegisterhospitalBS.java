/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.injury.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.EgDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.EgressHospitalizeDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc42;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RegisterhospitalBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private Long aaz308;
/*     */   private List<Kc41> kc41List;
/*     */   
/*     */   public void goBack(EgressHospitalizeDTO eBS) throws AppException {
/*  33 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  35 */     Query query = sess
/*  36 */       .createQuery("from Kc41 a where a.aae140='30' and a.aaz267=:aaz267");
/*  37 */     query.setLong("aaz267", eBS.getAaz267().longValue());
/*  38 */     List<Kc41> kc41Lst = query.list();
/*  39 */     Kc41 kc41 = kc41Lst.get(0);
/*  40 */     kc41.setAae016("2");
/*  41 */     kc41.setAae011(
/*  42 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  43 */     kc41.setAae036(HBUtil.getSysdate());
/*  44 */     sess.update(kc41);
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
/*     */   public Long saveInfo1(EgressHospitalizeDTO ehDTO) throws NumberFormatException, AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     Long aaz267 = null;
/*     */     
/*  61 */     Kc41 kc41 = new Kc41();
/*  62 */     CopyIgnoreProperty.copy(ehDTO, kc41);
/*  63 */     if (kc41.getAae031() == null) {
/*  64 */       kc41.setAae031(new Long(99999999L));
/*     */     }
/*     */     
/*  67 */     kc41.setAka084("0");
/*  68 */     kc41.setAae140("30");
/*  69 */     kc41.setEae020("30");
/*     */     
/*     */     try {
/*  72 */       MedicalCommonBS.checkqualification(kc41.getAac001(), kc41.getAae140(), DateUtil.stringToDate(ehDTO.getAae030(), "yyyy-MM-dd"));
/*  73 */     } catch (Exception e) {
/*  74 */       throw new AppException("娌℃湁鎵惧埌寰呴亣淇℃伅~璇锋牳瀹烇紒");
/*     */     } 
/*  76 */     kc41.setAaa027("330400");
/*  77 */     kc41.setAae127(DateUtil.sysDateToNum());
/*  78 */     kc41.setAae011(
/*  79 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  80 */     kc41.setAae036(HBUtil.getSysdate());
/*  81 */     kc41.setAae016("1");
/*  82 */     kc41.setAae030(DateUtil.strDateToNum(ehDTO.getAae030()));
/*     */     
/*  84 */     kc41.setAae127(DateUtil.sysDateToNum());
/*  85 */     this.aaz308 = kc41.getAaz308();
/*  86 */     kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/*  87 */     aaz267 = kc41.getAaz267();
/*  88 */     sess.save(kc41);
/*     */     
/*  90 */     Kc42 kc42 = new Kc42();
/*  91 */     kc42.setAaz286(ehDTO.getAaz286());
/*  92 */     kc42.setAac001(ehDTO.getAac001());
/*  93 */     kc42.setAaz294(ehDTO.getAaz294());
/*  94 */     kc42.setAka120(ehDTO.getAka120());
/*  95 */     kc42.setAka121(ehDTO.getAka121());
/*  96 */     kc42.setAae140(kc41.getAae140());
/*  97 */     kc42.setAaz267(kc41.getAaz267());
/*  98 */     kc42.setEke072(ehDTO.getEke072());
/*  99 */     kc42.setAac001(ehDTO.getAac001());
/* 100 */     kc42.setAke014(DateUtil.strDateToNum(ehDTO.getAae030()));
/* 101 */     kc42.setAae190(ehDTO.getAae190());
/* 102 */     kc42.setAkc172(ehDTO.getAkc172());
/* 103 */     kc42.setAkb041(ehDTO.getAaz286().toString());
/* 104 */     kc42.setAke017(ehDTO.getAkb020());
/* 105 */     kc42.setAkf001(ehDTO.getAkf001());
/* 106 */     kc42.setAaa130(ehDTO.getAaa130());
/* 107 */     kc42.setAaa107("1");
/* 108 */     kc42.setAae013(ehDTO.getAae013());
/* 109 */     sess.save(kc42);
/* 110 */     return aaz267;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 119 */     HBSession sess = HBUtil.getHBSession();
/* 120 */     if (this.kc41List.size() <= 0) {
/* 121 */       throw new AppException("鏃犳帰浜插嚭宸簨浠?");
/*     */     }
/* 123 */     Kc41 kc41 = this.kc41List.get(0);
/* 124 */     kc41.setAae014(
/* 125 */         SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 126 */     kc41.setAae015(HBUtil.getSysdate());
/* 127 */     kc41.setAae016("1");
/* 128 */     sess.update(kc41);
/*     */   }
/*     */   
/*     */   public List<Kc41> getKc41List() {
/* 132 */     return this.kc41List;
/*     */   }
/*     */   
/*     */   public void setKc41List(List<Kc41> kc41List) {
/* 136 */     this.kc41List = kc41List;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 140 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 144 */     this.aaz308 = aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EgDTO isTheBody(Long aac001, String aae140) throws AppException, SQLException {
/* 152 */     EgDTO dto = new EgDTO();
/*     */     try {
/* 154 */       MedicalCommonBS.checkqualification(aac001, aae140, HBUtil.getSysdate());
/* 155 */     } catch (Exception e) {
/* 156 */       if (e instanceof AppException) {
/* 157 */         dto.setFlag(-1);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 162 */     StringBuffer sql = new StringBuffer();
/* 163 */     Long nowDate = DateUtil.sysDateToNum();
/* 164 */     if (aae140.equals("20")) {
/* 165 */       sql.append("from Kc41 a where a.aka083 in(32,35) and a.aae016='1'  and  a.aac001 = " + aac001);
/*     */     } else {
/* 167 */       sql.append("from Kc41 a where a.aka083 in('32','35') and a.aae016='1' and a.aac001 = " + aac001);
/* 168 */       sql.append(" and a.aae140='" + aae140 + "'");
/*     */     } 
/* 170 */     HBSession sess = HBUtil.getHBSession();
/* 171 */     Query query = sess.createQuery(sql.toString());
/* 172 */     List<?> queryList = query.list();
/* 173 */     if (queryList.size() != 0) {
/*     */       
/* 175 */       List<?> kc42List = null;
/* 176 */       if (aae140.equals("20")) {
/* 177 */         kc42List = sess
/* 178 */           .createQuery(
/* 179 */             "from Kc42 a,Kc41 b ,Kb01 c  where a.aaz286=c.aaz107 and b.aka083 in(32,35) and a.aac001=b.aac001 and a.aaz267=b.aaz267 and b.aae016='1' and b.aae140 in(20,24) and a.aac001=" + 
/* 180 */             aac001).list();
/*     */       } else {
/* 182 */         kc42List = sess
/* 183 */           .createQuery(
/* 184 */             "from Kc42 a,Kc41 b ,Kb01 c where a.aaz286=c.aaz107 and b.aka083 in(32,35) and b.aae016='1' and a.aac001=b.aac001 and a.aaz267=b.aaz267 and a.aac001=" + 
/* 185 */             aac001 + " and b.aae140=" + aae140).list();
/*     */       } 
/* 187 */       dto.setKc20List(kc42List);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 205 */     return dto;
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
/* 217 */     Query query = HBUtil.getHBSession().createQuery(
/* 218 */         "from Kc41 a where a.aae140='30' and a.aaz308=:aaz308");
/* 219 */     query.setLong("aaz308", aaz308.longValue());
/* 220 */     this.kc41List = query.list();
/*     */   }
/*     */   
/*     */   public Kc42 getKc20(Long aaz267) {
/* 224 */     Query query = HBUtil.getHBSession().createQuery(
/* 225 */         "from Kc42 a where a.aae140='30' and a.aaz267=:aaz267");
/* 226 */     query.setLong("aaz267", aaz267.longValue());
/* 227 */     return query.list().get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 232 */     return null;
/*     */   }
/*     */   public RetCodeDTO checkPatRelReg(CheckRegDTO chrDTO) throws AppException {
/* 235 */     HBSession sess = HBUtil.getHBSession();
/* 236 */     RetCodeDTO dto = new RetCodeDTO();
/* 237 */     dto.setL1(new Long(0L));
/*     */     
/* 239 */     String sql = new String();
/* 240 */     if (chrDTO.getAka083().equals("32")) {
/* 241 */       if (chrDTO.getAaz267() != null && !chrDTO.getAaz267().equals(""))
/*     */       {
/*     */         
/* 244 */         sql = " and a.aaz267<>" + chrDTO.getAaz267() + " ";
/*     */       }
/* 246 */       Query queryList1 = sess.createQuery("select count(*) from Kc41 a where a.aka083='32' and aka084='0' and a.aae016='1' and a.aae140='30' and  aac001=" + chrDTO.getAac001() + sql);
/* 247 */       long l1 = ((Long)queryList1.uniqueResult()).longValue();
/* 248 */       dto.setL1(Long.valueOf(l1));
/*     */     } 
/* 250 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\RegisterhospitalBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
