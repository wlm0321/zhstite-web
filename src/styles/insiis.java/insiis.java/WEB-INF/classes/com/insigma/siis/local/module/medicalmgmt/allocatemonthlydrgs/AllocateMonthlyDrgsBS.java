/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysuser;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf12;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf24;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgs.AllocateMonthlyDrgsDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AllocateMonthlyDrgsBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDrgsDTO amdto) throws AppException {
/*  43 */     List<AllocateMonthlyDrgsDTO> return_List = new ArrayList<AllocateMonthlyDrgsDTO>();
/*  44 */     if (amdto.getEke108().equals("100")) {
/*  45 */       amdto.setEke108("20");
/*  46 */       queryAll(amdto, return_List);
/*  47 */       amdto.setEke108("25");
/*  48 */       queryAll(amdto, return_List);
/*  49 */       amdto.setEke108("27");
/*  50 */       queryAll(amdto, return_List);
/*     */     } else {
/*  52 */       queryAll(amdto, return_List);
/*     */     } 
/*  54 */     return return_List;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void queryAll(AllocateMonthlyDrgsDTO amdto, List<AllocateMonthlyDrgsDTO> listAll) throws AppException {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     StringBuffer sql = new StringBuffer();
/*  62 */     String akb022 = null;
/*  63 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  64 */       akb022 = " in ('1','4') ";
/*     */     } else {
/*  66 */       akb022 = " = '" + amdto.getAkb022() + "' ";
/*     */     } 
/*  68 */     if (amdto.getAka018().equals("0")) {
/*  69 */       sql
/*  70 */         .append("select b.akb020,b.aaz107,b.aae044,b.aae008,b.aae009,b.aae010 from  Kb01 b where b.akb022 " + 
/*  71 */           akb022 + 
/*  72 */           " and b.aaz107 in (select distinct a.aaz107 from Kc25 a where a.aaz107 = b.aaz107 and a.ekz025='1' " + 
/*  73 */           " and a.aka030='2' and a.eke111 is not null and (a.Aaz272 Is Null Or Not exists(Select 1 From Kf24 cc Where cc.aaz272=a.aaz272 And cc.Eaz002 <> '2'And cc.Aae016 <> '2')) ");
/*     */       
/*  75 */       if (amdto.getEke108().equals("20")) {
/*  76 */         sql.append(" and a.eae020 in ('20','24','29') ");
/*  77 */       } else if (amdto.getEke108().equals("27")) {
/*  78 */         sql.append(" and a.eae020 in ('27') ");
/*  79 */       } else if (amdto.getEke108().equals("25")) {
/*  80 */         sql.append(" and a.eae020 in ('25') ");
/*     */       } 
/*  82 */       if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  83 */         sql
/*  84 */           .append(" and (b.akb022 = '4' and b.aaz107 in (31010020014,31010020007,31010020002) or b.akb022 = '1') ");
/*     */       }
/*  86 */       if (amdto.getAkb022().equals("4") && (
/*  87 */         amdto.getParam1().equals("44") || 
/*  88 */         amdto.getParam1().equals("441"))) {
/*  89 */         sql
/*  90 */           .append(" and a.aaz107 not in (31010020014,31010020007,31010020002) ");
/*     */       }
/*  92 */       if (amdto.getEke111_bg() != null && 
/*  93 */         !amdto.getEke111_bg().equals("")) {
/*  94 */         sql.append(" and a.ake010 >=" + 
/*  95 */             DateUtil.strDateToNum(amdto.getEke111_bg()));
/*     */       }
/*  97 */       if (amdto.getEke111_ed() != null && 
/*  98 */         !amdto.getEke111_ed().equals("")) {
/*  99 */         sql.append(" and a.ake010 <=" + 
/* 100 */             DateUtil.strDateToNum(amdto.getEke111_ed()));
/*     */       }
/* 102 */       sql
/* 103 */         .append(") and b.aaz107 not in (select k.aaz107 from Kf24 k where eaz002<>'2' and aae016<>'2' ");
/*     */       
/* 105 */       if (amdto.getEke108() != null && !amdto.getEke108().equals("")) {
/* 106 */         sql.append(" and k.eke108='" + amdto.getEke108() + "'");
/*     */       }
/*     */       
/* 109 */       sql.append(" and k.aka028 ='0' ");
/* 110 */       if (amdto.getAke056_bg() != null && 
/* 111 */         !amdto.getAke056_bg().equals("")) {
/* 112 */         sql.append(" and k.ake056 >=" + 
/* 113 */             DateUtil.strDateToNum(amdto.getAke056_bg()));
/*     */       }
/* 115 */       if (amdto.getAke056_ed() != null && 
/* 116 */         !amdto.getAke056_ed().equals("")) {
/* 117 */         sql.append(" and k.ake056 <=" + 
/* 118 */             DateUtil.strDateToNum(amdto.getAke056_ed()));
/*     */       }
/* 120 */       sql.append(")");
/* 121 */       if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/* 122 */         sql.append(" and b.aaz107 = " + amdto.getAaz107());
/*     */       }
/* 124 */       if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/* 125 */         sql.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */       }
/* 127 */       sql.append("  And b.aaz107 In (Select aaz107 From kb01_drgs)  order by b.aae013 ");
/* 128 */       System.out.println("sql " + sql);
/* 129 */       SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 130 */       List<?> queryList = sQLQuery.list();
/* 131 */       if (queryList.size() > 0) {
/* 132 */         for (int i = 0; i < queryList.size(); i++) {
/* 133 */           AllocateMonthlyDrgsDTO allmondto = new AllocateMonthlyDrgsDTO();
/* 134 */           CopyIgnoreProperty.copy(queryList.get(0), allmondto);
/* 135 */           allmondto
/* 136 */             .setAae044((String)((Object[])queryList.get(i))[2]);
/* 137 */           allmondto
/* 138 */             .setAkb020((String)((Object[])queryList.get(i))[0]);
/* 139 */           Object[] obj = (Object[])queryList.get(i);
/* 140 */           allmondto.setAaz107(Long.valueOf(obj[1].toString().trim()));
/*     */           
/* 142 */           allmondto
/* 143 */             .setAae008((String)((Object[])queryList.get(i))[3]);
/* 144 */           allmondto
/* 145 */             .setAae009((String)((Object[])queryList.get(i))[4]);
/* 146 */           allmondto
/* 147 */             .setAae010((String)((Object[])queryList.get(i))[5]);
/*     */           
/* 149 */           if (amdto.getEke108().equals("20")) {
/* 150 */             allmondto.setEae020("20");
/* 151 */           } else if (amdto.getEke108().equals("25")) {
/* 152 */             allmondto.setEae020("25");
/* 153 */           } else if (amdto.getEke108().equals("27")) {
/* 154 */             allmondto.setEae020("27");
/*     */           } 
/* 156 */           listAll.add(allmondto);
/*     */         } 
/*     */       }
/* 159 */     } else if ("1".equals(amdto.getAka018())) {
/* 160 */       StringBuffer sql2 = new StringBuffer();
/* 161 */       sql2
/* 162 */         .append(" from Kf24 a,Kb01 b,Sysuser s where a.aaz107=b.aaz107 and s.username=a.aae011 and a.eke108='" + 
/* 163 */           amdto.getEke108() + "' and b.akb022 " + akb022);
/* 164 */       if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/* 165 */         sql
/* 166 */           .append(" and (b.akb022 = '4' and b.aaz107 in (31010020014,31010020007,31010020002) or b.akb022 = '1') ");
/*     */       }
/* 168 */       if (amdto.getAkb022().equals("4") && (
/* 169 */         amdto.getParam1().equals("44") || 
/* 170 */         amdto.getParam1().equals("441"))) {
/* 171 */         sql2
/* 172 */           .append(" and a.aaz107 not in (31010020014,31010020007,31010020002) ");
/*     */       }
/* 174 */       if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/* 175 */         sql2.append(" and b.aaz107 = " + amdto.getAaz107());
/*     */       }
/* 177 */       if (amdto.getAka018() != null && !amdto.getAka018().equals("")) {
/* 178 */         sql2.append(" and a.aka018 = " + amdto.getAka018());
/*     */       }
/* 180 */       sql.append(" and a.aka028 ='0' ");
/* 181 */       if (amdto.getAke056_bg() != null && 
/* 182 */         !amdto.getAke056_bg().equals("")) {
/* 183 */         sql2.append(" and a.ake056 >=" + 
/* 184 */             DateUtil.strDateToNum(amdto.getAke056_bg()));
/*     */       }
/* 186 */       if (amdto.getAke056_ed() != null && 
/* 187 */         !amdto.getAke056_ed().equals("")) {
/* 188 */         sql2.append(" and a.ake056<=" + 
/* 189 */             DateUtil.strDateToNum(amdto.getAke056_ed()));
/*     */       }
/*     */       
/* 192 */       if (amdto.getEke111_bg() != null && 
/* 193 */         !amdto.getEke111_bg().equals("")) {
/* 194 */         sql2.append(" and a.aae030 >=" + 
/* 195 */             DateUtil.strDateToNum(amdto.getEke111_bg()));
/*     */       }
/* 197 */       if (amdto.getEke111_ed() != null && 
/* 198 */         !amdto.getEke111_ed().equals("")) {
/* 199 */         sql2.append(" and a.aae031<=" + 
/* 200 */             DateUtil.strDateToNum(amdto.getEke111_ed()));
/*     */       }
/*     */       
/* 203 */       if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/* 204 */         sql2.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */       }
/* 206 */       sql2.append(" order by b.aae013 ");
/* 207 */       System.out.println("sql2 " + sql2);
/* 208 */       Query query1 = sess.createQuery(sql2.toString());
/* 209 */       List list = query1.list();
/* 210 */       for (int i = 0; i < list.size(); i++) {
/* 211 */         AllocateMonthlyDrgsDTO allmondto = new AllocateMonthlyDrgsDTO();
/* 212 */         Kb01 k = (Kb01)((Object[])list.get(i))[1];
/* 213 */         CopyIgnoreProperty.copy(((Object[])list.get(i))[0], 
/* 214 */             allmondto);
/* 215 */         allmondto.setAae044(k.getAae044());
/* 216 */         allmondto.setAkb020(k.getAkb020());
/* 217 */         Sysuser s = (Sysuser)((Object[])list.get(i))[2];
/* 218 */         allmondto.setAae011(s.getOperatorname());
/*     */ 
/*     */         
/* 221 */         allmondto.setAae008(k.getAae008());
/* 222 */         allmondto.setAae009(k.getAae009());
/* 223 */         allmondto.setAae010(k.getAae010());
/*     */         
/* 225 */         if (amdto.getEke108().equals("20")) {
/* 226 */           allmondto.setEae020("20");
/* 227 */         } else if (amdto.getEke108().equals("25")) {
/* 228 */           allmondto.setEae020("25");
/* 229 */         } else if (amdto.getEke108().equals("27")) {
/* 230 */           allmondto.setEae020("27");
/*     */         } 
/*     */         
/* 233 */         listAll.add(allmondto);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deletePlan(AllocateMonthlyDrgsDTO amdto) throws AppException {
/*     */     String sql;
/* 245 */     HBSession sess = HBUtil.getHBSession();
/* 246 */     if ("".equals(amdto.getAae209()) || amdto.getAae209() == null) {
/* 247 */       amdto.setAae209(Long.valueOf(amdto.getAae031().substring(0, 6)));
/*     */     }
/*     */     
/* 250 */     if (amdto.getParam1().equals("441")) {
/* 251 */       sql = " from Kf12 where aaz107=" + amdto.getAaz107() + 
/* 252 */         " and aka028='" + amdto.getAka028() + "' and eke108='" + 
/* 253 */         amdto.getEke108() + 
/* 254 */         "' and aka078='1' and aae100='1' and (" + " (aae030>=" + 
/* 255 */         amdto.getAae030() + " and aae030<=" + amdto.getAae031() + 
/* 256 */         ") or " + " (aae031>=" + amdto.getAae030() + 
/* 257 */         " and aae031<=" + amdto.getAae031() + ") or " + 
/* 258 */         " (aae030>=" + amdto.getAae030() + " and aae031<=" + 
/* 259 */         amdto.getAae031() + ") ) ";
/* 260 */     } else if (amdto.getParam1().equals("44")) {
/* 261 */       sql = " from Kf12 where aaz107=" + amdto.getAaz107() + 
/* 262 */         " and aka028='" + amdto.getAka028() + "' and eke108='" + 
/* 263 */         amdto.getEke108() + 
/* 264 */         "' and aka078='2' and aae100='1' and (" + " (aae030>=" + 
/* 265 */         amdto.getAae030() + " and aae030<=" + amdto.getAae031() + 
/* 266 */         ") or " + " (aae031>=" + amdto.getAae030() + 
/* 267 */         " and aae031<=" + amdto.getAae031() + ") or " + 
/* 268 */         " (aae030>=" + amdto.getAae030() + " and aae031<=" + 
/* 269 */         amdto.getAae031() + ") ) ";
/*     */     } else {
/* 271 */       sql = " from Kf12 where aaz107=" + amdto.getAaz107() + 
/* 272 */         " and aka028='" + amdto.getAka028() + "' and eke108='" + 
/* 273 */         amdto.getEke108() + "' and aae100='1' and (" + 
/* 274 */         " (aae030>=" + amdto.getAae030() + " and aae030<=" + 
/* 275 */         amdto.getAae031() + ") or " + " (aae031>=" + 
/* 276 */         amdto.getAae030() + " and aae031<=" + amdto.getAae031() + 
/* 277 */         ") or " + " (aae030>=" + amdto.getAae030() + 
/* 278 */         " and aae031<=" + amdto.getAae031() + ") ) ";
/*     */     } 
/* 280 */     Query query = sess.createQuery(sql);
/* 281 */     if (!query.list().isEmpty()) {
/* 282 */       for (int i = 0; i < query.list().size(); i++) {
/* 283 */         Kf12 kf121 = query.list().get(i);
/* 284 */         if (kf121.getAaz272() != null && kf121.getAaz272().longValue() > 0L && 
/* 285 */           "1".equals(kf121.getFlag())) {
/* 286 */           throw new AppException("瀹氱偣鏈烘瀯<" + amdto.getAae044() + 
/* 287 */               ">宸插瓨鍦ㄧ櫥甯愭椂闂存" + kf121.getAae030() + "-" + 
/* 288 */               kf121.getAae031() + "鐨勫凡鎵ц瀹屾瘯鐨勮鍒掞紝鍗冲凡鐢熸垚鏈堢粨绠楁暟鎹?");
/*     */         }
/* 290 */         sess.delete(kf121);
/*     */       } 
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
/*     */   public void savePlan(AllocateMonthlyDrgsDTO amdto) throws AppException {
/* 303 */     HBSession sess = HBUtil.getHBSession();
/* 304 */     Kf12 kf12 = new Kf12();
/* 305 */     CopyEventBeanExtends.copy(amdto, kf12);
/* 306 */     kf12.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 307 */     kf12.setAae036(HBUtil.getSysdate());
/* 308 */     kf12.setAae100("1");
/* 309 */     if (amdto.getParam1().equals("441")) {
/* 310 */       kf12.setAka078("1");
/* 311 */     } else if (amdto.getParam1().equals("44")) {
/* 312 */       kf12.setAka078("2");
/*     */     } 
/* 314 */     sess.save(kf12);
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
/*     */   public Long save(AllocateMonthlyDrgsDTO amdto) throws SQLException, AppException {
/* 326 */     HBSession session = HBUtil.getHBSession();
/* 327 */     Long aaz272 = Long.valueOf(0L);
/* 328 */     CallableStatement proc = null;
/* 329 */     proc = session
/* 330 */       .connection()
/* 331 */       .prepareCall(
/* 332 */         "{ call Sim_Medbigcare_Drgs.p_Hipyacct(?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 333 */     proc.setLong(1, amdto.getAaz002().longValue());
/* 334 */     proc.setLong(2, amdto.getAaz308().longValue());
/* 335 */     proc.setLong(3, Long.valueOf(amdto.getAae030()).longValue());
/* 336 */     proc.setLong(4, Long.valueOf(amdto.getAae031()).longValue());
/* 337 */     proc.setLong(5, amdto.getAaz107().longValue());
/* 338 */     proc.setString(6, amdto.getEke108());
/* 339 */     proc.setString(7, amdto.getAka028());
/* 340 */     proc
/* 341 */       .setString(8, 
/* 342 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 343 */     proc.setLong(9, amdto.getAae002().longValue());
/* 344 */     proc.registerOutParameter(10, 12);
/* 345 */     proc.registerOutParameter(11, 4);
/* 346 */     proc.registerOutParameter(12, 12);
/* 347 */     proc.execute();
/* 348 */     if (proc.getInt(11) < 0) {
/* 349 */       throw new AppException(proc.getString(12));
/*     */     }
/* 351 */     aaz272 = Long.valueOf(proc.getLong(10));
/* 352 */     if (proc != null) {
/* 353 */       proc.close();
/*     */     }
/* 355 */     String sql = "update kf24 set aae002='" + amdto.getAae002() + 
/* 356 */       "' where aaz272=" + aaz272;
/* 357 */     HBUtil.executeUpdate(sql.toString());
/* 358 */     return aaz272;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTiaoZhen(AllocateMonthlyDrgsDTO amdto) throws Exception {
/* 368 */     HBSession sess = HBUtil.getHBSession();
/* 369 */     StringBuffer sql1 = new StringBuffer();
/* 370 */     if (amdto.getAka078().equals("1")) {
/* 371 */       if ("25".equals(amdto.getEke108())) {
/* 372 */         sql1
/* 373 */           .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and a.aka130 like '1%' and (aaz272 is null  or aaz272 <> " + 
/* 374 */             amdto.getAaz272() + ")");
/*     */       } else {
/* 376 */         sql1
/* 377 */           .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and a.aka130 like '1%'  and (aaz272 is null  or aaz272 <> " + 
/* 378 */             amdto.getAaz272() + ")");
/*     */       } 
/* 380 */     } else if (amdto.getAka078().equals("2")) {
/* 381 */       if ("25".equals(amdto.getEke108())) {
/* 382 */         sql1
/* 383 */           .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and a.aka130 like '2%' and (aaz272 is null  or aaz272 <> " + 
/* 384 */             amdto.getAaz272() + ")");
/*     */       } else {
/* 386 */         sql1
/* 387 */           .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and a.aka130 like '2%'  and (aaz272 is null  or aaz272 <> " + 
/* 388 */             amdto.getAaz272() + ")");
/*     */       }
/*     */     
/* 391 */     } else if ("25".equals(amdto.getEke108())) {
/* 392 */       sql1
/* 393 */         .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and (aaz272 is null  or aaz272 <> " + 
/* 394 */           amdto.getAaz272() + ")");
/*     */     } else {
/* 396 */       sql1
/* 397 */         .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and (aaz272 is null  or aaz272 <> " + 
/* 398 */           amdto.getAaz272() + ")");
/*     */     } 
/*     */     
/* 401 */     sql1.append(" and a.aaz107 = " + amdto.getAaz107());
/* 402 */     sql1.append(" and a.ake010 >=" + amdto.getAae030());
/* 403 */     sql1.append(" and a.ake010 <=" + amdto.getAae031());
/* 404 */     if (amdto.getEke108().equals("20")) {
/* 405 */       sql1.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 407 */       sql1.append(" and a.eae020=" + amdto.getEke108());
/*     */     } 
/*     */     
/* 410 */     Query f = sess.createQuery(sql1.toString());
/* 411 */     if (!f.list().isEmpty()) {
/* 412 */       throw new AppException("璇ュ尰闄㈢櫥甯愭暟鎹湁鍙樺姩璇烽噸鏂扮敓鎴愭湀缁撶畻鏁版嵁锛?);
/*     */     }
/*     */     
/* 415 */     Query query = sess.createQuery("from Kf24 where aaz272=" + 
/* 416 */         amdto.getAaz272());
/* 417 */     Kf24 kf24 = (Kf24)query.uniqueResult();
/* 418 */     kf24.setEkb011(amdto.getEkb011());
/* 419 */     kf24.setEkb029(new Double(amdto.getEkb029().doubleValue()));
/* 420 */     kf24.setEkb020(new Double(amdto.getEkb020().doubleValue()));
/* 421 */     kf24.setEkb028(new Double(amdto.getEkb028().doubleValue()));
/* 422 */     kf24.setEkb027(new Double(amdto.getEkb027().doubleValue()));
/* 423 */     kf24.setAkb070(new Double(amdto.getAkb070().doubleValue()));
/* 424 */     kf24.setAkb071(new Double(amdto.getAkb071().doubleValue()));
/* 425 */     kf24.setAkc264(new Double(amdto.getAkc264().doubleValue()));
/* 426 */     kf24.setAae013(amdto.getAae013());
/* 427 */     kf24.setAkb090(amdto.getAkb090());
/* 428 */     kf24.setEaz002("0");
/* 429 */     kf24.setEaz003(null);
/* 430 */     kf24.setEaz004(null);
/* 431 */     kf24.setAae015(null);
/* 432 */     kf24.setAae014(null);
/* 433 */     kf24.setAae016("0");
/* 434 */     kf24.setAka018("2");
/* 435 */     kf24.setAae002(amdto.getAae002());
/* 436 */     sess.update(kf24);
/* 437 */     StringBuffer sql = new StringBuffer();
/* 438 */     sql.append(" update kc25 a set ekz025='2' ");
/* 439 */     sql.append(" where a.ake010 >=" + kf24.getAae030());
/* 440 */     sql.append(" and a.ake010 <=" + kf24.getAae031());
/* 441 */     sql.append(" and a.aaz107 =" + amdto.getAaz107());
/* 442 */     sql.append(" and a.aka030 = '2' and a.ekz025 ='1' and Aaz272=" + 
/* 443 */         kf24.getAaz272());
/* 444 */     if (amdto.getEke108().equals("20")) {
/* 445 */       sql.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 447 */       sql.append(" and a.eae020 ='" + amdto.getEke108() + "' ");
/*     */     } 
/* 449 */     HBUtil.executeUpdate(sql.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveToAll(String grid1Data) throws AppException {
/* 455 */     JSONArray jList = JSONArray.fromObject(grid1Data);
/* 456 */     for (int i = 0; i < jList.size(); i++) {
/* 457 */       JSONObject jObj = jList.getJSONObject(i);
/* 458 */       boolean checked = jObj.getBoolean("check");
/* 459 */       String aka018 = jObj.getString("aka018");
/* 460 */       if (checked && aka018.equals("1")) {
/* 461 */         HBSession sess = HBUtil.getHBSession();
/* 462 */         StringBuffer sql1 = new StringBuffer();
/*     */         
/* 464 */         String eke108 = jObj.getString("eae020");
/* 465 */         String aaz272 = jObj.getString("aaz272");
/* 466 */         String aaz107 = jObj.getString("aaz107");
/* 467 */         String aae030 = jObj.getString("aae030");
/* 468 */         String aae031 = jObj.getString("aae031");
/* 469 */         String aka078 = jObj.getString("aka078");
/*     */         
/* 471 */         if (aka078.equals("1")) {
/* 472 */           if ("25".equals(eke108)) {
/* 473 */             sql1
/* 474 */               .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and a.aka130 like '1%' and (aaz272 is null  or aaz272 <> " + 
/* 475 */                 aaz272 + ")");
/*     */           } else {
/* 477 */             sql1
/* 478 */               .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and a.aka130 like '1%'  and (aaz272 is null  or aaz272 <> " + 
/* 479 */                 aaz272 + ")");
/*     */           } 
/* 481 */         } else if (aka078.equals("2")) {
/* 482 */           if ("25".equals(eke108)) {
/* 483 */             sql1
/* 484 */               .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and a.aka130 like '2%' and (aaz272 is null  or aaz272 <> " + 
/* 485 */                 aaz272 + ")");
/*     */           } else {
/* 487 */             sql1
/* 488 */               .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and a.aka130 like '2%'  and (aaz272 is null  or aaz272 <> " + 
/* 489 */                 aaz272 + ")");
/*     */           }
/*     */         
/* 492 */         } else if ("25".equals(eke108)) {
/* 493 */           sql1
/* 494 */             .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and (aaz272 is null  or aaz272 <> " + 
/* 495 */               aaz272 + ")");
/*     */         } else {
/* 497 */           sql1
/* 498 */             .append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and (aaz272 is null  or aaz272 <> " + 
/* 499 */               aaz272 + ")");
/*     */         } 
/*     */         
/* 502 */         sql1.append(" and a.aaz107 = " + aaz107);
/* 503 */         sql1.append(" and a.ake010 >=" + aae030);
/* 504 */         sql1.append(" and a.ake010 <=" + aae031);
/* 505 */         if (eke108.equals("20")) {
/* 506 */           sql1.append(" and a.eae020 in ('20','24','29')");
/*     */         } else {
/* 508 */           sql1.append(" and a.eae020=" + eke108);
/*     */         } 
/*     */         
/* 511 */         Query f = sess.createQuery(sql1.toString());
/* 512 */         if (!f.list().isEmpty()) {
/* 513 */           Kb01 kb01 = (Kb01)sess.createQuery(
/* 514 */               "from Kb01 where aaz107=" + aaz107).uniqueResult();
/* 515 */           throw new AppException(String.valueOf(kb01.getAae044()) + 
/* 516 */               "鐧诲笎鏁版嵁鏈夊彉鍔ㄨ閲嶆柊鐢熸垚鏈堢粨绠楁暟鎹紒");
/*     */         } 
/*     */         
/* 519 */         Query query = sess.createQuery(" from Kf24 a where a.aaz272 = " + 
/* 520 */             aaz272);
/* 521 */         List<Kf24> queryList = query.list();
/* 522 */         Kf24 kf24 = new Kf24();
/* 523 */         kf24 = queryList.get(0);
/* 524 */         kf24.setEkb029(Double.valueOf(0.0D));
/* 525 */         kf24.setEkb028(Double.valueOf(0.0D));
/* 526 */         kf24.setEkb027(Double.valueOf(0.0D));
/* 527 */         kf24.setEaz002("0");
/* 528 */         kf24.setEaz003(null);
/* 529 */         kf24.setEaz004(null);
/* 530 */         kf24.setAae015(null);
/* 531 */         kf24.setAae014(null);
/* 532 */         kf24.setAae016("0");
/* 533 */         kf24.setAka018("2");
/* 534 */         sess.update(kf24);
/*     */         
/* 536 */         StringBuffer sql = new StringBuffer();
/* 537 */         sql.append(" update kc25 a set ekz025='2' ");
/* 538 */         sql.append(" where a.ake010 >=" + kf24.getAae030());
/* 539 */         sql.append(" and a.ake010 <=" + kf24.getAae031());
/* 540 */         sql.append(" and a.aaz107 =" + aaz107);
/* 541 */         sql.append(" and a.aka030 = '2' and a.ekz025 ='1' and Aaz272=" + 
/* 542 */             kf24.getAaz272());
/* 543 */         if (eke108.equals("20")) {
/* 544 */           sql.append(" and a.eae020 in ('20','24','29')");
/*     */         } else {
/* 546 */           sql.append(" and a.eae020 ='" + eke108 + "' ");
/*     */         } 
/* 548 */         HBUtil.executeUpdate(sql.toString());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthlydrgs\AllocateMonthlyDrgsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
