/*     */ package WEB.com.insigma.siis.local.business.QMCBLX.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXAB11DTO;
/*     */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXBB01DTO;
/*     */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXBB02DTO;
/*     */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXBC21DTO;
/*     */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXBC22DTO;
/*     */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbLXBC31LOGDTO;
/*     */ import com.insigma.siis.local.business.QMCBLX.entity.Qmcb_LX_AB11;
/*     */ import com.insigma.siis.local.business.QMCBLX.entity.Qmcb_LX_BB01;
/*     */ import com.insigma.siis.local.business.QMCBLX.entity.Qmcb_LX_BB02;
/*     */ import com.insigma.siis.local.business.QMCBLX.entity.Qmcb_LX_BC21;
/*     */ import com.insigma.siis.local.business.QMCBLX.entity.Qmcb_LX_BC22;
/*     */ import com.insigma.siis.local.business.QMCBLX.entity.Qmcb_LX_LOG;
/*     */ import com.insigma.siis.local.business.QMCBLX.entity.Qmcb_Lx_Bc31;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class LxiInfoSelect {
/*     */   public List<QmcbLXBC31LOGDTO> infoBC31(String aac147, String hskw, String lxlx) throws AppException {
/*  25 */     HBSession sess = HBUtil.getHBSession();
/*  26 */     List<QmcbLXBC31LOGDTO> dto = new ArrayList<QmcbLXBC31LOGDTO>();
/*  27 */     StringBuffer hql = new StringBuffer("from Qmcb_Lx_Bc31 where ");
/*  28 */     if (aac147 != null && !aac147.equals("")) {
/*  29 */       hql.append("aac147='" + aac147 + "' and ");
/*     */     }
/*     */     
/*  32 */     if (hskw != null && !hskw.equals(""))
/*  33 */       if (hskw.equals("1"))
/*  34 */       { hql.append("hskwlsh is not null and "); }
/*  35 */       else { hql.append("hskwlsh is null and "); }
/*     */        
/*  37 */     hql.append("1=1");
/*  38 */     Query query = sess.createQuery(hql.toString());
/*  39 */     List<Qmcb_Lx_Bc31> li = query.list();
/*     */     
/*  41 */     if (li.size() > 0) {
/*  42 */       for (int i = 0; i < li.size(); i++) {
/*  43 */         QmcbLXBC31LOGDTO d = new QmcbLXBC31LOGDTO();
/*  44 */         Long lxp = ((Qmcb_Lx_Bc31)li.get(i)).getLxpch();
/*  45 */         String str = "from Qmcb_LX_LOG where lxpch=:lxp";
/*  46 */         if (lxlx != null && !lxlx.equals(""))
/*  47 */           str = String.valueOf(str) + " and lxlx='" + lxlx + "'"; 
/*  48 */         query = sess.createQuery(str);
/*  49 */         query.setLong("lxp", lxp.longValue());
/*  50 */         List<Qmcb_LX_LOG> lis = query.list();
/*  51 */         if (lis.size() > 0) {
/*  52 */           CopyIgnoreProperty.copy(lis.get(0), d);
/*  53 */           CopyIgnoreProperty.copy(li.get(i), d);
/*  54 */           dto.add(d);
/*     */         } 
/*     */       } 
/*     */       
/*  58 */       return dto;
/*  59 */     }  return null;
/*     */   }
/*     */   public List<QmcbLXBC22DTO> infoBC22a(String aac002, String hskw, String lxlx) throws AppException {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     List<QmcbLXBC22DTO> dto = new ArrayList<QmcbLXBC22DTO>();
/*  64 */     StringBuffer hql = new StringBuffer("from Qmcb_LX_BC22 where ");
/*  65 */     if (aac002 != null && !aac002.equals("")) {
/*  66 */       hql.append("aac002='" + aac002 + "' and ");
/*     */     }
/*     */     
/*  69 */     if (hskw != null && !hskw.equals(""))
/*  70 */       if (hskw.equals("1"))
/*  71 */       { hql.append("hskwlsh is not null and "); }
/*  72 */       else { hql.append("hskwlsh is null and "); }
/*     */        
/*  74 */     hql.append("1=1");
/*  75 */     Query query = sess.createQuery(hql.toString());
/*  76 */     List<Qmcb_LX_BC22> li = query.list();
/*     */     
/*  78 */     if (li.size() > 0) {
/*  79 */       for (int i = 0; i < li.size(); i++) {
/*  80 */         QmcbLXBC22DTO d = new QmcbLXBC22DTO();
/*  81 */         Long lxp = ((Qmcb_LX_BC22)li.get(i)).getLxpch();
/*  82 */         String str = "from Qmcb_LX_LOG where lxpch=:lxp";
/*  83 */         if (lxlx != null && !lxlx.equals(""))
/*  84 */           str = String.valueOf(str) + " and lxlx='" + lxlx + "'"; 
/*  85 */         query = sess.createQuery(str);
/*  86 */         query.setLong("lxp", lxp.longValue());
/*  87 */         List<Qmcb_LX_LOG> lis = query.list();
/*  88 */         if (lis.size() > 0) {
/*  89 */           CopyIgnoreProperty.copy(lis.get(0), d);
/*  90 */           CopyIgnoreProperty.copy(li.get(i), d);
/*  91 */           if (((Qmcb_LX_BC22)li.get(i)).getAab001() != null) {
/*  92 */             List<String> aab004 = sess.createSQLQuery("select aab004 from Ae10 where aaz001=" + ((Qmcb_LX_BC22)li.get(i)).getAab001()).list();
/*  93 */             if (aab004.size() > 0)
/*  94 */               d.setAab004(aab004.get(0)); 
/*  95 */           }  if (((Qmcb_LX_BC22)li.get(i)).getAae140() != null) {
/*  96 */             List<String> aae140 = sess.createSQLQuery("select qmcbname from qmcbcode where QMCBCODE='AAE140' and qmcbvalue='" + ((Qmcb_LX_BC22)li.get(i)).getAae140() + "'").list();
/*  97 */             if (aae140.size() > 0)
/*  98 */               d.setAae140(aae140.get(0)); 
/*     */           } 
/* 100 */           dto.add(d);
/*     */         } 
/*     */       } 
/* 103 */       return dto;
/* 104 */     }  return null;
/*     */   }
/*     */   public List<QmcbLXBC21DTO> infoBC21a(String aac002, String hskw, String lxlx) throws AppException {
/* 107 */     HBSession sess = HBUtil.getHBSession();
/* 108 */     List<QmcbLXBC21DTO> dto = new ArrayList<QmcbLXBC21DTO>();
/* 109 */     StringBuffer hql = new StringBuffer("from Qmcb_LX_BC21 where ");
/* 110 */     if (aac002 != null && !aac002.equals("")) {
/* 111 */       hql.append("aac002='" + aac002 + "' and ");
/*     */     }
/*     */     
/* 114 */     if (hskw != null && !hskw.equals(""))
/* 115 */       if (hskw.equals("1"))
/* 116 */       { hql.append("hskwlsh is not null and "); }
/* 117 */       else { hql.append("hskwlsh is null and "); }
/*     */        
/* 119 */     hql.append("1=1");
/* 120 */     Query query = sess.createQuery(hql.toString());
/* 121 */     List<Qmcb_LX_BC21> li = query.list();
/*     */     
/* 123 */     if (li.size() > 0) {
/* 124 */       for (int i = 0; i < li.size(); i++) {
/*     */         
/* 126 */         QmcbLXBC21DTO d = new QmcbLXBC21DTO();
/* 127 */         Long lxp = ((Qmcb_LX_BC21)li.get(i)).getLxpch();
/* 128 */         String str = "from Qmcb_LX_LOG where lxpch=:lxp";
/* 129 */         if (lxlx != null && !lxlx.equals(""))
/* 130 */           str = String.valueOf(str) + " and lxlx='" + lxlx + "'"; 
/* 131 */         query = sess.createQuery(str);
/* 132 */         query.setLong("lxp", lxp.longValue());
/* 133 */         List<Qmcb_LX_LOG> lis = query.list();
/* 134 */         if (lis.size() > 0) {
/* 135 */           CopyIgnoreProperty.copy(lis.get(0), d);
/* 136 */           CopyIgnoreProperty.copy(li.get(i), d);
/*     */           
/* 138 */           if (((Qmcb_LX_BC21)li.get(i)).getAab001() != null && isNumeric(((Qmcb_LX_BC21)li.get(i)).getAab001())) {
/*     */             
/* 140 */             List<String> aab004 = sess.createSQLQuery("select aab004 from Ae10 where aaz001=" + ((Qmcb_LX_BC21)li.get(i)).getAab001()).list();
/* 141 */             if (aab004.size() > 0)
/* 142 */               d.setAab004(aab004.get(0)); 
/* 143 */             if (((Qmcb_LX_BC21)li.get(i)).getAae140() != null) {
/* 144 */               List<String> aae140 = sess.createSQLQuery("select qmcbname from qmcbcode where QMCBCODE='AAE140' and qmcbvalue='" + ((Qmcb_LX_BC21)li.get(i)).getAae140() + "'").list();
/* 145 */               if (aae140.size() > 0) {
/* 146 */                 d.setAae140(aae140.get(0));
/*     */               }
/*     */             } 
/*     */           } 
/* 150 */           dto.add(d);
/*     */         } 
/*     */       } 
/* 153 */       return dto;
/* 154 */     }  return null;
/*     */   }
/*     */   public boolean isNumeric(String str) {
/* 157 */     Pattern pattern = Pattern.compile("[0-9]*");
/* 158 */     Matcher isNum = pattern.matcher(str);
/* 159 */     if (!isNum.matches()) {
/* 160 */       return false;
/*     */     }
/* 162 */     return true;
/*     */   }
/*     */   public List<QmcbLXAB11DTO> infoAB11(String aab001, String aab019, String lxlx) throws AppException {
/* 165 */     HBSession sess = HBUtil.getHBSession();
/* 166 */     List<QmcbLXAB11DTO> dto = new ArrayList<QmcbLXAB11DTO>();
/* 167 */     StringBuffer hql = new StringBuffer("from Qmcb_LX_AB11 where ");
/* 168 */     if (aab001 != null && !aab001.equals("")) {
/* 169 */       hql.append("aab001='" + aab001 + "' and ");
/*     */     }
/*     */     
/* 172 */     if (aab019 != null && !aab019.equals("")) {
/* 173 */       hql.append("aab019='" + aab019 + "' and ");
/*     */     }
/* 175 */     hql.append("1=1");
/* 176 */     Query query = sess.createQuery(hql.toString());
/* 177 */     List<Qmcb_LX_AB11> li = query.list();
/*     */     
/* 179 */     if (li.size() > 0) {
/* 180 */       for (int i = 0; i < li.size(); i++) {
/* 181 */         QmcbLXAB11DTO d = new QmcbLXAB11DTO();
/* 182 */         String lxp = ((Qmcb_LX_AB11)li.get(i)).getLxpch();
/* 183 */         String str = "from Qmcb_LX_LOG where lxpch=:lxp";
/* 184 */         if (lxlx != null && !lxlx.equals(""))
/* 185 */           str = String.valueOf(str) + " and lxlx='" + lxlx + "'"; 
/* 186 */         query = sess.createQuery(str);
/* 187 */         query.setString("lxp", lxp);
/* 188 */         List<Qmcb_LX_LOG> lis = query.list();
/* 189 */         if (lis.size() > 0) {
/* 190 */           CopyIgnoreProperty.copy(lis.get(0), d);
/* 191 */           CopyIgnoreProperty.copy(li.get(i), d);
/* 192 */           dto.add(d);
/*     */         } 
/*     */       } 
/* 195 */       return dto;
/* 196 */     }  return null;
/*     */   }
/*     */   public List<QmcbLXBB01DTO> infoBB01(String bab010, String aae140, String lxlx) throws AppException {
/* 199 */     HBSession sess = HBUtil.getHBSession();
/* 200 */     List<QmcbLXBB01DTO> dto = new ArrayList<QmcbLXBB01DTO>();
/* 201 */     StringBuffer hql = new StringBuffer("from Qmcb_LX_BB01 where ");
/* 202 */     if (bab010 != null && !bab010.equals("")) {
/* 203 */       hql.append("bab010='" + bab010 + "' and ");
/*     */     }
/* 205 */     if (aae140 != null && !aae140.equals("")) {
/* 206 */       List<String> aae140v = sess.createSQLQuery("select qmcbvalue from qmcbcode where QMCBCODE='AAE140' and sbvalue='" + aae140 + "'").list();
/* 207 */       if (aae140v.size() > 0)
/* 208 */         hql.append("aae140='" + (String)aae140v.get(0) + "' and "); 
/*     */     } 
/* 210 */     hql.append("1=1");
/* 211 */     Query query = sess.createQuery(hql.toString());
/* 212 */     List<Qmcb_LX_BB01> li = query.list();
/*     */     
/* 214 */     if (li.size() > 0) {
/* 215 */       for (int i = 0; i < li.size(); i++) {
/* 216 */         QmcbLXBB01DTO d = new QmcbLXBB01DTO();
/* 217 */         List<String> aae140b = sess.createSQLQuery("select qmcbname from qmcbcode where QMCBCODE='AAE140' and qmcbvalue='" + ((Qmcb_LX_BB01)li.get(i)).getAae140() + "'").list();
/* 218 */         String lxp = ((Qmcb_LX_BB01)li.get(i)).getLxpch();
/* 219 */         String str = "from Qmcb_LX_LOG where lxpch=:lxp";
/* 220 */         if (lxlx != null && !lxlx.equals(""))
/* 221 */           str = String.valueOf(str) + " and lxlx='" + lxlx + "'"; 
/* 222 */         query = sess.createQuery(str);
/* 223 */         query.setString("lxp", lxp);
/* 224 */         List<Qmcb_LX_LOG> lis = query.list();
/* 225 */         if (lis.size() > 0) {
/* 226 */           CopyIgnoreProperty.copy(lis.get(0), d);
/* 227 */           CopyIgnoreProperty.copy(li.get(i), d);
/* 228 */           if (aae140b.size() > 0)
/* 229 */             d.setAae140(aae140b.get(0)); 
/* 230 */           dto.add(d);
/*     */         } 
/*     */       } 
/* 233 */       return dto;
/* 234 */     }  return null;
/*     */   }
/*     */   public List<QmcbLXBB02DTO> infoBB02(String tyshxydm, String lxlx) throws AppException {
/* 237 */     HBSession sess = HBUtil.getHBSession();
/* 238 */     List<QmcbLXBB02DTO> dto = new ArrayList<QmcbLXBB02DTO>();
/* 239 */     StringBuffer hql = new StringBuffer("from Qmcb_LX_BB02 where ");
/* 240 */     if (tyshxydm != null && !tyshxydm.equals("")) {
/* 241 */       hql.append("tyshxydm='" + tyshxydm + "' and ");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 247 */     hql.append("1=1");
/* 248 */     Query query = sess.createQuery(hql.toString());
/* 249 */     List<Qmcb_LX_BB02> li = query.list();
/*     */     
/* 251 */     if (li.size() > 0) {
/* 252 */       for (int i = 0; i < li.size(); i++) {
/* 253 */         QmcbLXBB02DTO d = new QmcbLXBB02DTO();
/* 254 */         String lxp = ((Qmcb_LX_BB02)li.get(i)).getLxpch();
/* 255 */         String str = "from Qmcb_LX_LOG where lxpch=:lxp";
/* 256 */         if (lxlx != null && !lxlx.equals(""))
/* 257 */           str = String.valueOf(str) + " and lxlx='" + lxlx + "'"; 
/* 258 */         query = sess.createQuery(str);
/* 259 */         query.setString("lxp", lxp);
/* 260 */         List<Qmcb_LX_LOG> lis = query.list();
/* 261 */         if (lis.size() > 0) {
/* 262 */           CopyIgnoreProperty.copy(lis.get(0), d);
/* 263 */           CopyIgnoreProperty.copy(li.get(i), d);
/* 264 */           dto.add(d);
/*     */         } 
/*     */       } 
/* 267 */       return dto;
/* 268 */     }  return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\QMCBLX\bs\LxiInfoSelect.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
