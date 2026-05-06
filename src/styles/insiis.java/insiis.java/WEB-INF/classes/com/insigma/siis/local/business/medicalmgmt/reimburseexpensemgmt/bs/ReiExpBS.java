/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kcz3;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CheckDupReiDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReiExpBS
/*     */   extends BSSupport
/*     */ {
/*     */   public RetCodeDTO checkBusVal(Long aac001, String aka130, Long aae031) {
/*  33 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkDupReimburse(CheckDupReiDTO cdrDTO) {
/*  42 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkMedReiReg(QueryExpMasterDTO qemDTO) throws AppException {
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     RetCodeDTO rcDTO = new RetCodeDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  74 */     if (qemDTO.getAka130().equals("23") || qemDTO.getAka130().equals("28") || qemDTO.getAka130().equals("13")) {
/*  75 */       Query query = sess
/*  76 */         .createQuery("from Kc41 a where a.aka083 in('32','35','39') and a.aka084 in('0','1') and a.aae016='1' and a.aac001=:aac001 and a.aae030<=:aae030 and nvl(a.aae031,99999999)>=:aae030 ");
/*     */       
/*  78 */       query.setLong("aac001", qemDTO.getAac001().longValue());
/*  79 */       query.setLong("aae030", DateUtil.strDateToNum(qemDTO.getAae030()).longValue());
/*     */       
/*  81 */       List<Kc41> kc41List2 = query.list();
/*  82 */       if (kc41List2.size() > 0) {
/*  83 */         if (kc41List2.size() > 1) {
/*  84 */           rcDTO.setFlag("1");
/*     */         } else {
/*     */           
/*  87 */           rcDTO.setFlag("0");
/*     */         } 
/*  89 */         Long aaz267 = ((Kc41)kc41List2.get(0)).getAaz267();
/*  90 */         SQLQuery sQLQuery = sess.createSQLQuery("select a.aaz294,a.akc172 from kc42 a where a.aaz267=" + aaz267);
/*  91 */         if (sQLQuery.list().size() == 0) {
/*  92 */           throw new AppException("鐤剧梾锛屽尰闄俊鎭笉瀛樺湪锛?);
/*     */         }
/*  94 */         rcDTO.setList(sQLQuery.list());
/*     */       } else {
/*     */         
/*  97 */         rcDTO.setFlag("-1");
/*     */       } 
/*     */     } 
/* 100 */     if (qemDTO.getAka130().equals("15")) {
/* 101 */       Query query = sess
/* 102 */         .createQuery("from Kc41 a where a.aac001=:aac001 and a.aae016='1' and a.aae030<=:aae030 and a.aka083='33' and a.aae031 is null");
/* 103 */       query.setLong("aac001", qemDTO.getAac001().longValue());
/* 104 */       query.setLong("aae030", DateUtil.strDateToNum(qemDTO.getAae030()).longValue());
/* 105 */       List<Kc41> kc41List = query.list();
/* 106 */       Query query1 = sess
/* 107 */         .createQuery("from Kc41 a where a.aac001=:aac001 and a.aae016='1' and a.aae030<=:aae030 and a.aae031>=:aae031 and a.aka083='33' and a.aae031 is not null");
/* 108 */       query1.setLong("aac001", qemDTO.getAac001().longValue());
/* 109 */       query1.setLong("aae030", DateUtil.strDateToNum(qemDTO.getAae030()).longValue());
/* 110 */       query1.setLong("aae031", DateUtil.strDateToNum(qemDTO.getAae031()).longValue());
/* 111 */       List<Kc41> kc41List1 = query1.list();
/*     */       
/* 113 */       if (kc41List.size() > 0 || kc41List1.size() > 0) {
/* 114 */         Long aaz267 = null;
/* 115 */         if (kc41List.size() > 0) {
/* 116 */           aaz267 = ((Kc41)kc41List.get(0)).getAaz267();
/*     */         } else {
/* 118 */           aaz267 = ((Kc41)kc41List1.get(0)).getAaz267();
/*     */         } 
/* 120 */         rcDTO.setEspflag("0");
/* 121 */         SQLQuery sQLQuery = sess.createSQLQuery("select a.aka120,a.aka121,a.aaz107,b.aae044 from kc47 a,kb01 b where a.aaz107=b.aaz107 and a.aaz267=" + aaz267);
/* 122 */         if (sQLQuery.list().size() == 0) {
/* 123 */           throw new AppException("鐤剧梾锛屽尰闄俊鎭笉瀛樺湪锛?);
/*     */         }
/* 125 */         rcDTO.setList(sQLQuery.list());
/*     */       } else {
/*     */         
/* 128 */         rcDTO.setEspflag("-1");
/*     */       } 
/*     */     } 
/* 131 */     if (qemDTO.getAka130().equals("26")) {
/* 132 */       Query query = sess
/* 133 */         .createQuery("from Kc41 a where a.aac001=:aac001 and a.aae016='1' and a.aae030<=:aae030 and a.aka083='41' and a.aae031 is null");
/* 134 */       query.setLong("aac001", qemDTO.getAac001().longValue());
/* 135 */       query.setLong("aae030", DateUtil.strDateToNum(qemDTO.getAae031()).longValue());
/* 136 */       List<Kc41> kc41List = query.list();
/* 137 */       Query query1 = sess
/* 138 */         .createQuery("from Kc41 a where a.aac001=:aac001 and a.aae016='1' and a.aae030<=:aae030 and a.aae031>=:aae031 and a.aka083='41' and a.aae031 is not null");
/* 139 */       query1.setLong("aac001", qemDTO.getAac001().longValue());
/* 140 */       query1.setLong("aae030", DateUtil.strDateToNum(qemDTO.getAae030()).longValue());
/* 141 */       query1.setLong("aae031", DateUtil.strDateToNum(qemDTO.getAae031()).longValue());
/* 142 */       List<Kc41> kc41List1 = query1.list();
/* 143 */       if (kc41List.size() > 0 || kc41List1.size() > 0) {
/* 144 */         Long aaz267 = null;
/* 145 */         if (kc41List.size() > 0) {
/* 146 */           aaz267 = ((Kc41)kc41List.get(0)).getAaz267();
/*     */         } else {
/* 148 */           aaz267 = ((Kc41)kc41List1.get(0)).getAaz267();
/*     */         } 
/* 150 */         SQLQuery sQLQuery = sess.createSQLQuery("select a.aka120,a.aka121,a.aaz107,b.aae044 from kc46 a,kb01 b where a.aaz107=b.aaz107 and a.aaz267=" + aaz267);
/* 151 */         if (sQLQuery.list().size() == 0) {
/* 152 */           throw new AppException("鐤剧梾锛屽尰闄俊鎭笉瀛樺湪锛?);
/*     */         }
/* 154 */         rcDTO.setList(sQLQuery.list());
/*     */         
/* 156 */         rcDTO.setBedflag("0");
/*     */       } else {
/*     */         
/* 159 */         rcDTO.setBedflag("-1");
/*     */       } 
/*     */     } 
/* 162 */     if (qemDTO.getAka130().equals("18") || qemDTO.getAka130().equals("19")) {
/* 163 */       SQLQuery sQLQuery = sess.createSQLQuery("select a.aka120,a.aka121,a.aaz107,b.aae044 from kc66 a,kb01 b,kc41 c  where a.aaz107=b.aaz107 and a.aaz267=c.aaz267 and c.aac001=:aac001 and c.aka083='37' and c.aae016='1'  and c.aae030<=:aae030 and nvl(c.aae031,99999999)>=:aae031 ");
/*     */ 
/*     */       
/* 166 */       sQLQuery.setLong("aac001", qemDTO.getAac001().longValue());
/* 167 */       sQLQuery.setLong("aae030", DateUtil.strDateToNum(qemDTO.getAae030()).longValue());
/* 168 */       sQLQuery.setLong("aae031", DateUtil.strDateToNum(qemDTO.getAae031()).longValue());
/* 169 */       if (sQLQuery.list().size() == 0) {
/* 170 */         rcDTO.setChrflag("-1");
/*     */       } else {
/* 172 */         rcDTO.setList(sQLQuery.list());
/* 173 */         rcDTO.setChrflag("0");
/*     */       } 
/*     */     } 
/*     */     
/* 177 */     return rcDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkMedReiReg1(QueryExpMasterDTO qemDTO) throws AppException {
/* 187 */     HBSession sess = HBUtil.getHBSession();
/* 188 */     String panduan = "";
/* 189 */     RetCodeDTO rcDTO = new RetCodeDTO();
/*     */     
/* 191 */     String sql = new String();
/* 192 */     sql = " and a.aac001=" + qemDTO.getAac001();
/* 193 */     sql = String.valueOf(sql) + " and  (a.eke131>=to_date(" + qemDTO.getAae031() + ",'yyyymmdd') or a.eke131 is null )";
/* 194 */     sql = String.valueOf(sql) + " and a.eke130<=to_date(" + qemDTO.getAae031() + ",'yyyymmdd')";
/* 195 */     panduan = sess.createSQLQuery("select count(1) from kci2 a,kci5 b  where a.aaz217=b.aaz217   and a.aka078='2'   " + sql).uniqueResult().toString();
/* 196 */     if (panduan.equals("0")) {
/* 197 */       rcDTO.setFlag("0");
/*     */     } else {
/* 199 */       rcDTO.setFlag("-1");
/*     */     } 
/* 201 */     if (qemDTO.getAka130().equals("21") || qemDTO.getAka130().equals("22") || qemDTO.getAka130().equals("23") || qemDTO.getAka130().equals("24") || qemDTO.getAka130().equals("25") || qemDTO.getAka130().equals("26")) {
/* 202 */       String sql1 = new String();
/* 203 */       sql1 = " and a.aac001=" + qemDTO.getAac001();
/* 204 */       sql1 = String.valueOf(sql1) + " and a.eke131>to_date(" + qemDTO.getAae030() + ",'yyyymmdd')";
/* 205 */       sql1 = String.valueOf(sql1) + " and a.eke130<to_date(" + qemDTO.getAae030() + ",'yyyymmdd')";
/* 206 */       panduan = sess.createSQLQuery("select count(1) from Kc29 a ,kc25 b where  a.aaz217=b.aaz217 and b.aka077='0'  and  a.aka078='2'" + sql1).uniqueResult().toString();
/* 207 */       if (panduan.equals("0")) {
/* 208 */         rcDTO.setFlag2("0");
/*     */       } else {
/* 210 */         rcDTO.setFlag2("-1");
/*     */       } 
/*     */     } 
/* 213 */     if (qemDTO.getAka130().equals("21") || qemDTO.getAka130().equals("22") || qemDTO.getAka130().equals("23") || qemDTO.getAka130().equals("24") || qemDTO.getAka130().equals("25") || qemDTO.getAka130().equals("26")) {
/* 214 */       String sql1 = new String();
/* 215 */       sql1 = " and a.aac001=" + qemDTO.getAac001();
/* 216 */       sql1 = String.valueOf(sql1) + " and a.eke131>to_date(" + qemDTO.getAae031() + ",'yyyymmdd')";
/* 217 */       sql1 = String.valueOf(sql1) + " and a.eke130<to_date(" + qemDTO.getAae031() + ",'yyyymmdd')";
/* 218 */       panduan = sess.createSQLQuery("select count(1)  from Kc29 a,kc25 b where  a.aaz217=b.aaz217 and b.aka077='0' and a.aka078='2'" + sql1).uniqueResult().toString();
/* 219 */       if (panduan.equals("0")) {
/* 220 */         rcDTO.setFlag3("0");
/*     */       } else {
/* 222 */         rcDTO.setFlag3("-1");
/*     */       } 
/*     */     } 
/* 225 */     if (qemDTO.getAka130().equals("21") || qemDTO.getAka130().equals("22") || qemDTO.getAka130().equals("23") || qemDTO.getAka130().equals("24") || qemDTO.getAka130().equals("25") || qemDTO.getAka130().equals("26")) {
/* 226 */       String sql1 = new String();
/* 227 */       sql1 = " and a.aac001=" + qemDTO.getAac001();
/* 228 */       sql1 = String.valueOf(sql1) + " and a.eke131<=to_date(" + qemDTO.getAae031() + ",'yyyymmdd')";
/* 229 */       sql1 = String.valueOf(sql1) + " and a.eke130>=to_date(" + qemDTO.getAae030() + ",'yyyymmdd')";
/* 230 */       panduan = sess.createSQLQuery("select count(1)  from Kc29 a,kc25 b where  a.aaz217=b.aaz217 and b.aka077='0' and a.aka078='2'" + sql1).uniqueResult().toString();
/* 231 */       if (!panduan.equals("0"))
/*     */       {
/*     */         
/* 234 */         rcDTO.setFlag3("-1");
/*     */       }
/*     */     } 
/* 237 */     Query query1 = null;
/* 238 */     Query query2 = null;
/* 239 */     String sub = qemDTO.getEke009();
/* 240 */     String[] eke009_data = (String[])null;
/* 241 */     String ss = "";
/* 242 */     if (sub.indexOf(",") >= 0) {
/* 243 */       eke009_data = sub.split(",");
/* 244 */       for (int i = 0; i < eke009_data.length; i++) {
/* 245 */         String s = "select count(1) from Kc29 a,Kc25 b where a.aaz217=b.aaz217 and   a.eke009 like   '%" + eke009_data[i] + "%'" + "  and a.aaz107=" + qemDTO.getAaz107();
/* 246 */         ss = sess.createSQLQuery(s).uniqueResult().toString();
/* 247 */         if (ss.equals("0")) {
/* 248 */           rcDTO.setFlag1("0");
/*     */         } else {
/* 250 */           rcDTO.setFlag1("1");
/* 251 */           rcDTO.setEke009(eke009_data[i]);
/*     */           
/*     */           break;
/*     */         } 
/* 255 */         query2 = sess.createQuery("from Kcz3 a where a.aac001=:aac001 and a.aka130=:aka130 and a.aaz107=:aaz107 and a.eke009=:eke009 and a.eaz030='2'");
/* 256 */         query2.setLong("aac001", qemDTO.getAac001().longValue());
/* 257 */         query2.setString("aka130", qemDTO.getAka130());
/* 258 */         query2.setString("eke009", eke009_data[i]);
/* 259 */         query2.setLong("aaz107", qemDTO.getAaz107().longValue());
/*     */         
/* 261 */         List<Kcz3> kcz3Lst = query2.list();
/* 262 */         if (kcz3Lst.size() > 0) {
/* 263 */           rcDTO.setFlag4("1");
/*     */           break;
/*     */         } 
/* 266 */         rcDTO.setFlag4("0");
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 271 */     List<Kb01> kb01List = sess.createQuery(
/* 272 */         "from Kb01 where aaz107=:aaz107").setLong("aaz107", 
/* 273 */         qemDTO.getAaz107().longValue()).list();
/* 274 */     if (kb01List.size() == 0) {
/* 275 */       throw new AppException("璇ュ尰闄俊鎭笉瀛樺湪");
/*     */     }
/* 277 */     query1 = sess.createQuery("from Kc41 a where a.aka083 in('31','43','34') and a.aae016='1' and a.aae031 is null and a.aac001=:aac001 and a.aae030<=:aae030  ");
/* 278 */     query1.setLong("aac001", qemDTO.getAac001().longValue());
/* 279 */     query1.setLong("aae030", (new Long(qemDTO.getAae030())).longValue());
/* 280 */     List<Kc41> kc41List = query1.list();
/* 281 */     query2 = sess.createQuery("from Kc41 a where a.aka083  in('31','43','34') and a.aae016='1' and a.aac001=:aac001 and a.aae031>=:aae031 and a.aae030<=:aae030 ");
/* 282 */     query2.setLong("aac001", qemDTO.getAac001().longValue());
/* 283 */     query2.setLong("aae030", (new Long(qemDTO.getAae030())).longValue());
/* 284 */     query2.setLong("aae031", (new Long(qemDTO.getAae031())).longValue());
/* 285 */     List<Kc41> kc41List1 = query2.list();
/* 286 */     if (kc41List.size() > 0 || kc41List1.size() > 0) {
/* 287 */       rcDTO.setFlag5("0");
/*     */     } else {
/* 289 */       rcDTO.setFlag5("-1");
/*     */     } 
/* 291 */     return rcDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkPerVal(String aac001, String ake010) {
/* 302 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO hasReturnRec(CheckDupReiDTO rcDTO) {
/* 311 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\ReiExpBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
