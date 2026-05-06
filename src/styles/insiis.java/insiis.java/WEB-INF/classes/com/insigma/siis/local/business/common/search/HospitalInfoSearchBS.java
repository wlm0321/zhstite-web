/*     */ package WEB.com.insigma.siis.local.business.common.search;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.search.HospitalInfoDTO;
/*     */ import com.insigma.siis.local.business.common.search.ProjectNameDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc48;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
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
/*     */ public class HospitalInfoSearchBS
/*     */ {
/*     */   public HospitalInfoDTO getHospitalInfoByCode(HospitalInfoDTO dto) throws AppException {
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     List<Kc41> kc41List = sess.createQuery(
/*  36 */         "from Kc41 a where a.aka083='03' and a.aac001=:aac001")
/*  37 */       .setLong("aac001", Long.parseLong(dto.getAac001())).list();
/*  38 */     if (kc41List.size() <= 0) {
/*  39 */       List<Kb01> kb01List = sess.createQuery(
/*  40 */           "from Kb01 a where a.akb020=:akb020").setString("akb020", 
/*  41 */           dto.getAkb020()).list();
/*  42 */       if (kb01List.size() <= 0) {
/*  43 */         throw new AppException("鍖婚櫌缂栫爜涓嶅瓨鍦?);
/*     */       }
/*  45 */       Kb01 kb01 = kb01List.get(0);
/*     */       
/*  47 */       dto.setAae044(kb01.getAae044());
/*  48 */       dto.setAaz107(kb01.getAaz107());
/*     */     } else {
/*  50 */       Kc41 kc41 = kc41List.get(0);
/*  51 */       dto.setAaz267(kc41.getAaz267());
/*  52 */       List<Kc48> kc48List = sess.createQuery(
/*  53 */           "from Kc48 a where a.aaz267=:aaz267").setLong("aaz267", 
/*  54 */           dto.getAaz267().longValue()).list();
/*  55 */       if (kc48List.size() <= 0) {
/*  56 */         throw new AppException("鍖婚櫌缂栫爜涓嶅瓨鍦?);
/*     */       }
/*  58 */       Kc48 kc48 = kc48List.get(0);
/*     */       
/*  60 */       dto.setAae044(kc48.getAkb021());
/*  61 */       dto.setAaz107(kc48.getAaz107());
/*     */     } 
/*  63 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ProjectNameDTO> getProjectName(ProjectNameDTO dto) throws AppException {
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     CommonQueryBS query_person = new CommonQueryBS();
/*  71 */     query_person.setConnection(sess.connection());
/*  72 */     List<ProjectNameDTO> list = new ArrayList<ProjectNameDTO>();
/*  73 */     String sql = "select a.ake003,a.ake002,a.ake001,a.aka061,a.aka074,b.eka018,b.aka057,a.aka040,a.eke001 from ka02 a,ka21 b,aa10 c where a.ake001 = b.ake001 and b.aae100 = '1' and b.eka018=c.aaa102 and c.aaa100='EKA018' and instr(c.aaa105," + 
/*     */       
/*  75 */       dto.getAkc021() + "||',',1,1)>0 ";
/*  76 */     if (!dto.getAke003().equals("")) {
/*  77 */       sql = String.valueOf(sql) + " and   a.ake003 like '%" + dto.getAke003().toString() + "%'";
/*     */     }
/*  79 */     if (!dto.getAke001().equals("")) {
/*  80 */       sql = String.valueOf(sql) + "  and a.ake001 like '%" + dto.getAke001().toString() + "%'";
/*     */     }
/*  82 */     if (!dto.getAke002().equals("")) {
/*  83 */       sql = String.valueOf(sql) + " and a.ake002 like '%" + dto.getAke002().toString() + "%'";
/*     */     }
/*  85 */     if (!dto.getEke039().equals("")) {
/*  86 */       sql = String.valueOf(sql) + " and a.eke039 like '%" + dto.getEke039().toString().toUpperCase() + "%'";
/*     */     }
/*  88 */     if (!dto.getAka061().equals("")) {
/*  89 */       sql = String.valueOf(sql) + " and a.aka061 like '%" + dto.getAka061().toString() + "%'";
/*     */     }
/*  91 */     if (!dto.getAae030().equals("")) {
/*  92 */       sql = String.valueOf(sql) + " and a.aae030 <= '" + dto.getAae030().toString() + "' and (a.aae031 >= '" + dto.getAae030().toString() + "' or a.aae031 is null)" + 
/*  93 */         " and b.aae030 <= '" + dto.getAae030().toString() + "' and (b.aae031 >= '" + dto.getAae030().toString() + "' or b.aae031 is null)";
/*     */     }
/*     */     
/*  96 */     sql = String.valueOf(sql) + "union all select a.ake003,a.ake002,a.ake001,a.aka061,'' aka074,b.eka018,b.aka057,'' aka040," + 
/*  97 */       "'' eke001 from ka03 a,ka21 b,aa10 c where a.ake001 = b.ake001 and b.aae100 = '1' and a.aae100 = '1' " + 
/*  98 */       "and b.eka018=c.aaa102 and c.aaa100='EKA018' and instr(c.aaa105," + dto.getAkc021() + "||',',1,1)>0 ";
/*  99 */     if (!dto.getAke003().equals("")) {
/* 100 */       sql = String.valueOf(sql) + " and   a.ake003 like '%" + dto.getAke003().toString() + "%'";
/*     */     }
/* 102 */     if (!dto.getAke001().equals("")) {
/* 103 */       sql = String.valueOf(sql) + "  and a.ake001 like '%" + dto.getAke001().toString() + "%'";
/*     */     }
/* 105 */     if (!dto.getAke002().equals("")) {
/* 106 */       sql = String.valueOf(sql) + " and a.ake002 like '%" + dto.getAke002().toString() + "%'";
/*     */     }
/* 108 */     if (!dto.getEke039().equals("")) {
/* 109 */       sql = String.valueOf(sql) + " and a.eke039 like '%" + dto.getEke039().toString().toUpperCase() + "%'";
/*     */     }
/* 111 */     if (!dto.getAka061().equals("")) {
/* 112 */       sql = String.valueOf(sql) + " and a.aka061 like '%" + dto.getAka061().toString() + "%'";
/*     */     }
/* 114 */     if (!dto.getAae030().equals("")) {
/* 115 */       sql = String.valueOf(sql) + " and a.aae030 <= '" + dto.getAae030().toString() + "' and (a.aae031 >= '" + dto.getAae030().toString() + "' or a.aae031 is null) " + 
/* 116 */         " and b.aae030 <= '" + dto.getAae030().toString() + "' and (b.aae031 >= '" + dto.getAae030().toString() + "' or b.aae031 is null)";
/*     */     }
/*     */     
/* 119 */     query_person.setQuerySQL(sql);
/*     */     
/* 121 */     Vector<?> vector_person = query_person.query();
/* 122 */     Iterator<?> iterator_person = vector_person.iterator();
/* 123 */     while (iterator_person.hasNext()) {
/* 124 */       HashMap tmp = (HashMap)iterator_person.next();
/* 125 */       ProjectNameDTO dto1 = new ProjectNameDTO();
/* 126 */       CopyIgnoreProperty.copyHashMap(tmp, dto1);
/* 127 */       list.add(dto1);
/*     */     } 
/* 129 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<HospitalInfoDTO> getHospitalInfo(HospitalInfoDTO dto) throws AppException {
/* 136 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 138 */     if (!dto.getFlag().equals("")) {
/* 139 */       String str = new String();
/* 140 */       if (!dto.getAkb020().equals("")) {
/* 141 */         str = " and   akb020 like '%" + dto.getAkb020().toString() + "%'";
/*     */       }
/* 143 */       if (!dto.getAae044().equals("")) {
/* 144 */         str = String.valueOf(str) + "  and aae044 like '%" + dto.getAae044().toString() + "%'";
/*     */       }
/* 146 */       if (!dto.getAka101().equals("")) {
/* 147 */         str = String.valueOf(str) + " and aka101='" + dto.getAka101().toString() + "'";
/*     */       }
/* 149 */       if (!dto.getAkb022().equals("")) {
/* 150 */         str = String.valueOf(str) + " and akb022='" + dto.getAkb022().toString() + "'";
/*     */       }
/* 152 */       if (!dto.getAkb023().equals("")) {
/* 153 */         str = String.valueOf(str) + " and akb023='" + dto.getAkb023().toString() + "'";
/*     */       }
/* 155 */       if (!dto.getAaa027().equals("")) {
/* 156 */         str = String.valueOf(str) + " and aaa027='" + dto.getAaa027().toString() + "'";
/*     */       }
/* 158 */       if (!dto.getAae100().equals("")) {
/* 159 */         str = String.valueOf(str) + " and aae100='" + dto.getAae100().toString() + "'";
/*     */       }
/* 161 */       List<Kb01> list = sess.createQuery(
/* 162 */           "from Kb01 where  '1'='1'  " + str)
/* 163 */         .list();
/* 164 */       if (list.size() <= 0) {
/* 165 */         throw new AppException("娌℃湁鐩稿叧璁板綍");
/*     */       }
/* 167 */       List<HospitalInfoDTO> list1 = new ArrayList<HospitalInfoDTO>();
/* 168 */       for (int j = 0; j < list.size(); j++) {
/* 169 */         HospitalInfoDTO hdto = new HospitalInfoDTO();
/* 170 */         hdto.setAaz107(((Kb01)list.get(j)).getAaz107());
/* 171 */         hdto.setAkb020(((Kb01)list.get(j)).getAkb020());
/* 172 */         hdto.setAae044(((Kb01)list.get(j)).getAae044());
/* 173 */         hdto.setAka101(((Kb01)list.get(j)).getAka101());
/* 174 */         hdto.setAkb022(((Kb01)list.get(j)).getAkb022());
/* 175 */         hdto.setAae100(((Kb01)list.get(j)).getAae100());
/* 176 */         list1.add(hdto);
/*     */       } 
/* 178 */       return list1;
/*     */     } 
/*     */ 
/*     */     
/* 182 */     if (dto.getAka130().equals("23") || dto.getAka130().equals("13") || dto.getAka130().equals("28")) {
/* 183 */       String t = "'32','35'";
/* 184 */       List<HospitalInfoDTO> list = new ArrayList<HospitalInfoDTO>();
/* 185 */       List kc42List = sess.createSQLQuery(
/* 186 */           " select distinct a.akc172,b.akb020 ,b.aka101,a.aaz294,b.akb022,b.aae100 from Kc42 a,Kb01 b ,Kc41 c  where c.aka084 in('0','1') and a.aaz267=c.aaz267 and b.aaz107=a.aaz294 and c.aka083 in(" + 
/* 187 */           t + ") " + 
/* 188 */           " and c.aac001=:aac001 and c.aae016='1' and c.aae030<=:aae030 and nvl(c.aae031,99999999)>=:aae030")
/* 189 */         .setLong("aac001", Long.parseLong(dto.getAac001()))
/* 190 */         .setLong("aae030", dto.getAae030().longValue()).list();
/* 191 */       if (kc42List.size() <= 0) {
/* 192 */         throw new AppException("娌℃湁鐩稿叧璁板綍");
/*     */       }
/* 194 */       for (int j = 0; j < kc42List.size(); j++) {
/* 195 */         HospitalInfoDTO hdto = new HospitalInfoDTO();
/* 196 */         hdto.setAae044(String.valueOf(((Object[])kc42List.get(j))[0]));
/* 197 */         hdto.setAkb020(String.valueOf(((Object[])kc42List.get(j))[1]));
/* 198 */         hdto.setAka101(String.valueOf(((Object[])kc42List.get(j))[2]));
/* 199 */         hdto.setAaz107(Long.valueOf(String.valueOf(((Object[])kc42List.get(j))[3])));
/* 200 */         hdto.setAkb022(String.valueOf(((Object[])kc42List.get(j))[4]));
/* 201 */         hdto.setAae100(String.valueOf(((Object[])kc42List.get(j))[5]));
/* 202 */         list.add(hdto);
/*     */       } 
/* 204 */       return list;
/*     */     } 
/*     */     
/* 207 */     if (dto.getAka130().equals("15") || dto.getAka130().equals("16") || dto.getAka130().equals("22") || dto.getAka130().equals("24")) {
/* 208 */       List<HospitalInfoDTO> list = new ArrayList<HospitalInfoDTO>();
/* 209 */       List kc47List = sess.createSQLQuery(
/* 210 */           " select distinct b.aae044,b.akb020 ,b.aka101,a.aaz107,b.akb022,b.aae100 from Kc47 a,Kb01 b ,Kc41 c  where a.aaz267=c.aaz267 and b.aaz107=a.aaz107 and c.aac001=:aac001 and c.aae016='1' and c.aae030<=:aae030 and nvl(c.aae031,99999999)>=:aae030")
/*     */ 
/*     */         
/* 213 */         .setLong("aac001", Long.parseLong(dto.getAac001()))
/* 214 */         .setLong("aae030", dto.getAae030().longValue()).list();
/* 215 */       if (kc47List.size() <= 0) {
/* 216 */         throw new AppException("娌℃湁鐩稿叧璁板綍");
/*     */       }
/* 218 */       for (int j = 0; j < kc47List.size(); j++) {
/* 219 */         HospitalInfoDTO hdto = new HospitalInfoDTO();
/* 220 */         hdto.setAae044(String.valueOf(((Object[])kc47List.get(j))[0]));
/* 221 */         hdto.setAkb020(String.valueOf(((Object[])kc47List.get(j))[1]));
/* 222 */         hdto.setAka101(String.valueOf(((Object[])kc47List.get(j))[2]));
/* 223 */         hdto.setAaz107(Long.valueOf(String.valueOf(((Object[])kc47List.get(j))[3])));
/* 224 */         hdto.setAkb022(String.valueOf(((Object[])kc47List.get(j))[4]));
/* 225 */         hdto.setAae100(String.valueOf(((Object[])kc47List.get(j))[5]));
/* 226 */         list.add(hdto);
/*     */       } 
/* 228 */       return list;
/*     */     } 
/* 230 */     if (dto.getAka130().equals("12") || dto.getAka130().equals("21")) {
/* 231 */       List<HospitalInfoDTO> list = new ArrayList<HospitalInfoDTO>();
/* 232 */       Query query1 = sess.createQuery("from Kc41 a where a.aka083 in('31','43','34') and a.aae016='1' and  nvl(a.aae031,'99999999')>=:aae031    and ((a.aka083 = '34' and\nto_char(add_months(to_date(a.aae030 ,'YYYYmmdd'), -3), 'YYYYmmdd') <=\n:aae030) or (a.aka083 in ('31','43') and a.aae030<=:aae030 ))and a.aac001=:aac001 ");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 237 */       query1.setLong("aac001", Long.parseLong(dto.getAac001()));
/* 238 */       query1.setLong("aae030", dto.getAae030().longValue());
/* 239 */       query1.setLong("aae031", dto.getAae031().longValue());
/* 240 */       List<Kc41> kc41List1 = query1.list();
/* 241 */       if (kc41List1.size() > 0) {
/* 242 */         Kc41 kc41 = null;
/* 243 */         kc41 = kc41List1.get(0);
/* 244 */         dto.setAka083(kc41.getAka083());
/* 245 */         dto.setAaz267(kc41.getAaz267());
/*     */         
/* 247 */         List kc48List = sess.createSQLQuery(
/* 248 */             "select a.akb021,b.akb020 ,b.aka101,a.aaz107,b.akb022,b.aae100  from Kc48 a,Kb01 b where a.aaz267=:aaz267 and a.aaz107=b.aaz107 ").setLong(
/* 249 */             "aaz267", dto.getAaz267().longValue()).list();
/* 250 */         if (kc48List.size() <= 0) {
/* 251 */           throw new AppException("娌℃湁鐩稿叧璁板綍");
/*     */         }
/* 253 */         for (int j = 0; j < kc48List.size(); j++) {
/* 254 */           HospitalInfoDTO hdto = new HospitalInfoDTO();
/* 255 */           hdto.setAae044(String.valueOf(((Object[])kc48List.get(j))[0]));
/* 256 */           hdto.setAkb020(String.valueOf(((Object[])kc48List.get(j))[1]));
/* 257 */           hdto.setAka101(String.valueOf(((Object[])kc48List.get(j))[2]));
/* 258 */           hdto.setAaz107(Long.valueOf(String.valueOf(((Object[])kc48List.get(j))[3])));
/* 259 */           hdto.setAkb022(String.valueOf(((Object[])kc48List.get(j))[4]));
/* 260 */           hdto.setAae100(String.valueOf(((Object[])kc48List.get(j))[5]));
/* 261 */           list.add(hdto);
/*     */         } 
/*     */       } 
/* 264 */       return list;
/*     */     } 
/* 266 */     String sql = new String();
/* 267 */     if (!dto.getAkb020().equals("")) {
/* 268 */       sql = " and akb020='" + dto.getAkb020().toString() + "'";
/*     */     }
/* 270 */     if (!dto.getAae044().equals("")) {
/* 271 */       sql = String.valueOf(sql) + "  and aae044 like '%" + dto.getAae044().toString() + "%'";
/*     */     }
/* 273 */     if (!dto.getAka101().equals("")) {
/* 274 */       sql = String.valueOf(sql) + " and aka101='" + dto.getAka101().toString() + "'";
/*     */     }
/* 276 */     if (!dto.getAkb022().equals("")) {
/* 277 */       sql = String.valueOf(sql) + " and akb022='" + dto.getAkb022().toString() + "'";
/*     */     }
/* 279 */     if (!dto.getAkb023().equals("")) {
/* 280 */       sql = String.valueOf(sql) + " and akb023='" + dto.getAkb023().toString() + "'";
/*     */     }
/* 282 */     List<Kb01> kb01Lst = sess.createQuery("from Kb01 where 1=1" + sql)
/* 283 */       .list();
/* 284 */     if (kb01Lst.size() <= 0) {
/* 285 */       throw new AppException("娌℃湁鐩稿叧璁板綍");
/*     */     }
/* 287 */     List<HospitalInfoDTO> dtoLst = new ArrayList<HospitalInfoDTO>();
/* 288 */     for (int i = 0; i < kb01Lst.size(); i++) {
/* 289 */       HospitalInfoDTO hdto = new HospitalInfoDTO();
/* 290 */       hdto.setAaz107(((Kb01)kb01Lst.get(i)).getAaz107());
/* 291 */       hdto.setAkb020(((Kb01)kb01Lst.get(i)).getAkb020());
/* 292 */       hdto.setAae044(((Kb01)kb01Lst.get(i)).getAae044());
/* 293 */       hdto.setAka101(((Kb01)kb01Lst.get(i)).getAka101());
/* 294 */       hdto.setAkb022(((Kb01)kb01Lst.get(i)).getAkb022());
/* 295 */       hdto.setAae100(((Kb01)kb01Lst.get(i)).getAae100());
/* 296 */       dtoLst.add(hdto);
/*     */     } 
/* 298 */     return dtoLst;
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
/*     */   public HospitalInfoDTO getHospitalInfoByAkb020(String akb020) throws AppException {
/* 311 */     HBSession sess = HBUtil.getHBSession();
/* 312 */     List<Kb01> kb01List = sess.createQuery("from Kb01 a where a.akb020=:akb020").setString("akb020", akb020).list();
/* 313 */     if (kb01List.size() <= 0) {
/* 314 */       throw new AppException("鍖婚櫌缂栫爜涓嶅瓨鍦?);
/*     */     }
/* 316 */     HospitalInfoDTO dto = new HospitalInfoDTO();
/* 317 */     Kb01 kb01 = kb01List.get(0);
/* 318 */     CopyIgnoreProperty.copy(kb01, dto);
/* 319 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\search\HospitalInfoSearchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
