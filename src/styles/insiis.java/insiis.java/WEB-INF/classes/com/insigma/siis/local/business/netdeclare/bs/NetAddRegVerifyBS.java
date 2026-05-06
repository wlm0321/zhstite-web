/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetAddRegDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclarePublicBS;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgNewBS;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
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
/*     */ public class NetAddRegVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List getAddRegInfo(String aac001, String cae005) throws AppException {
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     StringBuffer buff = new StringBuffer("SELECT a.cae001,a.cae003,to_char(a.cae005,'yyyy-mm-dd'),b.aac001,c.eac001,c.aae135,c.aac003,b.aab001,b.aae160,to_char(b.aae035,'yyyy-mm-dd'),b.aac039  FROM netrep_jxv6.net_ae10@SB_NET_LINK a ,netrep_jxv6.net_ac24@SB_NET_LINK b,ac01 c  WHERE a.cae001=b.cae001 AND a.cae006='2' AND a.cae004='1' AND b.aac001=c.aac001");
/*     */     
/*  44 */     if (aac001 != null && !"".equalsIgnoreCase(aac001)) {
/*  45 */       buff.append(" and a.aac001='" + aac001 + "'");
/*     */     }
/*  47 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  48 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  50 */     buff.append(" order by cae005");
/*  51 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  52 */     List list = sQLQuery.list();
/*  53 */     if (list.size() <= 0) {
/*  54 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  56 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/*  61 */     SQLQuery query = HBUtil.getHBSession().createSQLQuery("SELECT a.cae001 cae001, a.aae140 aae140,a.aaa042 aaa042,to_char(a.aac030,'yyyy-mm-dd') aac030,to_char(a.eaz037,'yyyy-mm-dd') eaz037,DECODE(a.azz001,'1','鏂板','鍑忓皯') azz001 FROM netrep_jxv6.net_ac22@SB_NET_LINK a WHERE a.cae001=:cae001");
/*     */     
/*  63 */     query.setLong("cae001", cae001.longValue());
/*  64 */     List<NetAc22> list = query.list();
/*  65 */     List<NetAc22> Ac22Lst = new ArrayList<NetAc22>();
/*  66 */     Iterator<NetAc22> it = list.iterator();
/*  67 */     while (it.hasNext()) {
/*  68 */       NetAc22 ac22 = new NetAc22();
/*  69 */       Object[] obj = (Object[])it.next();
/*  70 */       if (obj[0] != null) {
/*  71 */         ac22.setCAE001(Long.valueOf(obj[0].toString()));
/*     */       }
/*  73 */       if (obj[1] != null) {
/*  74 */         ac22.setAAE140(obj[1].toString());
/*     */       }
/*  76 */       if (obj[2] != null) {
/*  77 */         ac22.setAAA042(Long.valueOf(obj[2].toString()));
/*     */       }
/*  79 */       if (obj[3] != null) {
/*  80 */         ac22.setAAC030(obj[3].toString());
/*     */       }
/*  82 */       if (obj[4] != null) {
/*  83 */         ac22.setEAZ037(obj[4].toString());
/*     */       }
/*  85 */       if (obj[5] != null) {
/*  86 */         ac22.setAZZ001(obj[5].toString());
/*     */       }
/*     */       
/*  89 */       Ac22Lst.add(ac22);
/*     */     } 
/*  91 */     if (Ac22Lst.size() <= 0) {
/*  92 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  94 */     return Ac22Lst;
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
/*     */   public void save(NetAddRegDTO dto) throws AppException {
/* 107 */     HBSession sess = HBUtil.getHBSession();
/* 108 */     SysCal syscal = new SysCal();
/* 109 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 110 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 111 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 112 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 113 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 114 */     for (int i = 0; i < jList.size(); i++) {
/* 115 */       JSONObject jObj = jList.getJSONObject(i);
/* 116 */       boolean checked = jObj.getBoolean("check");
/* 117 */       if (checked) {
/* 118 */         BusinessEventDTO eventDto = new BusinessEventDTO();
/* 119 */         eventDto.setAaz002(dto.getAaz002());
/* 120 */         eventDto.setAaz309("AC21");
/* 121 */         Long aaz308 = null;
/*     */         try {
/* 123 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 124 */         } catch (Exception e) {
/* 125 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 127 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 128 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 129 */         Long aaz001 = Long.valueOf(jObj.getLong("aab001"));
/* 130 */         Double aic020 = Double.valueOf(jObj.getDouble("aac039"));
/* 131 */         String aae147 = jObj.getString("aae147");
/* 132 */         String cae006 = "5";
/* 133 */         ndpbs.updateNet_ae02(cae001, cae006);
/* 134 */         Ac21 ac21 = new Ac21();
/* 135 */         List<NetAc22> netList = getRegInfo(cae001);
/* 136 */         for (int j = 0; j < netList.size(); j++) {
/* 137 */           String ezd001 = null;
/* 138 */           String aae140 = null;
/* 139 */           aae140 = ((NetAc22)netList.get(j)).getAAE140();
/* 140 */           if (aae140.equals("缁熷笎涓€")) {
/* 141 */             aae140 = "20";
/* 142 */             ezd001 = "24";
/*     */           } 
/* 144 */           if (aae140.equals("缁熷笎浜?)) {
/* 145 */             aae140 = "20";
/* 146 */             ezd001 = "20";
/*     */           } 
/* 148 */           if (aae140.equals("鍗曠粺")) {
/* 149 */             aae140 = "20";
/* 150 */             ezd001 = "29";
/*     */           } 
/* 152 */           String aac0300 = ((NetAc22)netList.get(j)).getAAC030();
/* 153 */           String[] aae = aac0300.split("-");
/* 154 */           String aac030 = String.valueOf(aae[0]) + aae[1] + aae[2];
/* 155 */           List<Ac02> acLst = bs.findAc02(aac001, aae140);
/*     */           
/* 157 */           if (acLst.size() > 0) {
/* 158 */             ac21.setAac033(((Ac02)acLst.get(0)).getAac033());
/* 159 */             ac21.setAic001(((Ac02)acLst.get(0)).getAic001());
/*     */           } 
/* 161 */           Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 162 */           ac21.setAaz159(aaz159);
/* 163 */           ac21.setAaz308(aaz308);
/* 164 */           ac21.setAac001(aac001);
/* 165 */           ac21.setAae140(aae140);
/* 166 */           ac21.setAac050("01");
/*     */           
/* 168 */           ac21.setAae030(Long.valueOf(aac030));
/* 169 */           ac21.setAab050(Long.valueOf(aac030));
/* 170 */           ac21.setAae206(Long.valueOf(aac030.substring(0, 6)));
/* 171 */           ac21.setAae036(HBUtil.getSysdate());
/* 172 */           ac21.setAae011(name);
/* 173 */           sess.save(ac21);
/*     */ 
/*     */           
/* 176 */           eventDto.setAaz309("AC22");
/* 177 */           Long aaz308_ac22 = null;
/*     */           try {
/* 179 */             aaz308_ac22 = 
/* 180 */               BusinessLogBS.initializeBusEvent(eventDto);
/* 181 */           } catch (Exception e) {
/* 182 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 184 */           Ac22 ac22 = new Ac22();
/* 185 */           ac22.setAaz308(aaz308_ac22);
/* 186 */           ac22.setAaz159(aaz159);
/* 187 */           ac22.setAaz001(aaz001);
/* 188 */           ac22.setAac001(aac001);
/* 189 */           ac22.setAae140(aae140);
/* 190 */           ac22.setEzd001(ezd001);
/* 191 */           ac22.setAaz289(((NetAc22)netList.get(j)).getAAA042());
/* 192 */           ac22.setAab033("2");
/*     */           
/* 194 */           if (aae147 != null && aae147.equals("1") && ac22.getAae140().equals("10")) {
/* 195 */             ac22.setAae030(Long.valueOf(DateUtil.addMonths(Integer.parseInt(syscal.getOpym().toString()), -1)));
/*     */           } else {
/* 197 */             ac22.setAae030(syscal.getOpym());
/*     */           } 
/* 199 */           ac22.setAac050("01");
/* 200 */           if (aae140.substring(0, 1).equalsIgnoreCase("2")) {
/* 201 */             ac22.setAic020(upbs.getAic020ByPayBaseControl(((NetAc22)netList.get(j)).getAAA042(), syscal.getOpym()).getAae180_lower());
/*     */           } else {
/* 203 */             ac22.setAic020(aic020);
/*     */           } 
/* 205 */           ac22.setAaz157(
/* 206 */               Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 207 */           ac22.setAae036(HBUtil.getSysdate());
/* 208 */           ac22.setAae011(name);
/* 209 */           sess.save(ac22);
/*     */         } 
/*     */         
/* 212 */         YgDTO ydto = new YgDTO();
/* 213 */         ydto.setAaa121("A1601");
/* 214 */         ydto.setAac001(aac001.toString());
/* 215 */         ydto.setAaz001(aaz001.toString());
/* 216 */         ydto.setFunctionid("A1601");
/* 217 */         ydto.setSyncStatus("I");
/* 218 */         ydto.setSystemid("003");
/* 219 */         ydto.setFromdata("0");
/* 220 */         ydto.setEae024("0");
/* 221 */         ydto.setDataversion("2");
/* 222 */         YgNewBS ygnewbs = new YgNewBS();
/* 223 */         ygnewbs.save(ydto);
/*     */ 
/*     */         
/* 226 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 227 */         net.setCAE006("5");
/* 228 */         net.setCAE009("瀹℃牳閫氳繃锛?);
/* 229 */         sess.update(net);
/* 230 */         NETAE11 ae11 = new NETAE11();
/* 231 */         ae11.setCae001(cae001);
/* 232 */         ae11.setCae006("5");
/* 233 */         ae11.setCae007(name);
/* 234 */         ae11.setCae008(HBUtil.getSysdate());
/* 235 */         sess.save(ae11);
/* 236 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Long getAaz001ByAac001(Long aac001) throws AppException {
/* 243 */     HBSession sess = HBUtil.getHBSession();
/* 244 */     Query query = sess.createQuery("from Ac20 a where a.aac001 = '" + aac001 + "'");
/*     */     
/* 246 */     List<Ac20> list = query.list();
/* 247 */     if (list.size() <= 0) {
/* 248 */       throw new AppException("鍗曚綅缂栫爜鍑洪敊");
/*     */     }
/* 250 */     Ac20 ac20 = new Ac20();
/* 251 */     ac20 = list.get(0);
/* 252 */     Long aaz001 = ac20.getAaz001();
/* 253 */     return aaz001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetAddRegDTO dto) throws AppException {
/* 261 */     HBSession sess = HBUtil.getHBSession();
/* 262 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 263 */     for (int i = 0; i < jList.size(); i++) {
/* 264 */       JSONObject jObj = jList.getJSONObject(i);
/* 265 */       boolean checked = jObj.getBoolean("check");
/* 266 */       if (checked) {
/* 267 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 268 */         String cae009 = jObj.getString("cae009");
/* 269 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 270 */         net.setCAE006("6");
/* 271 */         net.setCAE009(cae009);
/* 272 */         sess.update(net);
/* 273 */         NETAE11 ae11 = new NETAE11();
/* 274 */         String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 275 */         ae11.setCae001(cae001);
/* 276 */         ae11.setCae006("6");
/* 277 */         ae11.setCae007(name);
/* 278 */         ae11.setCae008(HBUtil.getSysdate());
/* 279 */         ae11.setCae009(cae009);
/* 280 */         sess.save(ae11);
/* 281 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetAddRegVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
