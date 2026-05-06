/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac04;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetPaymentWageVerifyDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.Ac20DataDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class NetPaymentWageVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List getPaymentWageInfo(String aac001, String aab001, String cae005) throws AppException {
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     StringBuffer buff = new StringBuffer(
/*  45 */         "SELECT a.cae001,b.cae003,to_char(b.cae005,'yyyy-mm-dd') cae005,e.aab004,c.eac001,c.aac001,a.aab001 aaz001,c.aac003,c.aae135,a.aae001,a.aac039,d.aab001 FROM netrep_jxv6.net_ac04@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 AND a.aac001=c.aac001 and b.cae002 in ('46') and b.cae006='2' and b.cae004='1' and d.aaz001=a.aab001 and d.aaz001=e.aaz001 ");
/*     */ 
/*     */     
/*  48 */     if (aac001 != null && !"".equalsIgnoreCase(aac001)) {
/*  49 */       buff.append(" and a.aac001='" + aac001 + "'");
/*     */     }
/*  51 */     if (aab001 != null && !"".equalsIgnoreCase(aab001)) {
/*  52 */       buff.append(" and a.aab001='" + aab001 + "'");
/*     */     }
/*  54 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  55 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  57 */     buff.append("  And Rownum<=500 ");
/*  58 */     buff.append(" order by cae005");
/*  59 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  60 */     List list = sQLQuery.list();
/*  61 */     if (list.size() <= 0) {
/*  62 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  64 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     StringBuffer buff = new StringBuffer(
/*  71 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.eab009,d.aab301 FROM netrep_jxv6.net_ac04@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='46' AND b.cae006='2' and b.cae004='1'  and c.aaz001=a.aab001 and d.aaz001=c.aaz001 and a.aae001>2011");
/*     */ 
/*     */ 
/*     */     
/*  75 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  76 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*  78 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  79 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  81 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  82 */     List list = sQLQuery.list();
/*  83 */     return list;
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
/*     */   public void save(NetPaymentWageVerifyDTO dto) throws AppException {
/* 134 */     HBSession sess = HBUtil.getHBSession();
/* 135 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 136 */     PersonnelInsuranceBS personbs = new PersonnelInsuranceBS();
/* 137 */     Long aaz308 = null;
/* 138 */     SysCal syscal = new SysCal();
/* 139 */     Long aae035 = syscal.getOpym();
/* 140 */     Query query_ac20 = sess
/* 141 */       .createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001  and a.aae140='10'  order by a.aae140 asc");
/* 142 */     query_ac20.setLong("aac001", dto.getAac001().longValue());
/* 143 */     query_ac20.setLong("aaz001", dto.getAaz001().longValue());
/* 144 */     List<Ac20> ac20Lst = query_ac20.list();
/*     */     
/* 146 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 147 */     List<Ac20DataDTO> list = new ArrayList<Ac20DataDTO>();
/* 148 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/*     */       
/* 150 */       Ac20DataDTO dto2 = new Ac20DataDTO();
/* 151 */       dto2.setAae140("10");
/* 152 */       CollectRuleDTO ruledto = bs.getAic020ByPayBaseControl(Long.valueOf(1001L), aae035);
/* 153 */       dto2.setAae180_lower(ruledto.getAae180_lower());
/* 154 */       dto2.setAae180_upper(ruledto.getAae180_upper());
/* 155 */       list.add(dto2);
/*     */     } else {
/* 157 */       for (int j = 0; j < ac20Lst.size(); j++) {
/* 158 */         if (!((Ac20)ac20Lst.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 159 */           Ac20DataDTO dto2 = new Ac20DataDTO();
/* 160 */           CopyIgnoreProperty.copy(ac20Lst.get(j), dto2);
/*     */ 
/*     */           
/* 163 */           CollectRuleDTO ruledto = bs.getAic020ByPayBaseControl(dto2.getAaz289(), aae035);
/* 164 */           dto2.setAae180_lower(ruledto.getAae180_lower());
/* 165 */           dto2.setAae180_upper(ruledto.getAae180_upper());
/* 166 */           list.add(dto2);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 172 */     if (list == null || list.isEmpty()) {
/* 173 */       throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍙備繚淇℃伅!");
/*     */     }
/* 175 */     for (int i = 0; i < list.size(); i++) {
/* 176 */       eventDto.setAaz002(dto.getAaz002());
/* 177 */       eventDto.setAaz309("AC04");
/* 178 */       Ac04 ac04 = new Ac04();
/*     */       try {
/* 180 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 181 */       } catch (Exception e) {
/* 182 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */       } 
/* 184 */       ac04.setAaz308(aaz308);
/* 185 */       CopyEventBeanExtends.copy(dto, ac04);
/* 186 */       CopyEventBeanExtends.copy(list.get(i), ac04);
/* 187 */       Double aic020 = null;
/* 188 */       aic020 = dto.getAic020();
/* 189 */       String aic020_str = String.valueOf(aic020);
/* 190 */       Double aae180_lower = ((Ac20DataDTO)list.get(i)).getAae180_lower();
/* 191 */       Double aae180_upper = ((Ac20DataDTO)list.get(i)).getAae180_upper();
/* 192 */       String lower = String.valueOf(aae180_lower);
/* 193 */       String upper = String.valueOf(aae180_upper);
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
/* 209 */       ac04.setAac040(Double.valueOf(0.0D));
/* 210 */       Long aae012 = Long.valueOf(dto.getCae0005().trim().replace("-", "").substring(0, 6));
/* 211 */       ac04.setAae012(aae012);
/* 212 */       ac04.setAic020(aic020);
/* 213 */       ac04.setEac108("1");
/* 214 */       sess.save(ac04);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void save2(NetPaymentWageVerifyDTO dto) throws AppException {
/* 220 */     HBSession sess = HBUtil.getHBSession();
/* 221 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 222 */     Long aaz308 = null;
/* 223 */     eventDto.setAaz002(dto.getAaz002());
/* 224 */     eventDto.setAaz309("AC04");
/*     */ 
/*     */     
/* 227 */     Query queryAc04 = sess.createQuery("from Ac04 where eac108!='2' and aac001=:aac001");
/* 228 */     queryAc04.setLong("aac001", dto.getAac001().longValue());
/* 229 */     List<Ac04> ac04List = queryAc04.list();
/* 230 */     if (ac04List.size() > 0) {
/* 231 */       for (int i = 0; i < ac04List.size(); i++) {
/* 232 */         sess.delete(ac04List.get(i));
/*     */       }
/*     */     }
/*     */     
/* 236 */     Ac04 ac04 = new Ac04();
/*     */     try {
/* 238 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 239 */     } catch (Exception e) {
/* 240 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */     } 
/* 242 */     ac04.setAaz308(aaz308);
/* 243 */     CopyEventBeanExtends.copy(dto, ac04);
/* 244 */     ac04.setAac040(Double.valueOf(0.0D));
/* 245 */     Long aae012 = Long.valueOf(dto.getCae0005().trim().replace("-", "").substring(0, 6));
/* 246 */     ac04.setAae012(aae012);
/* 247 */     ac04.setAic020(dto.getAic020());
/* 248 */     ac04.setEac108("1");
/* 249 */     ac04.setAae140("10");
/* 250 */     sess.save(ac04);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz308) throws AppException {
/* 257 */     SysCal syscal = new SysCal();
/* 258 */     Long aae002 = syscal.getOpym();
/* 259 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 260 */     HBSession session = HBUtil.getHBSession();
/* 261 */     CallableStatement proc = null;
/* 262 */     String msg = "";
/*     */     try {
/* 264 */       proc = session
/* 265 */         .connection()
/* 266 */         .prepareCall(
/* 267 */           "{ call SBP_FUNDCOLLECT.p_Contrbaseadj(?,?,?,?,?,?)}");
/* 268 */       proc.setLong(1, aaz308.longValue());
/* 269 */       proc.setLong(2, aae002.longValue());
/* 270 */       proc.setString(3, "A40007");
/* 271 */       proc.setString(4, name);
/* 272 */       proc.registerOutParameter(5, 4);
/* 273 */       proc.registerOutParameter(6, 12);
/* 274 */       proc.execute();
/* 275 */       Integer ret = Integer.valueOf(proc.getInt(5));
/* 276 */       msg = proc.getString(6);
/* 277 */       if (ret.intValue() == -1) {
/* 278 */         throw new AppException(msg);
/*     */       }
/* 280 */       session.flush();
/* 281 */     } catch (Exception e) {
/* 282 */       throw new AppException(msg, e);
/*     */     } finally {
/*     */       try {
/* 285 */         if (proc != null)
/* 286 */           proc.close(); 
/* 287 */       } catch (SQLException ex) {
/* 288 */         throw new AppException("", ex);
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
/*     */   public void saveFail(NetPaymentWageVerifyDTO dto) throws AppException {
/* 331 */     HBSession sess = HBUtil.getHBSession();
/* 332 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 333 */     for (int i = 0; i < jList.size(); i++) {
/* 334 */       JSONObject jObj = jList.getJSONObject(i);
/* 335 */       boolean checked = jObj.getBoolean("check");
/* 336 */       if (checked) {
/* 337 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 338 */         String cae009 = jObj.getString("cae009");
/* 339 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 340 */         net.setCAE006("6");
/* 341 */         net.setCAE009(cae009);
/* 342 */         sess.update(net);
/* 343 */         NETAE11 ae11 = new NETAE11();
/* 344 */         String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 345 */         ae11.setCae001(cae001);
/* 346 */         ae11.setCae006("6");
/* 347 */         ae11.setCae007(name);
/* 348 */         ae11.setCae008(HBUtil.getSysdate());
/* 349 */         ae11.setCae009(cae009);
/* 350 */         sess.save(ae11);
/* 351 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetPaymentWageVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
