/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysuser;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf25;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.module.medicalmgmt.yearclear.YearClearDTO;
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
/*     */ public class YearClearBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(YearClearDTO amdto) throws AppException {
/*  41 */     List<YearClearDTO> return_List = new ArrayList<YearClearDTO>();
/*  42 */     if (amdto.getEke108().equals("100")) {
/*  43 */       amdto.setEke108("20");
/*  44 */       queryAll(amdto, return_List);
/*  45 */       amdto.setEke108("25");
/*  46 */       queryAll(amdto, return_List);
/*  47 */       amdto.setEke108("27");
/*  48 */       queryAll(amdto, return_List);
/*     */     } else {
/*  50 */       queryAll(amdto, return_List);
/*     */     } 
/*  52 */     return return_List;
/*     */   }
/*     */ 
/*     */   
/*     */   public void queryAll(YearClearDTO dto, List<YearClearDTO> listAll) throws AppException {
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*  58 */     StringBuffer sql = new StringBuffer();
/*  59 */     if (dto.getAka018().equals("0")) {
/*  60 */       sql.append("select b.akb020,b.aaz107,b.aae044,b.aae008,b.aae009,b.aae010 from  Kb01 b where b.akb022='1'  and b.aaz107 in (select distinct a.aaz107 from Kc25 a,year_fzywmx c where Month = To_Char(Substr(a.Ake010, 0, 6))  And Hospital_Id = To_Char(a.Aaz107) ");
/*     */ 
/*     */ 
/*     */       
/*  64 */       if (dto.getAaz107() != null && !dto.getAaz107().equals("")) {
/*  65 */         sql.append(" and b.aaz107 = " + dto.getAaz107());
/*     */       }
/*     */       
/*  68 */       sql.append(" And Class_Name = a.Aae140 And Bill_No = To_Char(a.Aaz216) And Area_Code = '330499' And Pay_Type = '1'   and Not exists(Select 1 From Kf25 cc Where cc.aaz107=a.aaz107 and aae001=" + 
/*  69 */           dto.getAae001() + 
/*  70 */           " And cc.Eaz002 <> '2' And cc.Aae016 <> '2') ");
/*     */       
/*  72 */       if (dto.getEke108().equals("20")) {
/*  73 */         sql.append(" and a.eae020 in ('20','24','29') ");
/*  74 */       } else if (dto.getEke108().equals("27")) {
/*  75 */         sql.append(" and a.eae020 in ('27') ");
/*  76 */       } else if (dto.getEke108().equals("25")) {
/*  77 */         sql.append(" and a.eae020 in ('25') ");
/*     */       } 
/*  79 */       sql.append(") and b.aaz107 not in (select k.aaz107 from Kf25 k where eaz002<>'2' and aae016<>'2' ");
/*     */       
/*  81 */       if (dto.getEke108() != null && !dto.getEke108().equals("")) {
/*  82 */         sql.append(" and k.eke108='" + dto.getEke108() + "'");
/*     */       }
/*  84 */       sql.append(" and k.aka028 ='0' ");
/*  85 */       if (dto.getAke056_bg() != null && !dto.getAke056_bg().equals("")) {
/*  86 */         sql.append(" and k.ake056 >=" + DateUtil.strDateToNum(dto.getAke056_bg()));
/*     */       }
/*  88 */       if (dto.getAke056_ed() != null && !dto.getAke056_ed().equals("")) {
/*  89 */         sql.append(" and k.ake056 <=" + DateUtil.strDateToNum(dto.getAke056_ed()));
/*     */       }
/*  91 */       sql.append(")");
/*  92 */       if (dto.getAaz107() != null && !dto.getAaz107().equals("")) {
/*  93 */         sql.append(" and b.aaz107 = " + dto.getAaz107());
/*     */       }
/*  95 */       if (dto.getEkf004() != null && !dto.getEkf004().equals("")) {
/*  96 */         sql.append(" and b.ekf004= " + dto.getEkf004() + " ");
/*     */       }
/*  98 */       sql.append("  And b.aaz107 In (Select aaz107 From kb01_drgs)  order by b.aae013 ");
/*  99 */       SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 100 */       List<?> queryList = sQLQuery.list();
/* 101 */       if (queryList.size() > 0) {
/* 102 */         for (int i = 0; i < queryList.size(); i++) {
/* 103 */           YearClearDTO allmondto = new YearClearDTO();
/* 104 */           CopyIgnoreProperty.copy(queryList.get(0), allmondto);
/* 105 */           allmondto.setAae044((String)((Object[])queryList.get(i))[2]);
/* 106 */           allmondto.setAkb020((String)((Object[])queryList.get(i))[0]);
/* 107 */           Object[] obj = (Object[])queryList.get(i);
/* 108 */           allmondto.setAaz107(Long.valueOf(obj[1].toString().trim()));
/*     */           
/* 110 */           allmondto.setAae008((String)((Object[])queryList.get(i))[3]);
/* 111 */           allmondto.setAae009((String)((Object[])queryList.get(i))[4]);
/* 112 */           allmondto.setAae010((String)((Object[])queryList.get(i))[5]);
/*     */           
/* 114 */           if (dto.getEke108().equals("20")) {
/* 115 */             allmondto.setEae020("20");
/* 116 */           } else if (dto.getEke108().equals("25")) {
/* 117 */             allmondto.setEae020("25");
/* 118 */           } else if (dto.getEke108().equals("27")) {
/* 119 */             allmondto.setEae020("27");
/*     */           } 
/* 121 */           listAll.add(allmondto);
/*     */         } 
/*     */       }
/* 124 */     } else if ("1".equals(dto.getAka018())) {
/* 125 */       StringBuffer sql2 = new StringBuffer();
/* 126 */       sql2.append(" from Kf25 a,Kb01 b,Sysuser s where a.aaz107=b.aaz107 and s.username=a.aae011 and aae001=" + dto.getAae001() + " and a.eke108='" + 
/* 127 */           dto.getEke108() + "' and b.akb022 = '1' ");
/* 128 */       if (dto.getAaz107() != null && !dto.getAaz107().equals("")) {
/* 129 */         sql2.append(" and b.aaz107 = " + dto.getAaz107());
/*     */       }
/* 131 */       if (dto.getAka018() != null && !dto.getAka018().equals("")) {
/* 132 */         sql2.append(" and a.aka018 = " + dto.getAka018());
/*     */       }
/* 134 */       sql.append(" and a.aka028 ='0' ");
/* 135 */       if (dto.getAke056_bg() != null && !dto.getAke056_bg().equals("")) {
/* 136 */         sql2.append(" and a.ake056 >=" + DateUtil.strDateToNum(dto.getAke056_bg()));
/*     */       }
/* 138 */       if (dto.getAke056_ed() != null && !dto.getAke056_ed().equals("")) {
/* 139 */         sql2.append(" and a.ake056<=" + DateUtil.strDateToNum(dto.getAke056_ed()));
/*     */       }
/* 141 */       if (dto.getEkf004() != null && !dto.getEkf004().equals("")) {
/* 142 */         sql2.append(" and b.ekf004= " + dto.getEkf004() + " ");
/*     */       }
/* 144 */       sql2.append(" order by b.aae013 ");
/* 145 */       Query query1 = sess.createQuery(sql2.toString());
/* 146 */       List list = query1.list();
/* 147 */       for (int i = 0; i < list.size(); i++) {
/* 148 */         YearClearDTO allmondto = new YearClearDTO();
/* 149 */         Kb01 k = (Kb01)((Object[])list.get(i))[1];
/* 150 */         CopyIgnoreProperty.copy(((Object[])list.get(i))[0], allmondto);
/* 151 */         allmondto.setAae044(k.getAae044());
/* 152 */         allmondto.setAkb020(k.getAkb020());
/* 153 */         Sysuser s = (Sysuser)((Object[])list.get(i))[2];
/* 154 */         allmondto.setAae011(s.getOperatorname());
/*     */ 
/*     */         
/* 157 */         allmondto.setAae008(k.getAae008());
/* 158 */         allmondto.setAae009(k.getAae009());
/* 159 */         allmondto.setAae010(k.getAae010());
/*     */         
/* 161 */         if (dto.getEke108().equals("20")) {
/* 162 */           allmondto.setEae020("20");
/* 163 */         } else if (dto.getEke108().equals("25")) {
/* 164 */           allmondto.setEae020("25");
/* 165 */         } else if (dto.getEke108().equals("27")) {
/* 166 */           allmondto.setEae020("27");
/*     */         } 
/*     */         
/* 169 */         listAll.add(allmondto);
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
/*     */   public Long save(YearClearDTO dto) throws SQLException, AppException {
/* 182 */     HBSession session = HBUtil.getHBSession();
/* 183 */     Long aaz272 = Long.valueOf(0L);
/* 184 */     CallableStatement proc = null;
/* 185 */     proc = session.connection().prepareCall("{ call Sim_Medbigcare_Drgs.p_Yearclear(?,?,?,?,?,?,?,?,?,?) }");
/* 186 */     proc.setLong(1, dto.getAaz002().longValue());
/* 187 */     proc.setLong(2, dto.getAaz308().longValue());
/* 188 */     proc.setLong(3, Long.valueOf(dto.getAae001().longValue()).longValue());
/* 189 */     proc.setLong(4, dto.getAaz107().longValue());
/* 190 */     proc.setString(5, dto.getEke108());
/* 191 */     proc.setString(6, dto.getAka028());
/* 192 */     proc.setString(7, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 193 */     proc.registerOutParameter(8, 12);
/* 194 */     proc.registerOutParameter(9, 4);
/* 195 */     proc.registerOutParameter(10, 12);
/* 196 */     proc.execute();
/* 197 */     if (proc.getInt(9) < 0) {
/* 198 */       throw new AppException(proc.getString(10));
/*     */     }
/* 200 */     aaz272 = Long.valueOf(proc.getLong(8));
/* 201 */     if (proc != null) {
/* 202 */       proc.close();
/*     */     }
/* 204 */     return aaz272;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTiaoZhen(YearClearDTO dto) throws Exception {
/* 214 */     HBSession sess = HBUtil.getHBSession();
/* 215 */     Query query = sess.createQuery("from Kf25 where aaz272=" + dto.getAaz272());
/* 216 */     Kf25 kf25 = (Kf25)query.uniqueResult();
/* 217 */     kf25.setAkc264(new Double(dto.getAkc264().doubleValue()));
/* 218 */     kf25.setAae013(dto.getAae013());
/* 219 */     kf25.setEaz002("1");
/* 220 */     kf25.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 221 */     kf25.setEaz004(HBUtil.getSysdate());
/* 222 */     kf25.setAae015(null);
/* 223 */     kf25.setAae014(null);
/* 224 */     kf25.setAae016("0");
/* 225 */     kf25.setAka018("2");
/* 226 */     sess.update(kf25);
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveToAll(String grid1Data) throws AppException {
/* 231 */     JSONArray jList = JSONArray.fromObject(grid1Data);
/* 232 */     for (int i = 0; i < jList.size(); i++) {
/* 233 */       JSONObject jObj = jList.getJSONObject(i);
/* 234 */       boolean checked = jObj.getBoolean("check");
/* 235 */       String aka018 = jObj.getString("aka018");
/* 236 */       if (checked && aka018.equals("1")) {
/* 237 */         HBSession sess = HBUtil.getHBSession();
/* 238 */         String aaz272 = jObj.getString("aaz272");
/* 239 */         Query query = sess.createQuery(" from Kf25 a where a.aaz272 = " + aaz272);
/* 240 */         List<Kf25> queryList = query.list();
/* 241 */         Kf25 kf25 = new Kf25();
/* 242 */         kf25 = queryList.get(0);
/* 243 */         kf25.setEaz002("1");
/* 244 */         kf25.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 245 */         kf25.setEaz004(HBUtil.getSysdate());
/* 246 */         kf25.setAae015(null);
/* 247 */         kf25.setAae014(null);
/* 248 */         kf25.setAae016("0");
/* 249 */         kf25.setAka018("2");
/* 250 */         sess.update(kf25);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\YearClearBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
