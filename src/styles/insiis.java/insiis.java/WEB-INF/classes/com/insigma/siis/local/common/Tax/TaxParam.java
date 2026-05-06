/*     */ package WEB.com.insigma.siis.local.common.Tax;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.LinkTradedata;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.Iterator;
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
/*     */ public class TaxParam
/*     */ {
/*     */   private String linkid;
/*     */   
/*     */   public TaxParam() {
/*  29 */     HBSession session = HBUtil.getHBSession();
/*  30 */     this.linkid = session.createSQLQuery("select lpad(seq_linkid.nextval,12,'0') from dual").uniqueResult().toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUnitInfo(String aab030) throws AppException {
/*  41 */     StringBuffer buff = new StringBuffer(this.linkid);
/*  42 */     buff.append("|4259");
/*  43 */     buff.append("|00|000000000000000000|000000000|                              |");
/*  44 */     buff.append("330400||");
/*  45 */     buff.append(aab030);
/*  46 */     buff.append("|||||||");
/*  47 */     return buff.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUnitInfonew(String aab030) throws AppException {
/*  57 */     StringBuffer buff = new StringBuffer(this.linkid);
/*  58 */     buff.append("|4207");
/*  59 */     buff.append("~|~00~|~000000000000000000~|~0000000000~|~                              ~|~");
/*  60 */     buff.append("330400~|~~|~");
/*  61 */     buff.append(aab030);
/*  62 */     buff.append("~|~~|~~|~");
/*  63 */     buff.append(aab030);
/*  64 */     buff.append("~|~~|~~|~~|~~|~~|~");
/*  65 */     return buff.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUnitInfo() throws AppException {
/*  75 */     StringBuffer buff = new StringBuffer(this.linkid);
/*  76 */     buff.append("|4260");
/*  77 */     buff.append("|00|000000000000000000|000000000|                              |");
/*  78 */     buff.append("330400|||||||||");
/*  79 */     return buff.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUnitFoundCollect(String aab030) throws AppException {
/*  89 */     StringBuffer buff = new StringBuffer(this.linkid);
/*  90 */     buff.append("|4251");
/*  91 */     buff.append("|00|000000000000000000|000000000|                              |");
/*  92 */     buff.append("330400||");
/*  93 */     buff.append(aab030);
/*  94 */     buff.append("|||||||");
/*  95 */     return buff.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUnitSingleFL(String aab030) throws AppException {
/* 105 */     StringBuffer buff = new StringBuffer(this.linkid);
/* 106 */     buff.append("|4253");
/* 107 */     buff.append("|00|000000000000000000|000000000|                              |");
/* 108 */     buff.append("330400||");
/* 109 */     buff.append(aab030);
/* 110 */     buff.append("|||||||");
/* 111 */     return buff.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUnitAllFL() throws AppException {
/* 121 */     StringBuffer buff = new StringBuffer(this.linkid);
/* 122 */     buff.append("|4252");
/* 123 */     buff.append("|00|000000000000000000|000000000|                              |");
/* 124 */     buff.append("330400|||||||||");
/* 125 */     return buff.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPerson(Long aac001) throws AppException {
/* 136 */     HBSession session = HBUtil.getHBSession();
/* 137 */     long i = 0L;
/* 138 */     String aae135 = "";
/* 139 */     String aac003 = "";
/* 140 */     String aae006 = "";
/* 141 */     String aac007 = "";
/* 142 */     String eac101 = "";
/* 143 */     String eac151 = "";
/* 144 */     StringBuffer buff = new StringBuffer(this.linkid);
/* 145 */     buff.append("|4261");
/* 146 */     buff.append("|00|000000000000000000|000000000|                              |");
/* 147 */     buff.append("330400|");
/* 148 */     buff.append("1");
/* 149 */     buff.append("|");
/* 150 */     SQLQuery query = session.createSQLQuery("Select a.aae135,a.aac003,a.aae006,a.aac007,a.eac101,b.eac151 From  (Select a.aac001,a.aae135,a.aac003,a.aae006,a.aac007,a.eac101 From ac01 a  Where a.aac001 = :aac001) a,(Select a.aac001,a.aac156 eac151 From ac10 a  Where a.aac001 = :aac001 And a.aac155 = 'EAC151') b Where a.aac001 = b.aac001(+)");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 155 */     query.setLong("aac001", aac001.longValue());
/* 156 */     Iterator<Object[]> ite = query.list().iterator();
/* 157 */     if (!ite.hasNext())
/* 158 */       throw new AppException("鎵句笉鍒颁汉鍛樼殑鍩烘湰淇℃伅"); 
/* 159 */     Object[] obj = ite.next();
/* 160 */     if (obj[0] != null)
/* 161 */       aae135 = obj[0].toString(); 
/* 162 */     if (obj[1] != null)
/* 163 */       aac003 = obj[1].toString(); 
/* 164 */     if (obj[2] != null)
/* 165 */       aae006 = obj[2].toString(); 
/* 166 */     if (obj[3] != null)
/* 167 */       aac007 = obj[3].toString(); 
/* 168 */     if (obj[4] != null)
/* 169 */       eac101 = obj[4].toString(); 
/* 170 */     if (obj[5] != null) {
/* 171 */       eac151 = obj[5].toString();
/*     */     } else {
/* 173 */       eac151 = HBUtil.getSequence("SQ_EAC151");
/*     */     } 
/* 175 */     buff.append(String.valueOf(aae135) + "|" + aac003 + "|" + aae006 + "|" + aac007 + "|" + eac101 + "|" + "|" + eac151 + "|" + "|");
/* 176 */     query = session.createSQLQuery("Select Distinct a.jjlxbm,Min(a.CBSJ) CBSJ,a.ZZRQ,a.sl,a.sjlx,a.jsbj From  (Select Decode(aae140, '10','2940502', '11','2940502', '20','2830104', '21','2830104') JJLXBM, rpad(to_char(aae030),8,'01') CBSJ,'' ZZRQ, Decode(Aae140, '10',0.1, '11',0.1, '20',1,'21',1,0) SL, '1' sjlx,'1' jsbj From ac20 Where aac001 =:aac001 And aac031 = '1' Union All  Select Decode(Aae140,'10', '2940503', '11','2940503', '20', '2830104','21', '2830104') JJLXBM, rpad(to_char(aae030),8,'01') CBSJ,'' ZZRQ, Decode(Aae140, '10', 0.08,'11', 0.08, '20',1, '21',1,0) SL, '1' sjlx,'1' jsbj From ac20 Where aac001 =:aac001 And aac031 = '1') a  Where a.jjlxbm Is Not Null And a.sl<>0  Group By  a.jjlxbm,a.ZZRQ,a.sl,a.sjlx,a.jsbj");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 184 */     query.setLong("aac001", aac001.longValue());
/* 185 */     ite = query.list().iterator();
/* 186 */     obj = (Object[])null;
/* 187 */     while (ite.hasNext()) {
/* 188 */       i++;
/* 189 */       LinkTradedata dto = new LinkTradedata();
/* 190 */       obj = ite.next();
/* 191 */       dto.setId(Long.valueOf(HBUtil.getSequence("Seq_Tradedataid")));
/* 192 */       dto.setLinkid(Long.valueOf(this.linkid));
/* 193 */       dto.setRowsno(Long.valueOf(i));
/* 194 */       dto.setTradetype("0");
/* 195 */       dto.setDoflag("0");
/* 196 */       if (obj[2] == null)
/* 197 */         obj[2] = ""; 
/* 198 */       String msg = obj[0] + "|" + obj[1] + "|" + obj[2] + "|" + obj[3] + "|" + obj[4] + "|" + obj[5] + "|";
/* 199 */       dto.setTextmsg(msg);
/* 200 */       session.save(dto);
/*     */     } 
/* 202 */     session.flush();
/* 203 */     return buff.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUnitReg(Long aaz001, String sfzyzy) throws AppException {
/* 214 */     HBSession session = HBUtil.getHBSession();
/* 215 */     long i = 0L;
/* 216 */     StringBuffer buff = new StringBuffer(this.linkid);
/* 217 */     buff.append("|4261");
/* 218 */     buff.append("|00|000000000000000000|000000000|                              |");
/* 219 */     buff.append("330400|");
/* 220 */     buff.append(sfzyzy);
/* 221 */     buff.append("|");
/* 222 */     if ("0".equals(sfzyzy)) {
/* 223 */       Ab01 ab01 = (Ab01)session.get(Ab01.class, aaz001);
/* 224 */       Ae10 ae10 = (Ae10)session.get(Ae10.class, aaz001);
/* 225 */       String eac101 = "";
/* 226 */       if (ae10.getEac101() != null) {
/* 227 */         ae10.setEac101(ae10.getEac101().replaceAll("锛?, ","));
/* 228 */         String[] a = ae10.getEac101().split(",");
/* 229 */         if (a != null && a.length > 0) {
/* 230 */           eac101 = a[0];
/*     */         }
/*     */       } 
/* 233 */       buff.append(String.valueOf(ab01.getAab030()) + "|" + ae10.getAab004() + "|" + ae10.getAae006() + "|");
/* 234 */       buff.append(String.valueOf(ae10.getAae007()) + "|" + eac101 + "||" + ab01.getAab030() + "|" + ab01.getAab030());
/* 235 */       SQLQuery query = session.createSQLQuery("Select distinct g.jjxlbm,g.cbsj,'' ,g.sl,g.sjlx,g.jsbj From (Select c.dwxl jjxlbm,min(rpad(to_char(a.aab050),8,'01')) cbsj,'' zzrq,c.dwsl sl,'0' sjlx,'1' jsbj From ab02 a,tax_ref c  Where  a.aae140 = c.aae140 And a.ezd001 = c.ezd001  And a.aab051 = '1' And c.dwsl<>0 and a.ezd001<>'29' And a.aaz001 = :aaz001 Group By c.dwxl,c.dwsl,c.grsl Union All Select c.grxl jjxlbm,min(rpad(to_char(a.aab050),8,'01')) cbsj,'' zzrq,c.grsl sl,'0' sjlx,'1' jsbj From ab02 a,tax_ref c Where a.aae140 = c.aae140 and a.ezd001<>'29' And a.ezd001 = c.ezd001  And a.aab051 = '1' And c.grsl<>0 And a.aaz001 = :aaz001 Group By c.grxl,c.dwsl,c.grsl)  g");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 240 */       query.setLong("aaz001", aaz001.longValue());
/* 241 */       Iterator<Object[]> ite = query.list().iterator();
/* 242 */       while (ite.hasNext()) {
/* 243 */         i++;
/* 244 */         LinkTradedata dto = new LinkTradedata();
/* 245 */         Object[] obj = ite.next();
/* 246 */         dto.setId(Long.valueOf(HBUtil.getSequence("Seq_Tradedataid")));
/* 247 */         dto.setLinkid(Long.valueOf(this.linkid));
/* 248 */         dto.setRowsno(Long.valueOf(i));
/* 249 */         dto.setTradetype("0");
/* 250 */         dto.setDoflag("0");
/* 251 */         if (obj[2] == null)
/* 252 */           obj[2] = ""; 
/* 253 */         String msg = obj[0] + "|" + obj[1] + "|" + obj[2] + "|" + obj[3] + "|" + obj[4] + "|" + obj[5] + "|";
/* 254 */         dto.setTextmsg(msg);
/* 255 */         session.save(dto);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 260 */       query = session.createSQLQuery("Select distinct g.jjxlbm,g.cbsj,'' ,g.sl,g.sjlx,g.jsbj  From (Select decode(a.aaz289,2006,'2831000',2007,'2831001',2102,'2831002') jjxlbm,min(rpad(to_char(a.aae030),8,'01')) cbsj,'' zzrq,decode(a.aaz289,2006,0.015,2007,0.03,2102,1) sl,'0' sjlx,'1' jsbj  From ac20 a Where  a.ezd001 = '29'  And a.aaz001 = :aaz001 Group By a.aaz289)  g");
/*     */ 
/*     */       
/* 263 */       query.setLong("aaz001", aaz001.longValue());
/* 264 */       ite = query.list().iterator();
/* 265 */       while (ite.hasNext()) {
/* 266 */         i++;
/* 267 */         LinkTradedata dto = new LinkTradedata();
/* 268 */         Object[] obj = ite.next();
/* 269 */         dto.setId(Long.valueOf(HBUtil.getSequence("Seq_Tradedataid")));
/* 270 */         dto.setLinkid(Long.valueOf(this.linkid));
/* 271 */         dto.setRowsno(Long.valueOf(i));
/* 272 */         dto.setTradetype("0");
/* 273 */         dto.setDoflag("0");
/*     */         
/* 275 */         if (obj[0] != null && obj[0] != "") {
/* 276 */           if (obj[2] == null)
/* 277 */             obj[2] = ""; 
/* 278 */           String msg = obj[0] + "|" + obj[1] + "|" + obj[2] + "|" + obj[3] + "|" + obj[4] + "|" + obj[5] + "|";
/* 279 */           dto.setTextmsg(msg);
/* 280 */           session.save(dto);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 286 */     session.flush();
/* 287 */     return buff.toString();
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
/*     */   public void getUnitRegs(Long aaz001, Long aaz002, String sfzyzy) throws AppException {
/* 302 */     HBSession session = HBUtil.getHBSession();
/*     */     try {
/* 304 */       CallableStatement proc = session.connection().prepareCall(
/* 305 */           "{call Personcalculate.p_Taxgetunitreg(?,?,?,?,?)}");
/* 306 */       proc.setLong(1, aaz001.longValue());
/* 307 */       proc.setLong(2, aaz002.longValue());
/* 308 */       proc.setString(3, sfzyzy);
/* 309 */       proc.registerOutParameter(4, 4);
/* 310 */       proc.registerOutParameter(5, 12);
/* 311 */       proc.execute();
/* 312 */       int return_ret = proc.getInt(4);
/* 313 */       String return_msg = proc.getString(5);
/* 314 */       proc.close();
/* 315 */       if (return_ret == -1) {
/* 316 */         throw new AppException(return_msg);
/*     */       }
/* 318 */     } catch (Exception e) {
/* 319 */       throw new AppException("璋冪敤鍦扮◣浜ゆ槗鍑洪敊", e);
/*     */     } 
/* 321 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getLinkid() {
/* 327 */     return this.linkid;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\Tax\TaxParam.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
