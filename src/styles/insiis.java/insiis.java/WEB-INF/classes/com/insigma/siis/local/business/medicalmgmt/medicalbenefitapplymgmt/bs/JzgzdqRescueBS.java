/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc33;
/*     */ import com.insigma.siis.local.module.medicalmgmt.jzgzdqrescue.JzgzdqRescueDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JzgzdqRescueBS
/*     */   extends BSSupport
/*     */ {
/*     */   public JzgzdqRescueDTO getJzgzdqInfo(JzgzdqRescueDTO dto) throws AppException {
/*  26 */     HBSession sess = HBUtil.getHBSession();
/*  27 */     JzgzdqRescueDTO jrdto = null;
/*  28 */     if (dto.getEke084().equals("1") && dto.getEaz051().equals("1")) {
/*  29 */       String hql = "from Kc33 a,Ac01 b,Sysuser c,Ae10 d,Ac60 f  where b.aac001=a.aac001 and c.username=a.aae011 and d.aaz001=a.aaz001  and b.aac001=f.id.aac001 and f.id.eae003='10'  ";
/*     */ 
/*     */       
/*  32 */       if (dto.getAac001() != null && dto.getAac001().longValue() > 0L) {
/*  33 */         hql = String.valueOf(hql) + " and a.aac001=" + dto.getAac001();
/*     */       }
/*     */       
/*  36 */       if (!"".equals(dto.getEac001()) && !"null".equals(dto.getEac001())) {
/*  37 */         hql = String.valueOf(hql) + " and b.eac001='" + dto.getEac001() + "' ";
/*     */       }
/*  39 */       if (!"".equals(dto.getAac003()) && !"null".equals(dto.getAac003())) {
/*  40 */         hql = String.valueOf(hql) + " and b.aac003='" + dto.getAac003() + "' ";
/*     */       }
/*  42 */       if (dto.getAae001().longValue() > 0L) {
/*  43 */         hql = String.valueOf(hql) + " and a.aae001=" + dto.getAae001();
/*     */       }
/*  45 */       if (!"".equals(dto.getAae016()) && !"null".equals(dto.getAae016())) {
/*  46 */         hql = String.valueOf(hql) + " and a.aae016='" + dto.getAae016() + "' ";
/*     */       }
/*  48 */       if (!"".equals(dto.getEke084()) && !"null".equals(dto.getEke084())) {
/*  49 */         hql = String.valueOf(hql) + " and a.eke084='" + dto.getEke084() + "' ";
/*     */       }
/*  51 */       if (!"".equals(dto.getLx()) && !"null".equals(dto.getLx())) {
/*  52 */         hql = String.valueOf(hql) + " and a.lx='" + dto.getLx() + "' ";
/*     */       }
/*  54 */       if (!"".equals(dto.getAae036bg()) && 
/*  55 */         !"null".equals(dto.getAae036bg())) {
/*  56 */         hql = String.valueOf(hql) + " and to_char(a.aae036,'yyyymmdd')>='" + 
/*  57 */           dto.getAae036bg() + "' ";
/*     */       }
/*  59 */       if (!"".equals(dto.getAae036ed()) && 
/*  60 */         !"null".equals(dto.getAae036ed())) {
/*  61 */         hql = String.valueOf(hql) + " and to_char(a.aae036,'yyyymmdd')<='" + 
/*  62 */           dto.getAae036ed() + "' ";
/*     */       }
/*  64 */       List<?> kc33list = sess.createQuery(hql).list();
/*     */       
/*  66 */       if (kc33list.size() > 0) {
/*  67 */         jrdto = new JzgzdqRescueDTO();
/*  68 */         jrdto.setKc33list(kc33list);
/*     */       } 
/*  70 */     } else if (dto.getEke084().equals("1") && dto.getEaz051().equals("2")) {
/*  71 */       String hql = "from Kc33 a,Ac01 b,Sysuser c,Ae10 d,Kc54 e ,Ac60 f  where b.aac001=a.aac001 and c.username=a.aae011 and d.aaz001=a.aaz001  and e.aac001(+)=a.aac001 and e.aae100(+)='1' and e.eaz050(+)='2'  and b.aac001=f.id.aac001 and f.id.eae003='10' ";
/*     */ 
/*     */ 
/*     */       
/*  75 */       if (dto.getAac001() != null && dto.getAac001().longValue() > 0L) {
/*  76 */         hql = String.valueOf(hql) + " and a.aac001=" + dto.getAac001();
/*     */       }
/*     */       
/*  79 */       if (!"".equals(dto.getEac001()) && !"null".equals(dto.getEac001())) {
/*  80 */         hql = String.valueOf(hql) + " and b.eac001='" + dto.getEac001() + "' ";
/*     */       }
/*  82 */       if (!"".equals(dto.getAac003()) && !"null".equals(dto.getAac003())) {
/*  83 */         hql = String.valueOf(hql) + " and b.aac003='" + dto.getAac003() + "' ";
/*     */       }
/*  85 */       if (dto.getAae001().longValue() > 0L) {
/*  86 */         hql = String.valueOf(hql) + " and a.aae001=" + dto.getAae001();
/*     */       }
/*  88 */       if (!"".equals(dto.getAae016()) && !"null".equals(dto.getAae016())) {
/*  89 */         hql = String.valueOf(hql) + " and a.aae016='" + dto.getAae016() + "' ";
/*     */       }
/*  91 */       if (!"".equals(dto.getEke084()) && !"null".equals(dto.getEke084())) {
/*  92 */         hql = String.valueOf(hql) + " and a.eke084='" + dto.getEke084() + "' ";
/*     */       }
/*  94 */       if (!"".equals(dto.getLx()) && !"null".equals(dto.getLx())) {
/*  95 */         hql = String.valueOf(hql) + " and a.lx='" + dto.getLx() + "' ";
/*     */       }
/*  97 */       if (!"".equals(dto.getAae036bg()) && 
/*  98 */         !"null".equals(dto.getAae036bg())) {
/*  99 */         hql = String.valueOf(hql) + " and to_char(a.aae036,'yyyymmdd')>='" + 
/* 100 */           dto.getAae036bg() + "' ";
/*     */       }
/* 102 */       if (!"".equals(dto.getAae036ed()) && 
/* 103 */         !"null".equals(dto.getAae036ed())) {
/* 104 */         hql = String.valueOf(hql) + " and to_char(a.aae036,'yyyymmdd')<='" + 
/* 105 */           dto.getAae036ed() + "' ";
/*     */       }
/* 107 */       List<?> kc33list = sess.createQuery(hql).list();
/*     */       
/* 109 */       if (kc33list.size() > 0) {
/* 110 */         jrdto = new JzgzdqRescueDTO();
/* 111 */         jrdto.setKc33list(kc33list);
/*     */       } 
/* 113 */     } else if (dto.getEke084().equals("2") && dto.getEaz051().equals("1")) {
/* 114 */       String hql = "from Kc33 a,Ac01 b,Sysuser c,Ae10 d,Ac60 f  where b.aac001=a.aac001 and c.username=a.aae011 and d.aaz001=a.aaz001  and b.aac001=f.id.aac001 and f.id.eae003='10' ";
/*     */ 
/*     */       
/* 117 */       if (dto.getAac001() != null && dto.getAac001().longValue() > 0L) {
/* 118 */         hql = String.valueOf(hql) + " and a.aac001=" + dto.getAac001();
/*     */       }
/* 120 */       if (!"".equals(dto.getEac001()) && !"null".equals(dto.getEac001())) {
/* 121 */         hql = String.valueOf(hql) + " and b.eac001='" + dto.getEac001() + "' ";
/*     */       }
/* 123 */       if (!"".equals(dto.getAac003()) && !"null".equals(dto.getAac003())) {
/* 124 */         hql = String.valueOf(hql) + " and b.aac003='" + dto.getAac003() + "' ";
/*     */       }
/* 126 */       if (dto.getAae001().longValue() > 0L) {
/* 127 */         hql = String.valueOf(hql) + " and a.aae001=" + dto.getAae001();
/*     */       }
/* 129 */       if (!"".equals(dto.getAae016()) && !"null".equals(dto.getAae016())) {
/* 130 */         hql = String.valueOf(hql) + " and a.aae016='" + dto.getAae016() + "' ";
/*     */       }
/* 132 */       if (!"".equals(dto.getEke084()) && !"null".equals(dto.getEke084())) {
/* 133 */         hql = String.valueOf(hql) + " and a.eke084='" + dto.getEke084() + "' ";
/*     */       }
/* 135 */       if (!"".equals(dto.getLx()) && !"null".equals(dto.getLx())) {
/* 136 */         hql = String.valueOf(hql) + " and a.lx='" + dto.getLx() + "' ";
/*     */       }
/* 138 */       if (!"".equals(dto.getAae036bg()) && 
/* 139 */         !"null".equals(dto.getAae036bg())) {
/* 140 */         hql = String.valueOf(hql) + " and to_char(a.aae036,'yyyymmdd')>='" + 
/* 141 */           dto.getAae036bg() + "' ";
/*     */       }
/* 143 */       if (!"".equals(dto.getAae036ed()) && 
/* 144 */         !"null".equals(dto.getAae036ed())) {
/* 145 */         hql = String.valueOf(hql) + " and to_char(a.aae036,'yyyymmdd')<='" + 
/* 146 */           dto.getAae036ed() + "' ";
/*     */       }
/* 148 */       List<?> kc33list = sess.createQuery(hql).list();
/* 149 */       if (kc33list.size() > 0) {
/* 150 */         jrdto = new JzgzdqRescueDTO();
/* 151 */         jrdto.setKc33list(kc33list);
/*     */       } 
/* 153 */     } else if (dto.getEke084().equals("2") && dto.getEaz051().equals("2")) {
/* 154 */       String hql = "from Kc33 a,Ac01 b,Sysuser c,Ae10 d,Kc54 e ,Ac60 f  where b.aac001=a.aac001 and c.username=a.aae011 and d.aaz001=a.aaz001  and e.aac001(+)=a.aac001 and e.aae100(+)='1' and e.eaz050(+)='2'  and b.aac001=f.id.aac001 and f.id.eae003='10' ";
/*     */ 
/*     */ 
/*     */       
/* 158 */       if (dto.getAac001() != null && dto.getAac001().longValue() > 0L) {
/* 159 */         hql = String.valueOf(hql) + " and a.aac001=" + dto.getAac001();
/*     */       }
/* 161 */       if (!"".equals(dto.getEac001()) && !"null".equals(dto.getEac001())) {
/* 162 */         hql = String.valueOf(hql) + " and b.eac001='" + dto.getEac001() + "' ";
/*     */       }
/* 164 */       if (!"".equals(dto.getAac003()) && !"null".equals(dto.getAac003())) {
/* 165 */         hql = String.valueOf(hql) + " and b.aac003='" + dto.getAac003() + "' ";
/*     */       }
/* 167 */       if (dto.getAae001().longValue() > 0L) {
/* 168 */         hql = String.valueOf(hql) + " and a.aae001=" + dto.getAae001();
/*     */       }
/* 170 */       if (!"".equals(dto.getAae016()) && !"null".equals(dto.getAae016())) {
/* 171 */         hql = String.valueOf(hql) + " and a.aae016='" + dto.getAae016() + "' ";
/*     */       }
/* 173 */       if (!"".equals(dto.getEke084()) && !"null".equals(dto.getEke084())) {
/* 174 */         hql = String.valueOf(hql) + " and a.eke084='" + dto.getEke084() + "' ";
/*     */       }
/* 176 */       if (!"".equals(dto.getLx()) && !"null".equals(dto.getLx())) {
/* 177 */         hql = String.valueOf(hql) + " and a.lx='" + dto.getLx() + "' ";
/*     */       }
/* 179 */       if (!"".equals(dto.getAae036bg()) && 
/* 180 */         !"null".equals(dto.getAae036bg())) {
/* 181 */         hql = String.valueOf(hql) + " and to_char(a.aae036,'yyyymmdd')>='" + 
/* 182 */           dto.getAae036bg() + "' ";
/*     */       }
/* 184 */       if (!"".equals(dto.getAae036ed()) && 
/* 185 */         !"null".equals(dto.getAae036ed())) {
/* 186 */         hql = String.valueOf(hql) + " and to_char(a.aae036,'yyyymmdd')<='" + 
/* 187 */           dto.getAae036ed() + "' ";
/*     */       }
/* 189 */       List<?> kc33list = sess.createQuery(hql).list();
/* 190 */       if (kc33list.size() > 0) {
/* 191 */         jrdto = new JzgzdqRescueDTO();
/* 192 */         jrdto.setKc33list(kc33list);
/*     */       } 
/*     */     } 
/* 195 */     return jrdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(JzgzdqRescueDTO dto) throws AppException {
/*     */     try {
/* 206 */       String aae011 = SysUtil.getCacheCurrentUser().getUser()
/* 207 */         .getUsername();
/*     */       
/* 209 */       Connection conn = HBUtil.getHBSession().connection();
/* 210 */       CallableStatement proc = conn
/* 211 */         .prepareCall("{ call SBM_MEDCARE.p_Computezdq(?,?,?,?,?,?) }");
/* 212 */       proc.setLong(1, dto.getAae001().longValue());
/* 213 */       proc.setString(2, dto.getEac001());
/* 214 */       proc.setString(3, dto.getEke084());
/* 215 */       proc.setString(4, aae011);
/* 216 */       proc.registerOutParameter(5, 4);
/* 217 */       proc.registerOutParameter(6, 12);
/* 218 */       proc.execute();
/* 219 */       Integer retcode = Integer.valueOf(proc.getInt(5));
/* 220 */       if (retcode.intValue() < 0) {
/* 221 */         throw new AppException(proc.getString(6));
/*     */       }
/* 223 */     } catch (Exception e) {
/* 224 */       if (e instanceof AppException) {
/* 225 */         throw (AppException)e;
/*     */       }
/* 227 */       throw new AppException("鏁戝姪閲戦璁＄畻澶辫触", e);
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
/*     */   public void audit(Long aaz216, String aae016, String eaz051) throws AppException {
/* 240 */     HBSession sess = HBUtil.getHBSession();
/* 241 */     Kc33 kc33 = (Kc33)sess.get(Kc33.class, aaz216);
/* 242 */     kc33.setAae016(aae016);
/* 243 */     kc33.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 244 */     kc33.setEaz051(eaz051);
/* 245 */     kc33.setAae015(HBUtil.getSysdate());
/* 246 */     sess.update(kc33);
/*     */     
/* 248 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 250 */       sess.flush();
/* 251 */       CallableStatement proc = conn
/* 252 */         .prepareCall("{ call Sbm_Medcare.p_Payzdqic15(?,?,?) }");
/* 253 */       proc.setLong(1, aaz216.longValue());
/* 254 */       proc.registerOutParameter(2, 4);
/* 255 */       proc.registerOutParameter(3, 12);
/* 256 */       proc.execute();
/* 257 */       Integer retcode = Integer.valueOf(proc.getInt(2));
/* 258 */       String errmsg = proc.getString(3);
/* 259 */       if (retcode.intValue() != 0) {
/* 260 */         throw new AppException(errmsg);
/*     */       }
/* 262 */       conn.commit();
/* 263 */     } catch (Exception e) {
/* 264 */       if (e instanceof AppException) {
/* 265 */         throw (AppException)e;
/*     */       }
/* 267 */       throw new AppException("涓庡吇鑰侀噾涓€璧峰彂鏀惧け璐?, e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\JzgzdqRescueBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
