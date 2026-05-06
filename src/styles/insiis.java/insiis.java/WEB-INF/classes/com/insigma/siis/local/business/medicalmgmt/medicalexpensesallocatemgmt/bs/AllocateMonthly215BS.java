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
/*     */ public class AllocateMonthly215BS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/*  37 */     List<AllocateMonthlyDTO> return_List = new ArrayList<AllocateMonthlyDTO>();
/*  38 */     if (amdto.getEke108().equals("100")) {
/*  39 */       amdto.setEke108("20");
/*  40 */       queryAll(amdto, return_List);
/*  41 */       amdto.setEke108("25");
/*  42 */       queryAll(amdto, return_List);
/*  43 */       amdto.setEke108("27");
/*  44 */       queryAll(amdto, return_List);
/*     */     } else {
/*  46 */       queryAll(amdto, return_List);
/*     */     } 
/*  48 */     return return_List;
/*     */   }
/*     */ 
/*     */   
/*     */   public void queryAll(AllocateMonthlyDTO amdto, List<AllocateMonthlyDTO> listAll) throws AppException {
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     StringBuffer sql = new StringBuffer();
/*  55 */     if (amdto.getAka018().equals("0")) {
/*  56 */       sql.append("select b.akb020, b.aaz107, b.aae044 from Kb01 b where b.aaz107 in (select distinct a.aaz107 from Kc25 a where a.aaz107 = b.aaz107  and a.aka030 = '2' and nvl(a.ekz025,'0')='0' ");
/*     */       
/*  58 */       if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/*  59 */         sql.append(" and a.aaz107 = " + amdto.getAaz107());
/*     */       }
/*     */       
/*  62 */       if (amdto.getEke111_bg() != null && !amdto.getEke111_bg().equals("")) {
/*  63 */         sql.append(" and a.ake010 >=" + DateUtil.strDateToNum(amdto.getEke111_bg()));
/*     */       }
/*  65 */       if (amdto.getEke111_ed() != null && !amdto.getEke111_ed().equals("")) {
/*  66 */         sql.append(" and a.ake010 <=" + DateUtil.strDateToNum(amdto.getEke111_ed()));
/*     */       }
/*  68 */       sql.append(")");
/*     */ 
/*     */       
/*  71 */       sql.append(" order by b.aae013 ");
/*     */       
/*  73 */       SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  74 */       List<?> queryList = sQLQuery.list();
/*  75 */       if (queryList.size() > 0) {
/*  76 */         for (int i = 0; i < queryList.size(); i++) {
/*  77 */           AllocateMonthlyDTO allmondto = new AllocateMonthlyDTO();
/*  78 */           CopyIgnoreProperty.copy(queryList.get(0), allmondto);
/*  79 */           allmondto.setAae044((String)((Object[])queryList.get(i))[2]);
/*  80 */           allmondto.setAkb020((String)((Object[])queryList.get(i))[0]);
/*     */           
/*  82 */           Object[] obj = (Object[])queryList.get(i);
/*  83 */           allmondto.setAaz107(Long.valueOf(obj[1].toString().trim()));
/*     */           
/*  85 */           if (amdto.getEke108().equals("20")) {
/*  86 */             allmondto.setEae020("20");
/*  87 */           } else if (amdto.getEke108().equals("25")) {
/*  88 */             allmondto.setEae020("25");
/*  89 */           } else if (amdto.getEke108().equals("27")) {
/*  90 */             allmondto.setEae020("27");
/*     */           } 
/*     */           
/*  93 */           listAll.add(allmondto);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/*  98 */     StringBuffer sql2 = new StringBuffer();
/*     */     
/* 100 */     if ("2".equals(amdto.getAka018())) {
/* 101 */       sql2.append(" from Kf20 a,Kb01 b,Sysuser s where a.aaz107=b.aaz107 and s.username=a.aae011 and a.eke108='" + amdto.getEke108() + "' ");
/* 102 */       if (amdto.getAaz107() != null && !amdto.getAaz107().equals("")) {
/* 103 */         sql2.append(" and b.aaz107 = " + amdto.getAaz107());
/*     */       }
/* 105 */       if (amdto.getAka018() != null && !amdto.getAka018().equals("")) {
/* 106 */         sql2.append(" and a.aka018 = " + amdto.getAka018());
/*     */       }
/* 108 */       sql.append(" and a.aka028 ='0' ");
/* 109 */       if (amdto.getAke056_bg() != null && !amdto.getAke056_bg().equals("")) {
/* 110 */         sql2.append(" and a.ake056 >=" + DateUtil.strDateToNum(amdto.getAke056_bg()));
/*     */       }
/* 112 */       if (amdto.getAke056_ed() != null && !amdto.getAke056_ed().equals("")) {
/* 113 */         sql2.append(" and a.ake056<=" + DateUtil.strDateToNum(amdto.getAke056_ed()));
/*     */       }
/* 115 */       if (amdto.getEkf004() != null && !amdto.getEkf004().equals("")) {
/* 116 */         sql2.append(" and b.ekf004= " + amdto.getEkf004() + " ");
/*     */       }
/* 118 */       sql2.append(" order by b.aae013 ");
/*     */       
/* 120 */       Query query1 = sess.createQuery(sql2.toString());
/* 121 */       List list = query1.list();
/* 122 */       for (int i = 0; i < list.size(); i++) {
/* 123 */         AllocateMonthlyDTO allmondto = new AllocateMonthlyDTO();
/* 124 */         Kb01 k = (Kb01)((Object[])list.get(i))[1];
/* 125 */         CopyIgnoreProperty.copy(((Object[])list.get(i))[0], allmondto);
/* 126 */         allmondto.setAae044(k.getAae044());
/* 127 */         allmondto.setAkb020(k.getAkb020());
/* 128 */         Sysuser s = (Sysuser)((Object[])list.get(i))[2];
/* 129 */         allmondto.setAae011(s.getOperatorname());
/*     */ 
/*     */         
/* 132 */         if (amdto.getEke108().equals("20")) {
/* 133 */           allmondto.setEae020("20");
/* 134 */         } else if (amdto.getEke108().equals("25")) {
/* 135 */           allmondto.setEae020("25");
/* 136 */         } else if (amdto.getEke108().equals("27")) {
/* 137 */           allmondto.setEae020("27");
/*     */         } 
/*     */         
/* 140 */         listAll.add(allmondto);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deletePlan(AllocateMonthlyDTO amdto) throws AppException {
/* 151 */     HBSession sess = HBUtil.getHBSession();
/* 152 */     if ("".equals(amdto.getAae209()) || amdto.getAae209() == null) {
/* 153 */       amdto.setAae209(Long.valueOf(amdto.getAae031().substring(0, 6)));
/*     */     }
/* 155 */     String sql = " from Kf12 where aaz107=" + amdto.getAaz107() + " and aka028='" + amdto.getAka028() + "' and eke108='" + amdto.getEke108() + "' and aae100='1' and (" + 
/* 156 */       " (aae030>=" + amdto.getAae030() + " and aae030<=" + amdto.getAae031() + ") or " + 
/* 157 */       " (aae031>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") or " + 
/* 158 */       " (aae030>=" + amdto.getAae030() + " and aae031<=" + amdto.getAae031() + ") ) ";
/* 159 */     Query query = sess.createQuery(sql);
/* 160 */     if (!query.list().isEmpty()) {
/* 161 */       for (int i = 0; i < query.list().size(); i++) {
/* 162 */         Kf12 kf121 = query.list().get(i);
/* 163 */         if (kf121.getAaz272() != null && kf121.getAaz272().longValue() > 0L && "1".equals(kf121.getFlag())) {
/* 164 */           throw new AppException("瀹氱偣鏈烘瀯<" + amdto.getAae044() + ">宸插瓨鍦ㄧ櫥甯愭椂闂存" + kf121.getAae030() + "-" + kf121.getAae031() + "鐨勫凡鎵ц瀹屾瘯鐨勮鍒掞紝鍗冲凡鐢熸垚鏈堢粨绠楁暟鎹?");
/*     */         }
/*     */         
/* 167 */         sess.delete(kf121);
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
/* 178 */     HBSession sess = HBUtil.getHBSession();
/* 179 */     Kf12 kf12 = new Kf12();
/* 180 */     CopyEventBeanExtends.copy(amdto, kf12);
/* 181 */     kf12.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 182 */     kf12.setAae036(HBUtil.getSysdate());
/* 183 */     kf12.setAae100("1");
/* 184 */     sess.save(kf12);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(AllocateMonthlyDTO amdto) throws SQLException, AppException {
/* 193 */     HBSession session = HBUtil.getHBSession();
/* 194 */     Long aaz272 = Long.valueOf(0L);
/*     */     
/* 196 */     CallableStatement proc = session.connection().prepareCall("{ call SIM_MEDBIGCARE.p_Hipyacct_SH(?,?,?,?,?,?,?,?,?,?,?) }");
/*     */     
/* 198 */     proc.setLong(1, amdto.getAaz002().longValue());
/* 199 */     proc.setLong(2, amdto.getAaz308().longValue());
/* 200 */     proc.setLong(3, Long.valueOf(amdto.getAae030()).longValue());
/* 201 */     proc.setLong(4, Long.valueOf(amdto.getAae031()).longValue());
/* 202 */     proc.setLong(5, amdto.getAaz107().longValue());
/* 203 */     proc.setString(6, amdto.getEke108());
/* 204 */     proc.setString(7, amdto.getAka028());
/* 205 */     proc.setString(8, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 206 */     proc.registerOutParameter(9, 12);
/* 207 */     proc.registerOutParameter(10, 4);
/* 208 */     proc.registerOutParameter(11, 12);
/* 209 */     proc.execute();
/* 210 */     if (proc.getInt(10) < 0) {
/* 211 */       throw new AppException(proc.getString(11));
/*     */     }
/* 213 */     aaz272 = Long.valueOf(proc.getLong(9));
/* 214 */     if (proc != null) {
/* 215 */       proc.close();
/*     */     }
/* 217 */     return aaz272;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTiaoZhen(AllocateMonthlyDTO amdto) throws AppException {
/* 225 */     HBSession sess = HBUtil.getHBSession();
/* 226 */     StringBuffer sql1 = new StringBuffer();
/* 227 */     if ("25".equals(amdto.getEke108())) {
/* 228 */       sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='25' and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */     } else {
/* 230 */       sql1.append(" from Kc25 a where a.aka030='2' and a.ekz025 ='1' and aae140='20' and (aaz272 is null  or aaz272 <> " + amdto.getAaz272() + ")");
/*     */     } 
/* 232 */     sql1.append(" and a.aaz107 = " + amdto.getAaz107());
/* 233 */     sql1.append(" and a.eke111 >=" + amdto.getAae030());
/* 234 */     sql1.append(" and a.eke111 <=" + amdto.getAae031());
/* 235 */     if (amdto.getEke108().equals("20")) {
/* 236 */       sql1.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 238 */       sql1.append(" and a.eae020=" + amdto.getEke108());
/*     */     } 
/*     */     
/* 241 */     Query f = sess.createQuery(sql1.toString());
/* 242 */     if (!f.list().isEmpty()) {
/* 243 */       throw new AppException("璇ュ尰闄㈢櫥甯愭暟鎹湁鍙樺姩璇烽噸鏂扮敓鎴愭湀缁撶畻鏁版嵁锛?);
/*     */     }
/*     */     
/* 246 */     Query query = sess.createQuery("from Kf20 where aaz272=" + amdto.getAaz272());
/* 247 */     Kf20 kf20 = (Kf20)query.uniqueResult();
/* 248 */     kf20.setEkb011(amdto.getEkb011());
/* 249 */     kf20.setEkb029(new Double(amdto.getEkb029().doubleValue()));
/* 250 */     kf20.setEkb020(new Double(amdto.getEkb020().doubleValue()));
/* 251 */     kf20.setEkb028(new Double(amdto.getEkb028().doubleValue()));
/* 252 */     kf20.setEkb027(new Double(amdto.getEkb027().doubleValue()));
/* 253 */     kf20.setAkc264(new Double(amdto.getAkc264().doubleValue()));
/* 254 */     kf20.setAae013(amdto.getAae013());
/* 255 */     kf20.setAkb090(amdto.getAkb090());
/* 256 */     kf20.setEaz002("0");
/* 257 */     kf20.setEaz003(null);
/* 258 */     kf20.setEaz004(null);
/* 259 */     kf20.setAae015(null);
/* 260 */     kf20.setAae014(null);
/* 261 */     kf20.setAae016("0");
/* 262 */     kf20.setAka018("2");
/* 263 */     sess.update(kf20);
/* 264 */     StringBuffer sql = new StringBuffer();
/* 265 */     sql.append(" update kc25 a set ekz025='2' ");
/* 266 */     sql.append(" where a.eke111 >=" + kf20.getAae030());
/* 267 */     sql.append(" and a.eke111 <=" + kf20.getAae031());
/* 268 */     sql.append(" and a.aaz107 =" + amdto.getAaz107());
/* 269 */     sql.append(" and a.aka030 = '2' and a.ekz025 ='1' and Aaz272=" + kf20.getAaz272());
/* 270 */     if (amdto.getEke108().equals("20")) {
/* 271 */       sql.append(" and a.eae020 in ('20','24','29')");
/*     */     } else {
/* 273 */       sql.append(" and a.eae020 ='" + amdto.getEke108() + "' ");
/*     */     } 
/* 275 */     HBUtil.executeUpdate(sql.toString());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\AllocateMonthly215BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
