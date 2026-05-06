/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka08;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.AllowanceDiseaseRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc47;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AllowanceDiseaseRegBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private Long aaz308;
/*     */   private List<Kc41> kc41List;
/*     */   
/*     */   public void saveInfo(AllowanceDiseaseRegDTO adrDTO) throws NumberFormatException, AppException {
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     if (adrDTO.getFlag().equals("1")) {
/*  37 */       if (adrDTO.getAaz267() == null) {
/*  38 */         Ka08 ka08 = sess.createQuery("from Ka08 where aka035=:aka035").setString("aka035", adrDTO.getAka121()).list().get(0);
/*     */         
/*  40 */         Kc41 kc41 = new Kc41();
/*  41 */         CopyIgnoreProperty.copy(adrDTO, kc41);
/*  42 */         if (kc41.getAae031() == null) {
/*  43 */           kc41.setAae031(new Long(99999999L));
/*     */         }
/*  45 */         kc41.setAka083("34");
/*  46 */         kc41.setAka084("0");
/*  47 */         HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */         try {
/*  49 */           tmp = MedicalCommonBS.getQualification(adrDTO.getAac001(), HBUtil.getSysdate());
/*  50 */         } catch (Exception e) {
/*  51 */           e.printStackTrace();
/*     */         } 
/*  53 */         kc41.setAae140((String)tmp.get(Integer.valueOf(1)));
/*  54 */         kc41.setAae127(DateUtil.sysDateToNum());
/*  55 */         kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  56 */         kc41.setAae036(HBUtil.getSysdate());
/*  57 */         kc41.setAae016("0");
/*  58 */         kc41.setAae030(DateUtil.strDateToNum(adrDTO.getAae030()));
/*  59 */         this.aaz308 = kc41.getAaz308();
/*  60 */         kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/*  61 */         sess.save(kc41);
/*     */         
/*  63 */         Kc47 kc47 = new Kc47();
/*  64 */         kc47.setEkz001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ001"))));
/*  65 */         kc47.setAaz267(kc41.getAaz267());
/*  66 */         kc47.setAac001(kc41.getAac001());
/*  67 */         kc47.setAae140(kc41.getAae140());
/*  68 */         kc47.setAka120(adrDTO.getAka121());
/*  69 */         kc47.setAka121(ka08.getEke070());
/*  70 */         kc47.setAkc030("2");
/*  71 */         kc47.setEka003(adrDTO.getEka003());
/*  72 */         kc47.setAae013(adrDTO.getAae013());
/*  73 */         kc47.setAae005(adrDTO.getAae005());
/*  74 */         sess.save(kc47);
/*     */       } else {
/*  76 */         List<Kc41> kc41List = sess.createQuery("from Kc41 a where aaz267=" + adrDTO.getAaz267()).list();
/*  77 */         Kc41 kc41 = kc41List.get(0);
/*  78 */         kc41.setAae030(DateUtil.strDateToNum(adrDTO.getAae030()));
/*  79 */         kc41.setAae031(DateUtil.strDateToNum(adrDTO.getAae031()));
/*  80 */         if (kc41.getAae030() == null) {
/*  81 */           kc41.setAae030(DateUtil.sysDateToNum());
/*     */         }
/*  83 */         if (kc41.getAae031() == null) {
/*  84 */           kc41.setAae031(new Long(99999999L));
/*     */         }
/*  86 */         sess.update(kc41);
/*  87 */         List<Kc47> kc47List = sess.createQuery("from Kc47 a where ekz001=" + adrDTO.getEkz001()).list();
/*  88 */         Kc47 kc47 = kc47List.get(0);
/*  89 */         String aka035 = adrDTO.getAka120();
/*  90 */         if (adrDTO.getFlag1().equals("1")) {
/*  91 */           aka035 = adrDTO.getAka121();
/*  92 */           Ka08 ka08_1 = sess.createQuery("from Ka08 where aka035=:aka035").setString("aka035", aka035).list().get(0);
/*  93 */           kc47.setAka121(ka08_1.getEke070());
/*  94 */           kc47.setAka120(adrDTO.getAka121());
/*     */         } 
/*  96 */         kc47.setAkc030("2");
/*  97 */         kc47.setEka003(adrDTO.getEka003());
/*  98 */         kc47.setAae013(adrDTO.getAae013());
/*  99 */         kc47.setAae005(adrDTO.getAae005());
/* 100 */         sess.update(kc47);
/*     */       } 
/*     */     } else {
/* 103 */       List<Kc47> kc47List = sess.createQuery("from Kc47 a where aaz267=" + adrDTO.getAaz267()).list();
/* 104 */       List<Kc41> kc41List = sess.createQuery("from Kc41 a where aaz267=" + adrDTO.getAaz267()).list();
/* 105 */       Kc41 kc41 = kc41List.get(0);
/* 106 */       Kc47 kc47 = kc47List.get(0);
/* 107 */       sess.delete(kc41);
/* 108 */       sess.delete(kc47);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 116 */     HBSession sess = HBUtil.getHBSession();
/* 117 */     if (this.kc41List.size() <= 0) {
/* 118 */       throw new AppException("鏃犲熀鏈壒娈婄梾鐧昏浜嬩欢!");
/*     */     }
/* 120 */     Kc41 kc41 = this.kc41List.get(0);
/* 121 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 122 */     kc41.setAae015(HBUtil.getSysdate());
/* 123 */     kc41.setAae016("1");
/* 124 */     sess.update(kc41);
/*     */   }
/*     */   public List<Kc41> getKc41List() {
/* 127 */     return this.kc41List;
/*     */   }
/*     */   public void setKc41List(List<Kc41> kc41List) {
/* 130 */     this.kc41List = kc41List;
/*     */   }
/*     */   public Long getAaz308() {
/* 133 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 136 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public EgDTO isTheBody(Long aac001) throws AppException {
/* 140 */     EgDTO dto = new EgDTO();
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     List<?> kc41List = sess.createQuery("from Kc41 a, Kc47 b where a.aka083 = '34' and a.aaz267 = b.aaz267  and a.aac001=b.aac001  and a.aac001 =" + aac001).list();
/* 143 */     dto.setKc20List(kc41List);
/* 144 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 154 */     Query query = HBUtil.getHBSession().createQuery("from Kc41 a where a.aaz308=:aaz308");
/* 155 */     query.setLong("aaz308", aaz308.longValue());
/* 156 */     this.kc41List = query.list();
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 160 */     return null;
/*     */   }
/*     */   
/*     */   public List<KeyAndValueDTO> getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/* 164 */     HBSession sess = HBUtil.getHBSession();
/* 165 */     Iterator<?> iterator = sess
/* 166 */       .createQuery("select distinct a.aka035,a.eke070 from Ka08 a where a.eke071='2' and aae100='1'").iterate();
/* 167 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/* 168 */     while (iterator.hasNext()) {
/*     */       
/* 170 */       Object[] tmp = (Object[])iterator.next();
/* 171 */       String aka035 = (String)tmp[0];
/* 172 */       String eke070 = (String)tmp[1];
/* 173 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/* 174 */       dto.setKey(aka035);
/* 175 */       dto.setValue(eke070);
/* 176 */       keyLst.add(dto);
/*     */     } 
/* 178 */     return keyLst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\AllowanceDiseaseRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
