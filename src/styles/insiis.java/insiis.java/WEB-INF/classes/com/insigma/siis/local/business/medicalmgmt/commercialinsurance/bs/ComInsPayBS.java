/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.commercialinsurance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.commercialinsurance.entity.Kd14;
/*     */ import com.insigma.siis.local.business.medicalmgmt.commercialinsurance.entity.Kd15;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsurancepay.AcceptlInfoReturnDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsurancepay.AllocateDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsurancepay.ComInsPayDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsurancepay.TrialResultDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ComInsPayBS
/*     */   extends BSSupport
/*     */ {
/*     */   private ComInsPayDTO cipDTO;
/*     */   
/*     */   public ComInsPayDTO getCipDTO() {
/*  35 */     return this.cipDTO;
/*     */   }
/*     */   
/*     */   public void setCipDTO(ComInsPayDTO cipDTO) {
/*  39 */     this.cipDTO = cipDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<AcceptlInfoReturnDTO> getAcceptInfo(Long aac001) throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     SQLQuery sQLQuery = sess.createSQLQuery("select a.ekc001,a.aae030,a.aae031,a.aac003,a.aae135,a.aaa170,a.aae128,a.aae129,  a.ake007,a.aae019,a.ake024,a.aae145,a.aae127,a.aae013,a.eke100,a.eke009,a.eke010,  c.aae009 || ',' || sbp_public.f_Get_Codeview('AAE008',c.aae008) || ',' || c.aae010 || ',' || sbp_public.f_Get_Codeview('EAZ050',nvl(a.eaz050,'2')) xgxx  from kd13 a,kc54 c where c.eke100(+)=a.eke100 and a.aae100='1' and a.aae016='1'  and not exists (select 1 from kd25 d, kd24 e where e.aaz227 = d.aaz227 and d.aka077 = '0' and d.aac001 = a.aac001 and e.ekc001=a.ekc001) and a.aac001 = :aac001 ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  58 */     sQLQuery.setLong("aac001", aac001.longValue());
/*  59 */     List<AcceptlInfoReturnDTO> list = new ArrayList();
/*  60 */     Iterator<?> iterator = sQLQuery.list().iterator();
/*  61 */     while (iterator.hasNext()) {
/*  62 */       AcceptlInfoReturnDTO dto = new AcceptlInfoReturnDTO();
/*  63 */       Object[] obj = (Object[])iterator.next();
/*  64 */       dto.setEkc001(Long.valueOf(obj[0].toString()));
/*  65 */       if (obj[1] != null) {
/*  66 */         dto.setAae030(Long.valueOf(obj[1].toString()));
/*     */       }
/*  68 */       if (obj[2] != null) {
/*  69 */         dto.setAae031(Long.valueOf(obj[2].toString()));
/*     */       }
/*  71 */       if (obj[3] != null) {
/*  72 */         dto.setAac003(obj[3].toString());
/*     */       }
/*  74 */       if (obj[4] != null) {
/*  75 */         dto.setAae135(obj[4].toString());
/*     */       }
/*  77 */       if (obj[5] != null) {
/*  78 */         dto.setAaa170(obj[5].toString());
/*     */       }
/*  80 */       if (obj[6] != null) {
/*  81 */         dto.setAae128(obj[6].toString());
/*     */       }
/*  83 */       if (obj[7] != null) {
/*  84 */         dto.setAae129(obj[7].toString());
/*     */       }
/*  86 */       if (obj[8] != null) {
/*  87 */         dto.setAke007(Long.valueOf(obj[8].toString()));
/*     */       }
/*  89 */       if (obj[9] != null) {
/*  90 */         dto.setAae019(Double.valueOf(obj[9].toString()));
/*     */       }
/*  92 */       if (obj[10] != null) {
/*  93 */         dto.setAke024(obj[10].toString());
/*     */       }
/*  95 */       if (obj[11] != null) {
/*  96 */         dto.setAae145(obj[11].toString());
/*     */       }
/*  98 */       if (obj[12] != null) {
/*  99 */         dto.setAae127(Long.valueOf(obj[12].toString()));
/*     */       }
/* 101 */       if (obj[13] != null) {
/* 102 */         dto.setAae013(obj[13].toString());
/*     */       }
/* 104 */       if (obj[14] != null) {
/* 105 */         dto.setEke100(Long.valueOf(obj[14].toString()));
/*     */       }
/* 107 */       if (obj[15] != null) {
/* 108 */         dto.setEke009(obj[15].toString());
/*     */       }
/* 110 */       if (obj[16] != null) {
/* 111 */         dto.setEke010(obj[16].toString());
/*     */       }
/* 113 */       if (obj[17] != null) {
/* 114 */         dto.setXgxx(obj[17].toString());
/*     */       }
/* 116 */       list.add(dto);
/*     */     } 
/*     */     
/* 119 */     return list;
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
/*     */   public AllocateDTO checkPeople(Long aac001) throws AppException {
/* 132 */     HBSession session = HBUtil.getHBSession();
/* 133 */     AllocateDTO aeDTO = new AllocateDTO();
/*     */     
/* 135 */     StringBuffer sql = new StringBuffer();
/* 136 */     sql.append("select b.aaz227,b.aaz226,a.aae140,a.eae020,a.aac003,a.aae135,a.aaa170,a.aae128,a.aae129,a.ake007, a.eke054,a.aae019,a.ake024,a.eke100,a.aae145,a.aae013,b.aka151,b.akb081,b.ake036,b.elc007,b.akb067,  c.aae009 || ',' || sbp_public.f_Get_Codeview('AAE008',c.aae008) || ',' || c.aae010 || ',' || sbp_public.f_Get_Codeview('EAZ050',nvl(a.eaz050,'2')) xgxx  from Kd14 a,Kd15 b,kc54 c where a.aaz227 = b.aaz227 and c.eke100(+)=a.eke100 and b.aac001=" + 
/*     */ 
/*     */         
/* 139 */         aac001);
/*     */     
/* 141 */     SQLQuery sQLQuery = session.createSQLQuery(sql.toString());
/* 142 */     List<?> return_List = sQLQuery.list();
/* 143 */     aeDTO.setQueryList(return_List);
/*     */     
/* 145 */     return aeDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reimburseDel(Long aaz227) throws AppException {
/* 155 */     HBSession sess = HBUtil.getHBSession();
/* 156 */     List<Kd15> kd15List = sess.createQuery("from Kd15 a where a.aaz227=:aaz227").setLong("aaz227", aaz227.longValue()).list();
/* 157 */     if (kd15List.size() > 0) {
/* 158 */       List<Kd14> kd14List = sess.createQuery("from Kd14 a where a.aaz227=:aaz227").setLong("aaz227", aaz227.longValue()).list();
/* 159 */       Kd15 kd15 = kd15List.get(0);
/* 160 */       Kd14 kd14 = kd14List.get(0);
/* 161 */       sess.delete(kd15);
/* 162 */       sess.delete(kd14);
/*     */     } 
/* 164 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TrialResultDTO trial() throws AppException {
/* 174 */     HBSession sess = HBUtil.getHBSession();
/* 175 */     if (this.cipDTO.getAaz227() != null) {
/* 176 */       List<Kd15> kd15List = sess.createQuery("from Kd15 a where a.aaz227=:aaz227").setLong("aaz227", this.cipDTO.getAaz227().longValue()).list();
/* 177 */       if (kd15List.size() > 0) {
/* 178 */         List<Kd14> kd14List = sess.createQuery("from Kd14 a where a.aaz227=:aaz227").setLong("aaz227", this.cipDTO.getAaz227().longValue()).list();
/* 179 */         Kd15 kd151 = kd15List.get(0);
/* 180 */         Kd14 kd141 = kd14List.get(0);
/* 181 */         sess.delete(kd151);
/* 182 */         sess.delete(kd141);
/*     */       } 
/*     */     } 
/* 185 */     this.cipDTO.setAaz227(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ227"))));
/* 186 */     this.cipDTO.setAaz226(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ226"))));
/*     */     
/* 188 */     Kd14 kd14 = new Kd14();
/* 189 */     Kd15 kd15 = new Kd15();
/*     */     
/* 191 */     String sql = "From Kc51 Where Aac001 = " + 
/* 192 */       this.cipDTO.getAac001() + 
/* 193 */       " And Aae030 <= " + 
/* 194 */       DateUtil.sysDateToNum().toString() + 
/* 195 */       " And " + 
/* 196 */       DateUtil.sysDateToNum().toString() + 
/* 197 */       " <= nvl(Aae031, '99999999') and aae100 = 1 order by aae140";
/* 198 */     Query queryKc51 = sess.createQuery(sql);
/* 199 */     List<Kc51> kc51List = queryKc51.list();
/* 200 */     if (kc51List.size() > 0) {
/* 201 */       this.cipDTO.setAae140(((Kc51)kc51List.get(0)).getAae140());
/* 202 */       this.cipDTO.setEae020(((Kc51)kc51List.get(0)).getEae020());
/*     */     } else {
/* 204 */       this.cipDTO.setAae140("");
/* 205 */       this.cipDTO.setEae020("");
/*     */     } 
/*     */     
/* 208 */     this.cipDTO.setAaz159(Long.valueOf(0L));
/* 209 */     this.cipDTO.setAaz001(Long.valueOf(0L));
/* 210 */     this.cipDTO.setEke054(Long.valueOf(this.cipDTO.getAke007().toString().substring(0, 4)));
/* 211 */     this.cipDTO.setAkc194(HBUtil.getSysdate());
/* 212 */     this.cipDTO.setAke010(DateUtil.sysDateToNum());
/* 213 */     this.cipDTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 214 */     this.cipDTO.setAae036(HBUtil.getSysdate());
/*     */     
/* 216 */     CopyIgnoreProperty.copy(this.cipDTO, kd14);
/* 217 */     CopyIgnoreProperty.copy(this.cipDTO, kd15);
/* 218 */     HBUtil.getHBSession().save(kd14);
/* 219 */     HBUtil.getHBSession().save(kd15);
/*     */     
/* 221 */     sess.flush();
/*     */     
/* 223 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 226 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.p_Computecomins(?,?,?,?) }");
/*     */       
/* 228 */       proc.setLong(1, this.cipDTO.getAaz308().longValue());
/* 229 */       proc.setLong(2, this.cipDTO.getAaz226().longValue());
/* 230 */       proc.registerOutParameter(3, 4);
/* 231 */       proc.registerOutParameter(4, 12);
/* 232 */       proc.execute();
/* 233 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/*     */       
/* 235 */       if (retcode.intValue() < 0) {
/* 236 */         throw new AppException(proc.getString(4));
/*     */       }
/* 238 */     } catch (SQLException e) {
/* 239 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 242 */     List<Kd15> kd15List1 = sess.createQuery("from Kd15 b where b.aaz226=:aaz226").setLong("aaz226", this.cipDTO.getAaz226().longValue()).list();
/* 243 */     for (int i = 0; i < kd15List1.size(); i++) {
/* 244 */       sess.refresh(kd15List1.get(i));
/*     */     }
/*     */     
/* 247 */     TrialResultDTO dto = new TrialResultDTO();
/* 248 */     dto.setKd15List(kd15List1);
/* 249 */     dto.setAaz227(this.cipDTO.getAaz227());
/* 250 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ComInsPayDTO save() throws AppException {
/* 259 */     HBSession sess = HBUtil.getHBSession();
/* 260 */     List<Kd14> kd14List = sess.createQuery("from Kd14 a where a.aaz227=:aaz227").setLong("aaz227", this.cipDTO.getAaz227().longValue()).list();
/* 261 */     for (int i = 0; i < kd14List.size(); i++) {
/* 262 */       Kd14 kd14 = kd14List.get(i);
/* 263 */       kd14.setAaz002(this.cipDTO.getAaz002());
/* 264 */       sess.update(kd14);
/*     */     } 
/* 266 */     List<Kd15> kd15List = sess.createQuery("from Kd15 a where a.aaz227=:aaz227").setLong("aaz227", this.cipDTO.getAaz227().longValue()).list();
/* 267 */     for (int j = 0; j < kd15List.size(); j++) {
/* 268 */       Kd15 kd15 = kd15List.get(j);
/* 269 */       kd15.setAaz002(this.cipDTO.getAaz002());
/* 270 */       this.cipDTO.setAaz226(kd15.getAaz226());
/* 271 */       sess.update(kd15);
/*     */     } 
/* 273 */     sess.flush();
/*     */     
/* 275 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 278 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.p_Savecomins(?,?,?) }");
/*     */       
/* 280 */       proc.setLong(1, this.cipDTO.getAaz227().longValue());
/* 281 */       proc.registerOutParameter(2, 4);
/* 282 */       proc.registerOutParameter(3, 12);
/* 283 */       proc.execute();
/* 284 */       Integer retcode = Integer.valueOf(proc.getInt(2));
/* 285 */       if (retcode.intValue() < 0) {
/* 286 */         throw new AppException(proc.getString(3));
/*     */       }
/* 288 */     } catch (SQLException e) {
/* 289 */       e.printStackTrace();
/*     */     } 
/* 291 */     return this.cipDTO;
/*     */   }
/*     */   
/*     */   public boolean repeat() throws AppException {
/* 295 */     HBSession sess = HBUtil.getHBSession();
/* 296 */     Long aac001 = this.cipDTO.getAac001();
/* 297 */     String eke009 = this.cipDTO.getEke009();
/* 298 */     String eke010 = this.cipDTO.getEke010();
/*     */     
/* 300 */     String sql24 = "from Kd24 k,Kd25 a where a.aaz227 = k.aaz227 and a.aka077 ='0' and k.aac001=" + aac001 + " and k.eke009= '" + eke009 + "' and k.eke010= '" + eke010 + "'";
/*     */     
/* 302 */     Query querykd24 = sess.createQuery(sql24);
/*     */     
/* 304 */     List<?> querykd24List = querykd24.list();
/*     */     
/* 306 */     if (querykd24List.size() > 0) {
/* 307 */       return false;
/*     */     }
/*     */     
/* 310 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean repeatupdate() throws AppException {
/* 315 */     HBSession sess = HBUtil.getHBSession();
/* 316 */     Long aac001 = this.cipDTO.getAac001();
/* 317 */     String eke009 = this.cipDTO.getEke009();
/* 318 */     String eke010 = this.cipDTO.getEke010();
/* 319 */     String sql24 = "from Kd24 k,Kd25 a where a.aaz227 = k.aaz227 and a.aka077 ='0' and k.aac001=" + aac001 + " and k.eke009= '" + eke009 + "' and k.eke010= '" + eke010 + "'";
/* 320 */     Query querykd24 = sess.createQuery(sql24);
/* 321 */     List<?> querykd24List = querykd24.list();
/* 322 */     if (querykd24List.size() > 0) {
/* 323 */       return false;
/*     */     }
/*     */     
/* 326 */     return true;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\commercialinsurance\bs\ComInsPayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
