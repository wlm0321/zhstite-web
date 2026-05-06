/*     */ package WEB.com.insigma.siis.local.business.civilrelief.childrendifficulties;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hxk1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hxk2;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilrelief.childrendifficulties.ChildrendifficultieDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.DecimalFormat;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class ChildrendifficultiesBS
/*     */   extends BSSupport
/*     */ {
/*     */   public ChildrendifficultieDTO checkPerson(String aac001) throws Exception {
/*  43 */     ChildrendifficultieDTO dto = new ChildrendifficultieDTO();
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  49 */     List<Hkc1> hkc1lst = sess.createQuery("from Hkc1 b where b.aac001 = " + aac001 + " and b.aae100 = '1'and exists (from Hkc2 c where b.hkc001 = c.id.hkc001 and c.hkc305 = '1')").list();
/*  50 */     List<Ac01> ac01lst = sess.createQuery("from Ac01 where aac001 = " + aac001).list();
/*  51 */     if (hkc1lst.size() == 0 || ac01lst.size() == 0) {
/*  52 */       throw new Exception("鏌ヨ涓嶅埌璇ヤ汉鍛樼浉鍏充俊鎭?);
/*     */     }
/*  54 */     if (hkc1lst.size() != 0) {
/*  55 */       Hkc1 hkc1 = hkc1lst.get(0);
/*  56 */       BeanUtil.propertyCopy(hkc1, dto);
/*     */     } 
/*  58 */     if (ac01lst.size() != 0) {
/*  59 */       Ac01 ac01 = ac01lst.get(0);
/*  60 */       dto.setAae135(ac01.getAae135());
/*     */     } 
/*  62 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public ChildrendifficultieDTO getSalvage(String hxk002, String hkc001, String aac001) throws Exception {
/*  67 */     if (hxk002 == null || hxk002.equals("")) {
/*  68 */       throw new Exception("鑾峰彇鏁戝姪绫诲埆澶辫触锛?);
/*     */     }
/*  70 */     ChildrendifficultieDTO dto = new ChildrendifficultieDTO();
/*  71 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy");
/*  72 */     String date = sdf.format(new Date());
/*  73 */     int year = Integer.parseInt(date) - 1;
/*  74 */     String sql = "select eia007 from iaa1_jz where eia003 = '1001' and eia004 = " + hxk002;
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*  76 */     CommonQueryBS query = new CommonQueryBS();
/*  77 */     query.setConnection(sess.connection());
/*  78 */     query.setQuerySQL(sql);
/*  79 */     Vector<?> vector = query.query();
/*  80 */     Iterator<?> iterator = vector.iterator();
/*  81 */     while (iterator.hasNext()) {
/*  82 */       HashMap tmp = (HashMap)iterator.next();
/*  83 */       String eia007 = tmp.get("eia007").toString();
/*  84 */       String sql1 = "select eaa023 from aa02 where  eaa022 = '802' and substr(eaa021,0,4)=" + year;
/*  85 */       CommonQueryBS query1 = new CommonQueryBS();
/*  86 */       query1.setConnection(sess.connection());
/*  87 */       query1.setQuerySQL(sql1);
/*  88 */       Vector<?> vector1 = query1.query();
/*  89 */       Iterator<?> iterator1 = vector1.iterator();
/*  90 */       while (iterator1.hasNext()) {
/*  91 */         HashMap tmp1 = (HashMap)iterator1.next();
/*  92 */         String eaa023 = tmp1.get("eaa023").toString();
/*  93 */         dto.setHxk003(eia007);
/*  94 */         String b = eia007;
/*  95 */         if (hxk002.equals("4")) {
/*  96 */           b = change(year, hkc001, aac001, eia007);
/*     */         }
/*  98 */         String a = b.replace(":rjzc", eaa023);
/*  99 */         String sql2 = "Select " + a + " hkc038 from dual";
/* 100 */         CommonQueryBS query2 = new CommonQueryBS();
/* 101 */         query2.setConnection(sess.connection());
/* 102 */         query2.setQuerySQL(sql2);
/* 103 */         Vector<?> vector2 = query2.query();
/* 104 */         Iterator<?> iterator2 = vector2.iterator();
/* 105 */         while (iterator2.hasNext()) {
/* 106 */           HashMap tmp2 = (HashMap)iterator2.next();
/* 107 */           Double hkc0381 = Double.valueOf(Double.parseDouble(tmp2.get("hkc038").toString()));
/* 108 */           DecimalFormat df = new DecimalFormat("#.00");
/* 109 */           Double hkc038 = Double.valueOf(Double.parseDouble(df.format(hkc0381)));
/* 110 */           if (hkc038.doubleValue() <= 0.0D) {
/* 111 */             throw new AppException("鏁戝姪閲戦涓? + hkc038 + ",鏄竴涓礋鏁帮紝璇锋鏌ヨ绠楀叕寮? + eia007 + "鍜屼笂骞村害鍩庨晣灞呮皯浜哄潎鏀嚭");
/*     */           }
/* 113 */           dto.setHkc038(hkc038);
/*     */         } 
/*     */       } 
/*     */     } 
/* 117 */     return dto;
/*     */   }
/*     */   
/*     */   public String change(int year, String hkc001, String aac001, String eia007) throws AppException {
/* 121 */     HBSession sess = HBUtil.getHBSession();
/* 122 */     String sql1 = "select eaa023 from aa02 where  eaa022 = '808' ";
/* 123 */     CommonQueryBS query1 = new CommonQueryBS();
/* 124 */     query1.setConnection(sess.connection());
/* 125 */     query1.setQuerySQL(sql1);
/* 126 */     Vector<?> vector1 = query1.query();
/* 127 */     Iterator<?> iterator1 = vector1.iterator();
/* 128 */     while (iterator1.hasNext()) {
/* 129 */       HashMap tmp1 = (HashMap)iterator1.next();
/* 130 */       String gu = tmp1.get("eaa023").toString();
/* 131 */       String sql = "select hkc013,hkc077 from hkc1 where hkc001=" + hkc001;
/* 132 */       CommonQueryBS query = new CommonQueryBS();
/* 133 */       query.setConnection(sess.connection());
/* 134 */       query.setQuerySQL(sql);
/* 135 */       Vector<?> vector = query.query();
/* 136 */       Iterator<?> iterator = vector.iterator();
/* 137 */       while (iterator.hasNext()) {
/* 138 */         HashMap tmp = (HashMap)iterator.next();
/* 139 */         String household = tmp.get("hkc013").toString();
/* 140 */         String hkc077 = tmp.get("hkc077").toString();
/* 141 */         if (household.equals("1")) {
/* 142 */           String sql2 = "select eaa023 from aa02 where  eaa022 = '800' and substr(eaa021,0,4)=" + year;
/* 143 */           CommonQueryBS query2 = new CommonQueryBS();
/* 144 */           query2.setConnection(sess.connection());
/* 145 */           query2.setQuerySQL(sql2);
/* 146 */           Vector<?> vector2 = query2.query();
/* 147 */           Iterator<?> iterator2 = vector2.iterator();
/* 148 */           while (iterator2.hasNext()) {
/* 149 */             HashMap tmp2 = (HashMap)iterator2.next();
/* 150 */             String standard = tmp2.get("eaa023").toString();
/* 151 */             String sql3 = "select hkc028,hkc029 from hkc2 where aac001 =" + aac001;
/* 152 */             CommonQueryBS query3 = new CommonQueryBS();
/* 153 */             query3.setConnection(sess.connection());
/* 154 */             query3.setQuerySQL(sql3);
/* 155 */             Vector<?> vector3 = query3.query();
/* 156 */             Iterator<?> iterator3 = vector3.iterator();
/* 157 */             while (iterator3.hasNext()) {
/* 158 */               HashMap tmp3 = (HashMap)iterator3.next();
/* 159 */               String hkc028 = tmp3.get("hkc028").toString();
/* 160 */               String hkc029 = tmp3.get("hkc029").toString();
/* 161 */               if (hkc028.equals("6")) {
/* 162 */                 String c = eia007.replace(":ydbj", standard);
/* 163 */                 return c;
/*     */               } 
/* 165 */               if (!hkc028.equals("6") && hkc029.equals("13")) {
/* 166 */                 String c = eia007.replace(":ydbj", gu);
/* 167 */                 return c;
/*     */               } 
/* 169 */               if (!hkc028.equals("6") && !hkc029.equals("13")) {
/* 170 */                 String sql4 = "from Hkc2 a where a.id.hkc001 = " + hkc001 + " and a.hkc028='6'";
/* 171 */                 int size = sess.createSQLQuery(sql4).list().size();
/* 172 */                 String sql5 = "from Hkc2 a where a.id.hkc001 = " + hkc001 + " and a.hkc028<>'6' and a.hkc029='13'";
/* 173 */                 int size1 = sess.createSQLQuery(sql5).list().size();
/* 174 */                 String d = (new StringBuilder(String.valueOf(Integer.parseInt(hkc077) - Integer.parseInt(standard) * size - Integer.parseInt(gu) * size1))).toString();
/* 175 */                 String c = eia007.replace(":ydbj", d);
/* 176 */                 return c;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 181 */         if (household.equals("2")) {
/* 182 */           String sql2 = "select eaa023 from aa02 where  eaa022 = '800' and substr(eaa021,0,4)=" + year;
/* 183 */           CommonQueryBS query2 = new CommonQueryBS();
/* 184 */           query2.setConnection(sess.connection());
/* 185 */           query2.setQuerySQL(sql2);
/* 186 */           Vector<?> vector2 = query2.query();
/* 187 */           Iterator<?> iterator2 = vector2.iterator();
/* 188 */           while (iterator2.hasNext()) {
/* 189 */             HashMap tmp2 = (HashMap)iterator2.next();
/* 190 */             String standard = tmp2.get("eaa023").toString();
/* 191 */             String sql3 = "select hkc028,hkc029 from hkc2 where aac001 =" + aac001;
/* 192 */             CommonQueryBS query3 = new CommonQueryBS();
/* 193 */             query3.setConnection(sess.connection());
/* 194 */             query3.setQuerySQL(sql3);
/* 195 */             Vector<?> vector3 = query3.query();
/* 196 */             Iterator<?> iterator3 = vector3.iterator();
/* 197 */             while (iterator3.hasNext()) {
/* 198 */               HashMap tmp3 = (HashMap)iterator3.next();
/* 199 */               String hkc028 = tmp3.get("eaa028").toString();
/* 200 */               String hkc029 = tmp3.get("eaa029").toString();
/* 201 */               if (hkc028.equals("6")) {
/* 202 */                 String c = eia007.replace(":ydbj", standard);
/* 203 */                 return c;
/*     */               } 
/* 205 */               if (!hkc028.equals("6") && hkc029.equals("13")) {
/* 206 */                 String c = eia007.replace(":ydbj", gu);
/* 207 */                 return c;
/*     */               } 
/* 209 */               if (!hkc028.equals("6") && !hkc029.equals("13")) {
/* 210 */                 String sql4 = "from Hkc2 a where a.id.hkc001 = " + hkc001 + " and a.hkc028='6'";
/* 211 */                 int size = sess.createSQLQuery(sql4).list().size();
/* 212 */                 String sql5 = "from Hkc2 a where a.id.hkc001 = " + hkc001 + " and a.hkc028<>'6' and a.hkc029='13'";
/* 213 */                 int size1 = sess.createSQLQuery(sql5).list().size();
/* 214 */                 String d = (new StringBuilder(String.valueOf(Integer.parseInt(hkc077) - Integer.parseInt(standard) * size - Integer.parseInt(gu) * size1))).toString();
/* 215 */                 String c = eia007.replace(":ydbj", d);
/* 216 */                 return c;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 223 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(ChildrendifficultieDTO dto) throws AppException, ParseException {
/* 228 */     HBSession sess = HBUtil.getHBSession();
/* 229 */     Hxk1 hxk1 = new Hxk1();
/* 230 */     SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
/* 231 */     String date = df.format(new Date());
/* 232 */     Date date2 = df.parse(date);
/* 233 */     String year1 = dto.getAae135().substring(6, 10);
/* 234 */     String year = (new StringBuilder(String.valueOf(Integer.parseInt(year1) + 18))).toString();
/* 235 */     String da = dto.getAae135().substring(10, 14);
/* 236 */     String date1 = String.valueOf(year) + da;
/* 237 */     hxk1.setAac001(dto.getAac001());
/* 238 */     hxk1.setAae013(dto.getAae013());
/* 239 */     hxk1.setAae030(Long.valueOf(Long.parseLong(date)));
/* 240 */     hxk1.setAae031(Long.valueOf(Long.parseLong(date1)));
/* 241 */     hxk1.setAae100("0");
/* 242 */     hxk1.setAaz002(dto.getAaz002());
/* 243 */     hxk1.setHkc001(dto.getHkc001());
/* 244 */     hxk1.setHkc035(date2);
/* 245 */     hxk1.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 246 */     hxk1.setHkc037("");
/* 247 */     hxk1.setHkc038(dto.getHkc038().toString());
/* 248 */     hxk1.setHxk001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HXK001"))));
/* 249 */     hxk1.setHxk002(dto.getHxk002());
/* 250 */     hxk1.setHxk003(dto.getHxk003());
/* 251 */     hxk1.setAae008(dto.getAae008());
/* 252 */     hxk1.setAae010(dto.getAae010());
/* 253 */     sess.save(hxk1);
/* 254 */     Hxk2 hxk2 = new Hxk2();
/* 255 */     hxk2.setHxk099(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HXK099"))));
/* 256 */     hxk2.setAac001(dto.getAac001());
/* 257 */     hxk2.setAae013(dto.getAae013());
/* 258 */     hxk2.setAae030(Long.valueOf(Long.parseLong(date)));
/* 259 */     hxk2.setAae031(Long.valueOf(Long.parseLong(date1)));
/* 260 */     hxk2.setAae100("0");
/* 261 */     hxk2.setAaz002(dto.getAaz002());
/* 262 */     hxk2.setHkc001(dto.getHkc001());
/* 263 */     hxk2.setHkc035(date2);
/* 264 */     hxk2.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 265 */     hxk2.setHkc037("");
/* 266 */     hxk2.setHkc038(dto.getHkc038().toString());
/* 267 */     hxk2.setHxk001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HXK001"))));
/* 268 */     hxk2.setHxk002(dto.getHxk002());
/* 269 */     hxk2.setHxk003(dto.getHxk003());
/* 270 */     hxk2.setAae008(dto.getAae008());
/* 271 */     hxk2.setAae010(dto.getAae010());
/* 272 */     sess.save(hxk2);
/* 273 */     sess.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilrelief\childrendifficulties\ChildrendifficultiesBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
