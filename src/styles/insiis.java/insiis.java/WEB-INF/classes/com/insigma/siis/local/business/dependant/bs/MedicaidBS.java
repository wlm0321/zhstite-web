/*     */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.dependant.bs.MedicaidDTO;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ica3;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedicaidBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private MedicaidDTO medicaidDTO;
/*     */   
/*     */   public MedicaidDTO getMedicaidDTO() {
/*  34 */     return this.medicaidDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMedicaidDTO(MedicaidDTO medicaidDTO) {
/*  39 */     this.medicaidDTO = medicaidDTO;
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
/*     */   public MedicaidDTO checkStatus(Long aac001, Long aae001) throws AppException {
/*  53 */     Query query3 = HBUtil.getHBSession().createQuery("from Ica3 t where t.aac001=:aac001 and aae001=:aae001");
/*  54 */     query3.setLong("aac001", aac001.longValue());
/*  55 */     query3.setLong("aae001", aae001.longValue());
/*  56 */     if (!query3.list().isEmpty()) {
/*  57 */       throw new AppException("璇ヤ汉鍛? + aae001 + "骞村凡缁忓仛杩囧尰鐤楁晳鍔?");
/*     */     }
/*     */ 
/*     */     
/*  61 */     MedicaidDTO dto = new MedicaidDTO();
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     CommonQueryBS query = new CommonQueryBS();
/*  64 */     query.setConnection(sess.connection());
/*  65 */     query.setQuerySQL("select sum(a.ekc094) ekc094_kc40 , aaz159 from Kc40 a where a.aac001= " + aac001 + " and a.aae001=" + aae001 + "group by a.aaz159");
/*  66 */     Vector<?> vector = query.query();
/*  67 */     Iterator<?> iterator = vector.iterator();
/*     */     
/*  69 */     while (iterator.hasNext()) {
/*  70 */       HashMap tmp = (HashMap)iterator.next();
/*  71 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */     } 
/*  73 */     Double ekc094_kc40 = dto.getEkc094_kc40();
/*     */     
/*  75 */     if (dto.getAaz159() == null) {
/*  76 */       dto.setAaz001(Long.valueOf(0L));
/*     */     } else {
/*  78 */       String hql = "from Ac20 a where a.aaz159=:aaz159";
/*  79 */       Query query2 = sess.createQuery(hql);
/*  80 */       query2.setLong("aaz159", dto.getAaz159().longValue());
/*  81 */       Ac20 ac20 = (Ac20)query2.uniqueResult();
/*  82 */       dto.setAaz001(ac20.getAaz001());
/*     */     } 
/*     */     
/*  85 */     CommonQueryBS query1 = new CommonQueryBS();
/*  86 */     query1.setConnection(sess.connection());
/*  87 */     query1.setQuerySQL("select (ekc094) ekc094_ica3 from Ica3 b where b.aac001=" + aac001 + " and b.aae001= " + aae001);
/*  88 */     Vector<?> vector1 = query1.query();
/*  89 */     Iterator<?> iterator1 = vector1.iterator();
/*  90 */     while (iterator1.hasNext()) {
/*  91 */       HashMap tmp1 = (HashMap)iterator1.next();
/*  92 */       CopyIgnoreProperty.copyHashMap(tmp1, dto);
/*     */     } 
/*  94 */     Double ekc094_ica3 = dto.getEkc094_ica3();
/*     */     
/*  96 */     if (ekc094_ica3 != null && ekc094_ica3 == ekc094_kc40 && ekc094_ica3.doubleValue() != 0.0D && ekc094_kc40.doubleValue() != 0.0D) {
/*  97 */       throw new AppException("璇ヤ汉鍛樺湪鏈勾搴︿腑鏈嚭鐜版柊鐨勫氨璇婁俊鎭紒");
/*     */     }
/*     */     
/* 100 */     if (dto.getEkc094_kc40() == null) {
/* 101 */       dto.setFlag("1");
/*     */     }
/* 103 */     else if (dto.getEkc094_ica3() == null) {
/* 104 */       dto.setEkc094_kc40(ekc094_kc40);
/*     */     } else {
/* 106 */       if (dto.getEkc094_kc40().doubleValue() == 0.0D && dto.getEkc094_ica3().doubleValue() == 0.0D) {
/* 107 */         dto.setFlag("3");
/*     */       }
/* 109 */       if (dto.getEkc094_kc40().doubleValue() == 0.0D) {
/* 110 */         dto.setFlag("2");
/*     */       }
/*     */     } 
/*     */     
/* 114 */     return dto;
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
/*     */   public MedicaidDTO eac046find(Long aac001, String eac155, Long aae001) throws AppException {
/* 126 */     MedicaidDTO dto = new MedicaidDTO();
/* 127 */     HBSession sess = HBUtil.getHBSession();
/* 128 */     CommonQueryBS query = new CommonQueryBS();
/* 129 */     query.setConnection(sess.connection());
/* 130 */     query.setQuerySQL("select sum(a.eac046) ekc094_ica3  from Ica3 a where a.aac001= " + aac001 + " and a.aae001=" + aae001 + "and a.eac155=" + eac155);
/* 131 */     Vector<?> vector = query.query();
/* 132 */     Iterator<?> iterator = vector.iterator();
/* 133 */     while (iterator.hasNext()) {
/* 134 */       HashMap tmp = (HashMap)iterator.next();
/* 135 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */     } 
/* 137 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public MedicaidDTO eac155find(Long aac001) throws AppException {
/* 142 */     MedicaidDTO dto = new MedicaidDTO();
/* 143 */     HBSession sess = HBUtil.getHBSession();
/* 144 */     String hql = "from Ica3 a where a.aac001=:aac001";
/* 145 */     Query query = sess.createQuery(hql);
/* 146 */     query.setLong("aac001", aac001.longValue());
/* 147 */     List<Ica3> ica3Lst = query.list();
/* 148 */     if (ica3Lst == null || ica3Lst.isEmpty()) {
/* 149 */       dto.setFlag("00");
/*     */     } else {
/* 151 */       dto.setEac155(((Ica3)ica3Lst.get(0)).getEac155());
/*     */     } 
/* 153 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MedicaidDTO calculateAnnuities(String eac155, Double ekc094) throws AppException {
/* 159 */     MedicaidDTO dto = new MedicaidDTO();
/* 160 */     Double eac046 = Double.valueOf(0.0D);
/*     */ 
/*     */     
/* 163 */     if (eac155.equals("01")) {
/* 164 */       if (ekc094.doubleValue() > 300.0D && ekc094.doubleValue() <= 20000.0D) {
/* 165 */         eac046 = Double.valueOf(Arith.mul(ekc094.doubleValue(), 0.5D));
/* 166 */       } else if (ekc094.doubleValue() > 20001.0D) {
/* 167 */         eac046 = Double.valueOf(Arith.add(Arith.mul(20000.0D, 0.5D), Arith.mul(Arith.sub(ekc094.doubleValue(), 20000.0D), 0.6D)));
/*     */       } 
/* 169 */       if (eac046.doubleValue() >= 40000.0D) {
/* 170 */         eac046 = Double.valueOf(40000.0D);
/*     */       }
/* 172 */     } else if (eac155.equals("02")) {
/* 173 */       if (ekc094.doubleValue() > 5000.0D && ekc094.doubleValue() <= 20000.0D) {
/* 174 */         eac046 = Double.valueOf(Arith.mul(ekc094.doubleValue(), 0.4D));
/* 175 */       } else if (ekc094.doubleValue() > 20001.0D && ekc094.doubleValue() <= 50000.0D) {
/* 176 */         eac046 = Double.valueOf(Arith.add(Arith.mul(20000.0D, 0.4D), Arith.mul(Arith.sub(ekc094.doubleValue(), 20000.0D), 0.45D)));
/* 177 */       } else if (ekc094.doubleValue() > 50001.0D && ekc094.doubleValue() < 67000.0D) {
/* 178 */         eac046 = Double.valueOf(Arith.add(Arith.add(Arith.mul(20000.0D, 0.4D), Arith.mul(30000.0D, 0.45D)), Arith.mul(Arith.sub(ekc094.doubleValue(), 50000.0D), 0.5D)));
/*     */       } 
/* 180 */       if (ekc094.doubleValue() >= 67000.0D) {
/* 181 */         eac046 = Double.valueOf(30000.0D);
/*     */       }
/*     */     }
/* 184 */     else if (eac155.equals("03")) {
/* 185 */       if (ekc094.doubleValue() > 8000.0D && ekc094.doubleValue() <= 25000.0D) {
/* 186 */         eac046 = Double.valueOf(Arith.mul(ekc094.doubleValue(), 0.3D));
/* 187 */       } else if (ekc094.doubleValue() > 25001.0D && ekc094.doubleValue() <= 50000.0D) {
/* 188 */         eac046 = Double.valueOf(Arith.add(Arith.mul(25000.0D, 0.3D), Arith.mul(Arith.sub(ekc094.doubleValue(), 20000.0D), 0.35D)));
/* 189 */       } else if (ekc094.doubleValue() > 50001.0D && ekc094.doubleValue() < 84375.0D) {
/* 190 */         eac046 = Double.valueOf(Arith.add(Arith.add(Arith.mul(25000.0D, 0.3D), Arith.mul(25000.0D, 0.35D)), Arith.mul(Arith.sub(ekc094.doubleValue(), 50000.0D), 0.4D)));
/*     */       } 
/* 192 */       if (ekc094.doubleValue() >= 84375.0D) {
/* 193 */         eac046 = Double.valueOf(30000.0D);
/*     */       }
/*     */     } 
/* 196 */     dto.setEac046(eac046);
/* 197 */     return dto;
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
/* 212 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 214 */     Ica3 ica3 = new Ica3();
/* 215 */     BeanUtil.propertyCopy(this.medicaidDTO, ica3);
/* 216 */     sess.save(ica3);
/* 217 */     sess.flush();
/*     */     
/* 219 */     Ac72 ac72 = new Ac72();
/* 220 */     BeanUtil.propertyCopy(this.medicaidDTO, ac72);
/* 221 */     sess.save(ac72);
/*     */     
/* 223 */     Ac73Id id = new Ac73Id();
/*     */ 
/*     */     
/* 226 */     id.setAaz308(this.medicaidDTO.getAaz308());
/* 227 */     id.setAaa036("900004");
/*     */     
/* 229 */     Ac73 ac73 = new Ac73();
/* 230 */     ac73.setId(id);
/* 231 */     ac73.setAae019(this.medicaidDTO.getEac046());
/* 232 */     sess.save(ac73);
/*     */     
/* 234 */     sess.flush();
/* 235 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\MedicaidBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
