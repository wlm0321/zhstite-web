/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetdeclarePersonVerifyDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAPPLYAUDIT;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class NetdeclarePersonVerifyBS
/*     */   extends BSSupport {
/*     */   public List getApplyInfo(String type) throws AppException {
/*  23 */     HBSession sess = HBUtil.getHBSession();
/*  24 */     StringBuffer buff = new StringBuffer(
/*  25 */         "select a.id,a.aac001,b.eac001,b.aac003,b.aae135,a.aaz289,to_char(a.aae036,'yyyy-mm-dd hh24:mi:ss') as aae036,decode(a.type,'1','鍙備繚','3','鍋滀繚') type from NETAPPLY a,Ac01 b where a.aac001=b.aac001 and type='" + type + "' and not exists (select 1 from NETAPPLYAUDIT b where b.id=a.id)");
/*  26 */     buff.append(" order by aae036");
/*  27 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  28 */     List list = sQLQuery.list();
/*  29 */     if (list.size() <= 0) {
/*  30 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/*  32 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<NetdeclarePersonVerifyDTO> checkMSG(String data) throws AppException {
/*  37 */     JSONArray list = JSONArray.fromObject(data);
/*  38 */     List<NetdeclarePersonVerifyDTO> rtList = new ArrayList<NetdeclarePersonVerifyDTO>();
/*  39 */     boolean bool = false;
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  42 */     if (list != null && !list.isEmpty()) {
/*  43 */       for (int i = 0; i < list.size(); i++) {
/*  44 */         JSONObject jObj = list.getJSONObject(i);
/*  45 */         Long aac001 = null;
/*  46 */         String aaz001 = null;
/*  47 */         String aae135 = null;
/*  48 */         NetdeclarePersonVerifyDTO dto = new NetdeclarePersonVerifyDTO();
/*  49 */         dto.setCheck(jObj.getBoolean("check"));
/*  50 */         dto.setAac001(jObj.getString("aac001"));
/*  51 */         dto.setEac001(jObj.getString("eac001"));
/*  52 */         dto.setAac003(jObj.getString("aac003"));
/*  53 */         dto.setAae135(jObj.getString("aae135"));
/*  54 */         dto.setAae036(jObj.getString("aae036"));
/*  55 */         dto.setAaz289(jObj.getString("aaz289"));
/*  56 */         dto.setType(jObj.getString("type"));
/*     */         
/*  58 */         bool = jObj.getBoolean("check");
/*  59 */         if (bool) {
/*     */           
/*  61 */           if (dto.getType().equals("鍙備繚")) {
/*  62 */             Query query = sess.createQuery("select a from Ac20 a where a.aac001=:aac001 and a.aac031='1' and a.aae140 in ('10','11','20','30','40','50')").setLong("aac001", Long.valueOf(dto.getAac001()).longValue());
/*  63 */             List<Ac20> list_ac20 = query.list();
/*  64 */             if (list_ac20.size() > 0) {
/*  65 */               dto.setMsg("宸叉湁姝ｅ父鍙備繚淇℃伅锛?);
/*  66 */               dto.setCheck(false);
/*  67 */               dto.setFlag("1");
/*     */             } else {
/*  69 */               dto.setMsg("");
/*  70 */               dto.setCheck(true);
/*  71 */               dto.setFlag("0");
/*     */             } 
/*     */           } 
/*     */ 
/*     */           
/*  76 */           if (dto.getType().equals("鍋滀繚")) {
/*  77 */             Query query = sess.createQuery("select a from Ac20 a,Ab01 b where a.aac001=:aac001 and a.aac031='1' and a.aae140 in ('10','11','20') and a.aaz001=b.aaz001 and b.eab014='8'").setLong("aac001", Long.valueOf(dto.getAac001()).longValue());
/*  78 */             List<Ac20> list_ac20 = query.list();
/*  79 */             if (list_ac20.size() > 0) {
/*  80 */               dto.setMsg("娌℃湁姝ｅ父鍙備繚淇℃伅锛?);
/*  81 */               dto.setCheck(false);
/*  82 */               dto.setFlag("1");
/*     */             } else {
/*  84 */               dto.setMsg("瀹℃煡閫氳繃锛?);
/*  85 */               dto.setCheck(true);
/*  86 */               dto.setFlag("0");
/*     */             } 
/*     */           } 
/*     */         } 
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
/* 100 */         rtList.add(dto);
/*     */       } 
/*     */     }
/* 103 */     return rtList;
/*     */   }
/*     */   
/*     */   public void save(NetdeclarePersonVerifyDTO savedto) throws AppException {
/* 107 */     JSONArray list = JSONArray.fromObject(savedto.getGridData());
/* 108 */     boolean bool = false;
/* 109 */     HBSession sess = HBUtil.getHBSession();
/* 110 */     Long aae002 = (new SysCal()).getOpym();
/* 111 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     
/* 113 */     if (list != null && !list.isEmpty()) {
/* 114 */       for (int i = 0; i < list.size(); i++) {
/* 115 */         JSONObject jObj = list.getJSONObject(i);
/* 116 */         NetdeclarePersonVerifyDTO dto = new NetdeclarePersonVerifyDTO();
/* 117 */         dto.setCheck(jObj.getBoolean("check"));
/* 118 */         dto.setAac001(jObj.getString("aac001"));
/* 119 */         Long aac001 = Long.valueOf(dto.getAac001());
/* 120 */         dto.setType(jObj.getString("type"));
/* 121 */         dto.setAaz289(jObj.getString("aaz289"));
/* 122 */         dto.setId(jObj.getString("id"));
/* 123 */         bool = jObj.getBoolean("check");
/* 124 */         if (bool) {
/*     */           
/* 126 */           if (dto.getType().equals("1")) {
/* 127 */             Query query = sess.createQuery("select a from Ac20 a where a.aac001=:aac001 and a.aac031='1' and a.aae140 in ('10','11','20','30','40','50')");
/* 128 */             List<Ac20> list_ac20 = query.list();
/* 129 */             if (list_ac20.size() > 0) {
/* 130 */               throw new AppException("宸叉湁鍙備繚璁板綍");
/*     */             }
/* 132 */             query = sess.createQuery("select a from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140 in ('10')");
/* 133 */             Long aaz159_10 = ((Ac02)query.list().get(0)).getAaz159();
/* 134 */             Ac20 ac20_10 = new Ac20();
/* 135 */             ac20_10.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 136 */             ac20_10.setAaz308(Long.valueOf(0L));
/* 137 */             ac20_10.setAaz159(aaz159_10);
/* 138 */             ac20_10.setAaa027("330400");
/* 139 */             ac20_10.setAaz001(Long.valueOf(1169L));
/* 140 */             ac20_10.setAac001(aac001);
/* 141 */             ac20_10.setAae140("10");
/* 142 */             ac20_10.setEzd001("00");
/* 143 */             ac20_10.setAac031("1");
/* 144 */             ac20_10.setAac013("");
/* 145 */             ac20_10.setAaz289(Long.valueOf(dto.getAaz289()));
/* 146 */             ac20_10.setAab033("2");
/* 147 */             ac20_10.setAae002(aae002);
/* 148 */             ac20_10.setAae011(aae011);
/* 149 */             ac20_10.setAae036(HBUtil.getSysdate());
/* 150 */             sess.save(ac20_10);
/*     */             
/* 152 */             query = sess.createQuery("select a from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140 in ('20')");
/* 153 */             Long aaz159_20 = ((Ac02)query.list().get(0)).getAaz159();
/* 154 */             Ac20 ac20_20 = new Ac20();
/* 155 */             ac20_20.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 156 */             ac20_20.setAaz308(Long.valueOf(0L));
/* 157 */             ac20_20.setAaz159(aaz159_20);
/* 158 */             ac20_20.setAaa027("330400");
/* 159 */             ac20_20.setAaz001(Long.valueOf(1169L));
/* 160 */             ac20_20.setAac001(aac001);
/* 161 */             ac20_20.setAae140("20");
/* 162 */             ac20_20.setEzd001("24");
/* 163 */             ac20_20.setAac031("1");
/* 164 */             ac20_20.setAac013("");
/* 165 */             ac20_20.setAaz289(Long.valueOf(2001L));
/* 166 */             ac20_20.setAab033("2");
/* 167 */             ac20_20.setAae002(aae002);
/* 168 */             ac20_20.setAae011(aae011);
/* 169 */             ac20_20.setAae036(HBUtil.getSysdate());
/* 170 */             sess.save(ac20_20);
/*     */             
/* 172 */             query = sess.createQuery("select a from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140 in ('21')");
/* 173 */             Long aaz159_21 = ((Ac02)query.list().get(0)).getAaz159();
/* 174 */             Ac20 ac20_21 = new Ac20();
/* 175 */             ac20_21.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 176 */             ac20_21.setAaz308(Long.valueOf(0L));
/* 177 */             ac20_21.setAaz159(aaz159_21);
/* 178 */             ac20_21.setAaa027("330400");
/* 179 */             ac20_21.setAaz001(Long.valueOf(1169L));
/* 180 */             ac20_21.setAac001(aac001);
/* 181 */             ac20_21.setAae140("21");
/* 182 */             ac20_21.setEzd001("24");
/* 183 */             ac20_21.setAac031("1");
/* 184 */             ac20_21.setAac013("");
/* 185 */             ac20_21.setAaz289(Long.valueOf(2101L));
/* 186 */             ac20_21.setAab033("2");
/* 187 */             ac20_21.setAae002(aae002);
/* 188 */             ac20_21.setAae011(aae011);
/* 189 */             ac20_21.setAae036(HBUtil.getSysdate());
/* 190 */             sess.save(ac20_21);
/*     */             
/* 192 */             NETAPPLYAUDIT audit = new NETAPPLYAUDIT();
/* 193 */             audit.setId(Long.valueOf(dto.getId()));
/* 194 */             audit.setAac001(aac001);
/* 195 */             audit.setAaz289(Long.valueOf(dto.getAaz289()));
/* 196 */             audit.setType("1");
/* 197 */             audit.setAae011(aae011);
/* 198 */             audit.setAae015(HBUtil.getSysdate());
/* 199 */             audit.setAae016("1");
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 204 */           if (dto.getType().equals("3")) {
/* 205 */             Query query = sess.createQuery("select a from Ac20 a,Ab01 b where a.aac001=:aac001 and a.aac031='1' and a.aae140 in ('10','11','20') and a.aaz001=b.aaz001 and b.eab014='8'");
/* 206 */             List<Ac20> list_ac20 = query.list();
/* 207 */             if (list_ac20.size() > 0) {
/* 208 */               throw new AppException("娌℃湁鍙備繚璁板綍");
/*     */             }
/* 210 */             for (Ac20 ac20 : list_ac20) {
/*     */               
/* 212 */               ac20.setAac031("3");
/* 213 */               ac20.setAae036(HBUtil.getSysdate());
/* 214 */               ac20.setAae011(aae011);
/* 215 */               ac20.setAae002(aae002);
/* 216 */               sess.update(ac20);
/* 217 */               Long aaz289 = Long.valueOf(0L);
/* 218 */               if (ac20.getAae140().equals("10")) {
/* 219 */                 aaz289 = ac20.getAaz289();
/*     */               }
/*     */               
/* 222 */               NETAPPLYAUDIT audit = new NETAPPLYAUDIT();
/* 223 */               audit.setId(Long.valueOf(dto.getId()));
/* 224 */               audit.setAac001(aac001);
/* 225 */               audit.setAaz289(aaz289);
/* 226 */               audit.setType("3");
/* 227 */               audit.setAae011(aae011);
/* 228 */               audit.setAae015(HBUtil.getSysdate());
/* 229 */               audit.setAae016("1");
/*     */             } 
/*     */           } 
/*     */         } 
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
/*     */   public void saveFail(NetdeclarePersonVerifyDTO savedto) throws AppException {
/* 248 */     JSONArray list = JSONArray.fromObject(savedto.getGridData());
/* 249 */     boolean bool = false;
/* 250 */     HBSession sess = HBUtil.getHBSession();
/* 251 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 252 */     if (list != null && !list.isEmpty())
/* 253 */       for (int i = 0; i < list.size(); i++) {
/* 254 */         JSONObject jObj = list.getJSONObject(i);
/* 255 */         NetdeclarePersonVerifyDTO dto = new NetdeclarePersonVerifyDTO();
/* 256 */         dto.setCheck(jObj.getBoolean("check"));
/* 257 */         dto.setAac001(jObj.getString("aac001"));
/* 258 */         Long aac001 = Long.valueOf(dto.getAac001());
/* 259 */         dto.setType(jObj.getString("type"));
/* 260 */         dto.setAaz289(jObj.getString("aaz289"));
/*     */         
/* 262 */         bool = jObj.getBoolean("check");
/* 263 */         if (bool) {
/* 264 */           NETAPPLYAUDIT audit = new NETAPPLYAUDIT();
/* 265 */           audit.setId(Long.valueOf(dto.getId()));
/* 266 */           audit.setAac001(aac001);
/*     */           
/* 268 */           audit.setType(dto.getType());
/* 269 */           audit.setAae011(aae011);
/* 270 */           audit.setAae015(HBUtil.getSysdate());
/* 271 */           audit.setAae016("1");
/*     */         } 
/*     */       }  
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetdeclarePersonVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
