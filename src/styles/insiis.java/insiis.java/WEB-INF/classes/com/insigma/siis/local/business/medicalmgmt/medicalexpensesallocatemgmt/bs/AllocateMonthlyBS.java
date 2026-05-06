/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysuser;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf12;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf20;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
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
/*     */ public class AllocateMonthlyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/*  42 */     List<AllocateMonthlyDTO> return_List = new ArrayList<AllocateMonthlyDTO>();
/*  43 */     if (amdto.getEke108().equals("100")) {
/*  44 */       amdto.setEke108("20");
/*  45 */       queryAll(amdto, return_List);
/*  46 */       amdto.setEke108("25");
/*  47 */       queryAll(amdto, return_List);
/*  48 */       amdto.setEke108("27");
/*  49 */       queryAll(amdto, return_List);
/*     */     } else {
/*  51 */       queryAll(amdto, return_List);
/*     */     } 
/*  53 */     return return_List;
/*     */   }
/*     */ 
/*     */   
/*     */   public void queryAll(AllocateMonthlyDTO amdto, List<AllocateMonthlyDTO> listAll) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     StringBuffer sql = new StringBuffer();
/*  60 */     String akb022 = null;
/*  61 */     if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  62 */       akb022 = " in ('1','4') ";
/*     */     } else {
/*  64 */       akb022 = " = '" + amdto.getAkb022() + "' ";
/*     */     } 
/*     */     
/*  67 */     if (amdto.getAka018().equals("0")) {
/*  68 */       if (amdto.getParam1().equals("441")) {
/*  69 */         sql.append("select b.akb020,b.aaz107,b.aae044,b.aae008,b.aae009,b.aae010 from  Kb01 b where b.akb022 " + akb022 + 
/*  70 */             " and b.aaz107 in (select distinct a.aaz107 from Kc25 a where a.aaz107 = b.aaz107 and a.ekz025='1' and aka130 like '1%' " + 
/*  71 */             " and a.aka030='2' and a.eke111 is not null and (a.Aaz272 Is Null Or Not exists(Select 1 From Kf20 cc Where cc.aaz272=a.aaz272 And cc.Eaz002 <> '2' And cc.Aae016 <> '2' and aka078='1')) ");
/*  72 */       } else if (amdto.getParam1().equals("44")) {
/*  73 */         sql.append("select b.akb020,b.aaz107,b.aae044,b.aae008,b.aae009,b.aae010 from  Kb01 b where b.akb022 " + akb022 + 
/*  74 */             " and b.aaz107 in (select distinct a.aaz107 from Kc25 a where a.aaz107 = b.aaz107 and a.ekz025='1' " + 
/*  75 */             " and a.aka030='2' and a.eke111 is not null and (a.Aaz272 Is Null Or Not exists(Select 1 From Kf20 cc Where cc.aaz272=a.aaz272 And cc.Eaz002 <> '2' And cc.Aae016 <> '2')) ");
/*     */       } else {
/*  77 */         sql.append("select b.akb020,b.aaz107,b.aae044,b.aae008,b.aae009,b.aae010 from  Kb01 b where b.akb022 " + akb022 + 
/*  78 */             " and b.aaz107 in (select distinct a.aaz107 from Kc25 a where a.aaz107 = b.aaz107 and a.ekz025='1' " + 
/*  79 */             " and a.aka030='2' and a.eke111 is not null and (a.Aaz272 Is Null Or Not exists(Select 1 From Kf20 cc Where cc.aaz272=a.aaz272 And cc.Eaz002 <> '2'And cc.Aae016 <> '2')) ");
/*     */       } 
/*  81 */       if (amdto.getEke108().equals("20")) {
/*  82 */         sql.append(" and a.eae020 in ('20','24','29') ");
/*     */       }
/*  84 */       else if (amdto.getEke108().equals("27")) {
/*  85 */         sql.append(" and a.eae020 in ('27') ");
/*     */       }
/*  87 */       else if (amdto.getEke108().equals("25")) {
/*  88 */         sql.append(" and a.eae020 in ('25') ");
/*     */       } 
/*  90 */       if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/*  91 */         sql.append(" and (b.akb022 = '4' and b.aaz107 in (31010020014,31010020007,31010020002) or b.akb022 = '1') ");
/*     */       }
/*  93 */       if (amdto.getAkb022().equals("4") && (amdto.getParam1().equals("44") || amdto.getParam1().equals("441"))) {
/*  94 */         sql.append(" and a.aaz107 not in (31010020014,31010020007,31010020002) ");
/*     */       }
/*  96 */       if (amdto.getEke111_bg() != null && !amdto.getEke111_bg().equals("")) {
/*  97 */         sql.append(" and a.eke111 >=" + DateUtil.strDateToNum(amdto.getEke111_bg()));
/*     */       }
/*  99 */       if (amdto.getEke111_ed() != null && !amdto.getEke111_ed().equals("")) {
/* 100 */         sql.append(" and a.eke111 <=" + DateUtil.strDateToNum(amdto.getEke111_ed()));
/*     */       }
/*     */       
/* 103 */       if (amdto.getDrgs() != null && !amdto.getDrgs().equals("")) {
/* 104 */         if ("1".equals(amdto.getDrgs())) {
/* 105 */           sql.append(" And (a.Aaz107 In (Select Aaz107 From Kb01_Drgs Where aae100='1') Or a.Aaz107 = 33040020002)");
/*     */         } else {
/* 107 */           sql.append(" And (a.Aaz107 Not In (Select Aaz107 From Kb01_Drgs Where aae100='1') And a.Aaz107 <> 33040020002)");
/*     */         } 
/*     */       }
/*     */       
/* 111 */       if (amdto.getParam1().equals("441")) {
/* 112 */         sql.append(") and b.aaz107 not in (select k.aaz107 from Kf20 k where eaz002<>'2' And Nvl(k.aka078,'2')='1' and aae016<>'2' and aae002=" + amdto.getAae002() + " and k.eke108='" + amdto.getEke108() + "'");
/* 113 */       } else if (amdto.getParam1().equals("44")) {
/* 114 */         sql.append(") and b.aaz107 not in (select k.aaz107 from Kf20 k where eaz002<>'2' and aae016<>'2' and aae002=" + amdto.getAae002() + " and k.eke108='" + amdto.getEke108() + "'");
/*     */       } else {
/* 116 */         sql.append(") and b.aaz107 not in (select k.aaz107 from Kf20 k where eaz002<>'2' and aae016<>'2' and k.eke108='" + amdto.getEke108() + "'");
/*     */       } 
/* 118 */       sql.append(" and k.aka028 ='0' ");
/* 119 */       if (amdto.getAke056_bg() != null && !amdto.getAke056_bg().equals("")) {
/* 120 */         sql.append(" and k.ake056 >=" + DateUtil.strDateToNum(amdto.getAke056_bg()));
/*     */       }
/* 122 */       if (amdto.getAke056_ed() != null && !amdto.getAke056_ed().equals("")) {
/* 123 */         sql.append(" and k.ake056 <=" + DateUtil.strDateToNum(amdto.getAke056_ed()));
/*     */       }
/* 125 */       sql.append(")");
/* 126 */       if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/* 127 */         sql.append(" and b.aaz107 = " + amdto.getAaz107());
/*     */       }
/* 129 */       if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/* 130 */         sql.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */       }
/* 132 */       sql.append(" order by b.aae013 ");
/*     */       
/* 134 */       SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 135 */       List<?> queryList = sQLQuery.list();
/* 136 */       if (queryList.size() > 0) {
/* 137 */         for (int i = 0; i < queryList.size(); i++) {
/* 138 */           AllocateMonthlyDTO allmondto = new AllocateMonthlyDTO();
/* 139 */           CopyIgnoreProperty.copy(queryList.get(0), allmondto);
/* 140 */           allmondto.setAae044((String)((Object[])queryList.get(i))[2]);
/* 141 */           allmondto.setAkb020((String)((Object[])queryList.get(i))[0]);
/*     */           
/* 143 */           Object[] obj = (Object[])queryList.get(i);
/* 144 */           allmondto.setAaz107(Long.valueOf(obj[1].toString().trim()));
/*     */           
/* 146 */           allmondto.setAae008((String)((Object[])queryList.get(i))[3]);
/* 147 */           allmondto.setAae009((String)((Object[])queryList.get(i))[4]);
/* 148 */           allmondto.setAae010((String)((Object[])queryList.get(i))[5]);
/*     */           
/* 150 */           if (amdto.getEke108().equals("20")) {
/* 151 */             allmondto.setEae020("20");
/* 152 */           } else if (amdto.getEke108().equals("25")) {
/* 153 */             allmondto.setEae020("25");
/* 154 */           } else if (amdto.getEke108().equals("27")) {
/* 155 */             allmondto.setEae020("27");
/*     */           } 
/*     */           
/* 158 */           listAll.add(allmondto);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 163 */     StringBuffer sql2 = new StringBuffer();
/*     */     
/* 165 */     if ("1".equals(amdto.getAka018())) {
/* 166 */       if (amdto.getParam1().equals("441")) {
/* 167 */         sql2.append(" from Kf20 a,Kb01 b,Sysuser s where a.aaz107=b.aaz107 and s.username=a.aae011 and a.aka078='1' and a.eke108='" + amdto.getEke108() + "' and b.akb022 " + akb022);
/* 168 */       } else if (amdto.getParam1().equals("44")) {
/* 169 */         sql2.append(" from Kf20 a,Kb01 b,Sysuser s where a.aaz107=b.aaz107 and s.username=a.aae011 and nvl(a.aka078,'2')='2' and a.eke108='" + amdto.getEke108() + "' and b.akb022 " + akb022);
/*     */       } else {
/* 171 */         sql2.append(" from Kf20 a,Kb01 b,Sysuser s where a.aaz107=b.aaz107 and s.username=a.aae011 and a.eke108='" + amdto.getEke108() + "' and b.akb022 " + akb022);
/*     */       } 
/* 173 */       if (amdto.getAkb022().equals("1") && amdto.getParam1().equals("20")) {
/* 174 */         sql.append(" and (b.akb022 = '4' and b.aaz107 in (31010020014,31010020007,31010020002) or b.akb022 = '1') ");
/*     */       }
/* 176 */       if (amdto.getAkb022().equals("4") && (amdto.getParam1().equals("44") || amdto.getParam1().equals("441"))) {
/* 177 */         sql2.append(" and a.aaz107 not in (31010020014,31010020007,31010020002) ");
/*     */       }
/* 179 */       if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/* 180 */         sql2.append(" and b.aaz107 = " + amdto.getAaz107());
/*     */       }
/* 182 */       if (amdto.getAka018() != null && !amdto.getAka018().equals("")) {
/* 183 */         sql2.append(" and a.aka018 = " + amdto.getAka018());
/*     */       }
/* 185 */       sql.append(" and a.aka028 ='0' ");
/* 186 */       if (amdto.getAke056_bg() != null && !amdto.getAke056_bg().equals("")) {
/* 187 */         sql2.append(" and a.ake056 >=" + DateUtil.strDateToNum(amdto.getAke056_bg()));
/*     */       }
/* 189 */       if (amdto.getAke056_ed() != null && !amdto.getAke056_ed().equals("")) {
/* 190 */         sql2.append(" and a.ake056<=" + DateUtil.strDateToNum(amdto.getAke056_ed()));
/*     */       }
/*     */ 
/*     */       
/* 194 */       if (amdto.getDrgs() != null && !amdto.getDrgs().equals("")) {
/* 195 */         if ("1".equals(amdto.getDrgs())) {
/* 196 */           sql2.append(" and (a.aaz107 In (Select t.aaz107 From Kb01_drgs t Where t.aae002 = a.aae002) Or a.aaz107 = 33040020002)");
/*     */         } else {
/* 198 */           sql2.append(" and (a.aaz107 Not In (Select t.aaz107 From Kb01_drgs t Where t.aae002 = a.aae002) And a.aaz107 <> 33040020002)");
/*     */         } 
/*     */       }
/*     */       
/* 202 */       if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/* 203 */         sql2.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */       }
/* 205 */       sql2.append(" order by b.aae013 ");
/*     */       
/* 207 */       Query query1 = sess.createQuery(sql2.toString());
/* 208 */       List list = query1.list();
/* 209 */       for (int i = 0; i < list.size(); i++) {
/* 210 */         AllocateMonthlyDTO allmondto = new AllocateMonthlyDTO();
/* 211 */         Kb01 k = (Kb01)((Object[])list.get(i))[1];
/* 212 */         CopyIgnoreProperty.copy(((Object[])list.get(i))[0], allmondto);
/* 213 */         allmondto.setAae044(k.getAae044());
/* 214 */         allmondto.setAkb020(k.getAkb020());
/* 215 */         Sysuser s = (Sysuser)((Object[])list.get(i))[2];
/* 216 */         allmondto.setAae011(s.getOperatorname());
/*     */ 
/*     */         
/* 219 */         allmondto.setAae008(k.getAae008());
/* 220 */         allmondto.setAae009(k.getAae009());
/* 221 */         allmondto.setAae010(k.getAae010());
/*     */         
/* 223 */         if (amdto.getEke108().equals("20")) {
/* 224 */           allmondto.setEae020("20");
/* 225 */         } else if (amdto.getEke108().equals("25")) {
/* 226 */           allmondto.setEae020("25");
/* 227 */         } else if (amdto.getEke108().equals("27")) {
/* 228 */           allmondto.setEae020("27");
/*     */         } 
/*     */         
/* 231 */         listAll.add(allmondto);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deletePlan(AllocateMonthlyDTO amdto) throws AppException {
/*     */     String sql;
/* 242 */     HBSession sess = HBUtil.getHBSession();
/* 243 */     if ("".equals(amdto.getAae209()) || amdto.getAae209() == null) {
/* 244 */       amdto.setAae209(Long.valueOf(amdto.getAae031().substring(0, 6)));
/*     */     }
/*     */     
/* 247 */     if (amdto.getParam1().equals("441")) {
/* 248 */       sql = " from Kf12 where aaz107=" + amdto.getAaz107() + " and aka028='" + amdto.getAka028() + "' and eke108='" + amdto.getEke108() + "' and aka078='1' and aae100='1' and (" + 
/* 249 */         " (aae030>=" + amdto.getAae030() + " and aae030<=" + amdto.getAae031() + ") or " + 
/* 250 */         " (aae031>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") or " + 
/* 251 */         " (aae030>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") ) ";
/* 252 */     } else if (amdto.getParam1().equals("44")) {
/* 253 */       sql = " from Kf12 where aaz107=" + amdto.getAaz107() + " and aka028='" + amdto.getAka028() + "' and eke108='" + amdto.getEke108() + "' and aka078='2' and aae100='1' and (" + 
/* 254 */         " (aae030>=" + amdto.getAae030() + " and aae030<=" + amdto.getAae031() + ") or " + 
/* 255 */         " (aae031>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") or " + 
/* 256 */         " (aae030>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") ) ";
/*     */     } else {
/* 258 */       sql = " from Kf12 where aaz107=" + amdto.getAaz107() + " and aka028='" + amdto.getAka028() + "' and eke108='" + amdto.getEke108() + "' and aae100='1' and (" + 
/* 259 */         " (aae030>=" + amdto.getAae030() + " and aae030<=" + amdto.getAae031() + ") or " + 
/* 260 */         " (aae031>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") or " + 
/* 261 */         " (aae030>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") ) ";
/*     */     } 
/* 263 */     Query query = sess.createQuery(sql);
/* 264 */     if (!query.list().isEmpty()) {
/* 265 */       for (int i = 0; i < query.list().size(); i++) {
/* 266 */         Kf12 kf121 = query.list().get(i);
/* 267 */         if (kf121.getAaz272() != null && kf121.getAaz272().longValue() > 0L && "1".equals(kf121.getFlag())) {
/* 268 */           throw new AppException("瀹氱偣鏈烘瀯<" + amdto.getAae044() + ">宸插瓨鍦ㄧ櫥甯愭椂闂存" + kf121.getAae030() + "-" + kf121.getAae031() + "鐨勫凡鎵ц瀹屾瘯鐨勮鍒掞紝鍗冲凡鐢熸垚鏈堢粨绠楁暟鎹?");
/*     */         }
/*     */         
/* 271 */         sess.delete(kf121);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePlan(AllocateMonthlyDTO amdto) throws AppException {
/* 282 */     HBSession sess = HBUtil.getHBSession();
/* 283 */     Kf12 kf12 = new Kf12();
/* 284 */     CopyEventBeanExtends.copy(amdto, kf12);
/* 285 */     kf12.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 286 */     kf12.setAae036(HBUtil.getSysdate());
/* 287 */     kf12.setAae100("1");
/* 288 */     if (amdto.getParam1().equals("441")) {
/* 289 */       kf12.setAka078("1");
/* 290 */     } else if (amdto.getParam1().equals("44")) {
/* 291 */       kf12.setAka078("2");
/*     */     } 
/* 293 */     sess.save(kf12);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(AllocateMonthlyDTO amdto) throws SQLException, AppException {
/* 302 */     HBSession session = HBUtil.getHBSession();
/* 303 */     Long aaz272 = Long.valueOf(0L);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 313 */     CallableStatement proc = null;
/* 314 */     if (amdto.getAkb022().equals("4") && amdto.getParam1().equals("441")) {
/* 315 */       proc = session.connection().prepareCall("{ call SIM_MEDBIGCARE.p_Hipyacctcpclinic(?,?,?,?,?,?,?,?,?,?,?,?) }");
/* 316 */     } else if (amdto.getAkb022().equals("4") && amdto.getParam1().equals("44")) {
/* 317 */       proc = session.connection().prepareCall("{ call SIM_MEDBIGCARE.p_HipyacctCP(?,?,?,?,?,?,?,?,?,?,?,?) }");
/*     */     } else {
/* 319 */       proc = session.connection().prepareCall("{ call SIM_MEDBIGCARE.p_HipyacctZH(?,?,?,?,?,?,?,?,?,?,?,?) }");
/*     */     } 
/*     */     
/* 322 */     proc.setLong(1, amdto.getAaz002().longValue());
/* 323 */     proc.setLong(2, amdto.getAaz308().longValue());
/* 324 */     proc.setLong(3, Long.valueOf(amdto.getAae030()).longValue());
/* 325 */     proc.setLong(4, Long.valueOf(amdto.getAae031()).longValue());
/* 326 */     proc.setLong(5, amdto.getAaz107().longValue());
/* 327 */     proc.setString(6, amdto.getEke108());
/* 328 */     proc.setString(7, amdto.getAka028());
/* 329 */     proc.setString(8, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 330 */     proc.setLong(9, amdto.getAae002().longValue());
/* 331 */     proc.registerOutParameter(10, 12);
/* 332 */     proc.registerOutParameter(11, 4);
/* 333 */     proc.registerOutParameter(12, 12);
/* 334 */     proc.execute();
/* 335 */     if (proc.getInt(11) < 0) {
/* 336 */       throw new AppException(proc.getString(12));
/*     */     }
/* 338 */     aaz272 = Long.valueOf(proc.getLong(10));
/* 339 */     if (proc != null) {
/* 340 */       proc.close();
/*     */     }
/* 342 */     String sql = "update kf20 set aae002='" + amdto.getAae002() + "' where aaz272=" + aaz272;
/* 343 */     HBUtil.executeUpdate(sql.toString());
/* 344 */     return aaz272;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTiaoZhen(AllocateMonthlyDTO amdto) throws Exception {
/* 352 */     HBSession sess = HBUtil.getHBSession();
/* 353 */     StringBuffer sql1 = new StringBuffer();
/* 354 */     if (amdto.getAka078().equals("1")) {
/* 355 */       if ("25".equals(amdto.getEke108())) {
/* 356 */         sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and a.aka130 like '1%' and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */       } else {
/* 358 */         sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and a.aka130 like '1%'  and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */       } 
/* 360 */     } else if (amdto.getAka078().equals("2")) {
/* 361 */       if ("25".equals(amdto.getEke108())) {
/* 362 */         sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and a.aka130 like '2%' and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */       } else {
/* 364 */         sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and a.aka130 like '2%'  and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */       }
/*     */     
/* 367 */     } else if ("25".equals(amdto.getEke108())) {
/* 368 */       sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */     } else {
/* 370 */       sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */     } 
/*     */     
/* 373 */     sql1.append(" and a.aaz107 = " + amdto.getAaz107());
/* 374 */     sql1.append(" and a.eke111 >=" + amdto.getAae030());
/* 375 */     sql1.append(" and a.eke111 <=" + amdto.getAae031());
/* 376 */     if (amdto.getEke108().equals("20")) {
/* 377 */       sql1.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 379 */       sql1.append(" and a.eae020=" + amdto.getEke108());
/*     */     } 
/*     */     
/* 382 */     Query f = sess.createQuery(sql1.toString());
/* 383 */     if (!f.list().isEmpty()) {
/* 384 */       throw new AppException("璇ュ尰闄㈢櫥甯愭暟鎹湁鍙樺姩璇烽噸鏂扮敓鎴愭湀缁撶畻鏁版嵁锛?);
/*     */     }
/*     */     
/* 387 */     Query query = sess.createQuery("from Kf20 where aaz272=" + amdto.getAaz272());
/* 388 */     Kf20 kf20 = (Kf20)query.uniqueResult();
/* 389 */     kf20.setEkb011(amdto.getEkb011());
/* 390 */     kf20.setEkb029(new Double(amdto.getEkb029().doubleValue()));
/* 391 */     kf20.setEkb020(new Double(amdto.getEkb020().doubleValue()));
/* 392 */     kf20.setEkb028(new Double(amdto.getEkb028().doubleValue()));
/* 393 */     kf20.setEkb027(new Double(amdto.getEkb027().doubleValue()));
/* 394 */     kf20.setAkb070(new Double(amdto.getAkb070().doubleValue()));
/* 395 */     kf20.setAkb071(new Double(amdto.getAkb071().doubleValue()));
/* 396 */     kf20.setAkc264(new Double(amdto.getAkc264().doubleValue()));
/* 397 */     kf20.setAae013(amdto.getAae013());
/* 398 */     kf20.setAkb090(amdto.getAkb090());
/* 399 */     kf20.setEaz002("0");
/* 400 */     kf20.setEaz003(null);
/* 401 */     kf20.setEaz004(null);
/* 402 */     kf20.setAae015(null);
/* 403 */     kf20.setAae014(null);
/* 404 */     kf20.setAae016("0");
/* 405 */     kf20.setAka018("2");
/* 406 */     kf20.setAae002(amdto.getAae002());
/* 407 */     sess.update(kf20);
/* 408 */     StringBuffer sql = new StringBuffer();
/* 409 */     sql.append(" update kc25 a set ekz025='2' ");
/* 410 */     sql.append(" where a.eke111 >=" + kf20.getAae030());
/* 411 */     sql.append(" and a.eke111 <=" + kf20.getAae031());
/* 412 */     sql.append(" and a.aaz107 =" + amdto.getAaz107());
/* 413 */     sql.append(" and a.aka030 = '2' and a.ekz025 ='1' and Aaz272=" + kf20.getAaz272());
/* 414 */     if (amdto.getEke108().equals("20")) {
/* 415 */       sql.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 417 */       sql.append(" and a.eae020 ='" + amdto.getEke108() + "' ");
/*     */     } 
/* 419 */     HBUtil.executeUpdate(sql.toString());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveToAll(String grid1Data) throws AppException {
/* 479 */     JSONArray jList = JSONArray.fromObject(grid1Data);
/* 480 */     for (int i = 0; i < jList.size(); i++) {
/* 481 */       JSONObject jObj = jList.getJSONObject(i);
/* 482 */       boolean checked = jObj.getBoolean("check");
/* 483 */       String aka018 = jObj.getString("aka018");
/* 484 */       if (checked && aka018.equals("1")) {
/* 485 */         HBSession sess = HBUtil.getHBSession();
/* 486 */         StringBuffer sql1 = new StringBuffer();
/*     */         
/* 488 */         String eke108 = jObj.getString("eae020");
/* 489 */         String aaz272 = jObj.getString("aaz272");
/* 490 */         String aaz107 = jObj.getString("aaz107");
/* 491 */         String aae030 = jObj.getString("aae030");
/* 492 */         String aae031 = jObj.getString("aae031");
/* 493 */         String aka078 = jObj.getString("aka078");
/*     */         
/* 495 */         if (aka078.equals("1")) {
/* 496 */           if ("25".equals(eke108)) {
/* 497 */             sql1.append(" from Kc25 a where a.aka030='2' And a.aka130 <> '10' and a.ekz025 ='1' and aae140='25' and a.aka130 like '1%' and (aaz272 is null  or aaz272 <> " + aaz272 + ")");
/*     */           } else {
/* 499 */             sql1.append(" from Kc25 a where a.aka030='2' And a.aka130 <> '10' and a.ekz025 ='1' and aae140='20' and a.aka130 like '1%'  and (aaz272 is null  or aaz272 <> " + aaz272 + ")");
/*     */           } 
/* 501 */         } else if (aka078.equals("2")) {
/* 502 */           if ("25".equals(eke108)) {
/* 503 */             sql1.append(" from Kc25 a where a.aka030='2' And a.aka130 <> '10' and a.ekz025 ='1' and aae140='25' and a.aka130 like '2%' and (aaz272 is null  or aaz272 <> " + aaz272 + ")");
/*     */           } else {
/* 505 */             sql1.append(" from Kc25 a where a.aka030='2' And a.aka130 <> '10' and a.ekz025 ='1' and aae140='20' and a.aka130 like '2%'  and (aaz272 is null  or aaz272 <> " + aaz272 + ")");
/*     */           }
/*     */         
/* 508 */         } else if ("25".equals(eke108)) {
/* 509 */           sql1.append(" from Kc25 a where a.aka030='2' And a.aka130 <> '10' and a.ekz025 ='1' and aae140='25' and (aaz272 is null  or aaz272 <> " + aaz272 + ")");
/*     */         } else {
/* 511 */           sql1.append(" from Kc25 a where a.aka030='2' And a.aka130 <> '10' and a.ekz025 ='1' and aae140='20' and (aaz272 is null  or aaz272 <> " + aaz272 + ")");
/*     */         } 
/*     */         
/* 514 */         sql1.append(" and a.aaz107 = " + aaz107);
/* 515 */         sql1.append(" and a.eke111 >=" + aae030);
/* 516 */         sql1.append(" and a.eke111 <=" + aae031);
/* 517 */         if (eke108.equals("20")) {
/* 518 */           sql1.append(" and a.eae020 in ('20','24','29')");
/*     */         } else {
/* 520 */           sql1.append(" and a.eae020=" + eke108);
/*     */         } 
/*     */         
/* 523 */         Query f = sess.createQuery(sql1.toString());
/* 524 */         if (!f.list().isEmpty()) {
/* 525 */           Kb01 kb01 = (Kb01)sess.createQuery("from Kb01 where aaz107=" + aaz107).uniqueResult();
/* 526 */           throw new AppException(String.valueOf(kb01.getAae044()) + "鐧诲笎鏁版嵁鏈夊彉鍔ㄨ閲嶆柊鐢熸垚鏈堢粨绠楁暟鎹紒");
/*     */         } 
/*     */         
/* 529 */         Query query = sess.createQuery(" from Kf20 a where a.aaz272 = " + aaz272);
/* 530 */         List<Kf20> queryList = query.list();
/* 531 */         Kf20 kf20 = new Kf20();
/* 532 */         kf20 = queryList.get(0);
/* 533 */         kf20.setEkb029(Double.valueOf(0.0D));
/* 534 */         kf20.setEkb028(Double.valueOf(0.0D));
/* 535 */         kf20.setEkb027(Double.valueOf(0.0D));
/* 536 */         kf20.setEaz002("0");
/* 537 */         kf20.setEaz003(null);
/* 538 */         kf20.setEaz004(null);
/* 539 */         kf20.setAae015(null);
/* 540 */         kf20.setAae014(null);
/* 541 */         kf20.setAae016("0");
/* 542 */         kf20.setAka018("2");
/* 543 */         sess.update(kf20);
/*     */         
/* 545 */         StringBuffer sql = new StringBuffer();
/* 546 */         sql.append(" update kc25 a set ekz025='2' ");
/* 547 */         sql.append(" where a.eke111 >=" + kf20.getAae030());
/* 548 */         sql.append(" and a.eke111 <=" + kf20.getAae031());
/* 549 */         sql.append(" and a.aaz107 =" + aaz107);
/* 550 */         sql.append(" and a.aka030 = '2' and a.ekz025 ='1' and Aaz272=" + kf20.getAaz272());
/* 551 */         if (eke108.equals("20")) {
/* 552 */           sql.append(" and a.eae020 in ('20','24','29')");
/*     */         } else {
/* 554 */           sql.append(" and a.eae020 ='" + eke108 + "' ");
/*     */         } 
/* 556 */         HBUtil.executeUpdate(sql.toString());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\AllocateMonthlyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
