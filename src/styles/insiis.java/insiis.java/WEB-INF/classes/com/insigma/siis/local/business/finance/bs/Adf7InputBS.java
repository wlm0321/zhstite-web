/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.finance.bs.Adf7InputDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Adf7InputBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(Adf7InputDTO dto) throws AppException {
/*  24 */     HBSession sess = HBUtil.getHBSession();
/*  25 */     JSONArray adf7List = JSONArray.fromObject(dto.getAdf7Data());
/*  26 */     for (int i = 0; i < adf7List.size(); i++) {
/*     */       
/*  28 */       JSONObject jObj = adf7List.getJSONObject(i);
/*  29 */       boolean checked = jObj.getBoolean("check");
/*  30 */       if (checked) {
/*     */         
/*  32 */         Adf7 adf7 = new Adf7();
/*  33 */         Adf7InputDTO adf7Dto = new Adf7InputDTO();
/*  34 */         if (jObj.containsKey("aab001")) {
/*     */           
/*  36 */           adf7Dto.setAab001(jObj.getString("aab001"));
/*     */         }
/*     */         else {
/*     */           
/*  40 */           throw new AppException("绗? + jObj.getString("num") + "鏉℃暟鎹紪鐮佷笉鑳戒负绌猴紒");
/*     */         } 
/*  42 */         if (jObj.containsKey("type"))
/*     */         {
/*  44 */           if (jObj.getString("type").equals("1") || jObj.getString("type").equals("2")) {
/*     */             
/*  46 */             adf7Dto.setType(jObj.getString("type"));
/*     */           }
/*     */           else {
/*     */             
/*  50 */             throw new AppException("绗? + jObj.getString("num") + "鏉℃暟鎹被鍨嬩笉姝ｇ‘锛?);
/*     */           } 
/*     */         }
/*  53 */         if (jObj.containsKey("money"))
/*     */         {
/*  55 */           adf7Dto.setMoney(jObj.getString("money"));
/*     */         }
/*  57 */         if (adf7Dto.getType().equals("1")) {
/*     */           
/*  59 */           SQLQuery query = sess.createSQLQuery("select a.aae008,a.aae010,a.aae009 from Kb01 a where a.akb020=" + jObj.getLong("aab001"));
/*  60 */           Object[] kb01 = (Object[])query.uniqueResult();
/*  61 */           if (kb01 != null)
/*     */           {
/*  63 */             adf7.setRecebanknodename(kb01[0].toString());
/*  64 */             adf7.setRecebankacc(kb01[1].toString());
/*  65 */             adf7.setReceaccname(kb01[2].toString());
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/*  70 */           SQLQuery query = sess.createSQLQuery("select a.aaa103 from aa10 a where a.aaa100='AAB301' and a.aaa102='" + jObj.getString("aab001") + "'");
/*     */ 
/*     */           
/*  73 */           Iterator<E> ite = query.list().iterator();
/*  74 */           String aaa103 = null;
/*  75 */           if (ite.hasNext())
/*     */           {
/*  77 */             aaa103 = ite.next().toString();
/*     */           }
/*     */           
/*  80 */           if (aaa103.equals("鐪佸睘")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  86 */             adf7.setRecebanknodename("涓浗宸ュ晢閾惰鏉窞瑙ｆ斁璺敮琛?);
/*  87 */             adf7.setRecebankacc("1202020729920088028");
/*  88 */             adf7.setReceaccname("娴欐睙鐪佸尰鐤椾繚闅滀簨涓氱鐞嗘湇鍔′腑蹇冨紓鍦板氨鍖荤粨绠楁竻绠椾笓鎴?);
/*     */           
/*     */           }
/*  91 */           else if (aaa103.equals("骞虫箹甯?)) {
/*     */             
/*  93 */             adf7.setRecebanknodename("寤鸿骞虫箹鏀");
/*  94 */             adf7.setRecebankacc("33001637335053004542");
/*  95 */             adf7.setReceaccname("骞虫箹甯傜ぞ浼氫繚闄╃鐞嗕腑蹇冨尰淇濇敮鍑烘埛");
/*     */           }
/*  97 */           else if (aaa103.equals("妗愪埂甯?)) {
/*     */             
/*  99 */             adf7.setRecebanknodename("寤鸿妗愪埂鍩庤タ鏀");
/* 100 */             adf7.setRecebankacc("33001637240056000020");
/* 101 */             adf7.setReceaccname("妗愪埂甯傜ぞ浼氫繚闄╀簨涓氬眬");
/*     */           }
/* 103 */           else if (aaa103.equals("娴峰畞甯?)) {
/*     */             
/* 105 */             adf7.setRecebanknodename("寤鸿鍢夊叴娴峰畞鏀");
/* 106 */             adf7.setRecebankacc("33001636135056000002");
/* 107 */             adf7.setReceaccname("娴峰畞甯傜ぞ浼氫繚闅滅鐞嗕腑蹇冨尰淇濇敮鍑轰笓鎴?);
/*     */           }
/* 109 */           else if (aaa103.equals("鍢夊杽鍘?)) {
/*     */             
/* 111 */             adf7.setRecebanknodename("寤鸿鍢夊叴鍢夊杽鏀");
/* 112 */             adf7.setRecebankacc("33001637435050010007");
/* 113 */             adf7.setReceaccname("鍢夊杽鍘跨ぞ浼氫繚闅滅鐞嗕腑蹇冨熀鏈尰淇?);
/*     */           }
/* 115 */           else if (aaa103.equals("娴风洂鍘?)) {
/*     */             
/* 117 */             adf7.setRecebanknodename("娴风洂鍘垮缓琛?);
/* 118 */             adf7.setRecebankacc("33001637135050005926");
/* 119 */             adf7.setReceaccname("娴风洂鍘跨ぞ浼氫繚闄╃鐞嗕腑蹇冨熀鏈尰鐤椾繚闄╁熀閲戞敮鍑烘埛");
/*     */           }
/*     */           else {
/*     */             
/* 123 */             throw new AppException("涓嶅瓨鍦ㄧ浉鍏宠处鍙蜂俊鎭紝璇锋牳鏌ワ紒");
/*     */           } 
/*     */         } 
/* 126 */         adf7.setEzd001(Long.valueOf(HBUtil.getSequence("SQ_EZD001")));
/* 127 */         adf7.setTranscode("CZ614");
/* 128 */         Date transdate = HBUtil.getSysdate();
/* 129 */         String transno = "TNO" + DateUtil.dateToCompactString(transdate) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ"));
/* 130 */         adf7.setTransno(transno);
/* 131 */         adf7.setTransdate(transdate);
/* 132 */         adf7.setProcdate(transdate);
/* 133 */         adf7.setRecebanknodecode("4");
/* 134 */         adf7.setMoney(Double.valueOf(jObj.getDouble("money")));
/* 135 */         adf7.setRemark("ff808081697b774901698fe5ec0104d6 寮傚湴灏卞尰璐圭敤");
/*     */         
/* 137 */         adf7.setBalanceproject("090002##415030101##3");
/*     */         
/* 139 */         adf7.setPaymenttype("0202");
/* 140 */         adf7.setIsend("0");
/* 141 */         adf7.setResultcode("0");
/* 142 */         adf7.setEae024("0");
/* 143 */         adf7.setOpseno(Long.valueOf(0L));
/* 144 */         sess.save(adf7);
/*     */ 
/*     */         
/* 147 */         Ad11 ad11 = new Ad11();
/* 148 */         ad11.setEad001(Long.valueOf(HBUtil.getSequence("SQ_EAD001")));
/* 149 */         ad11.setAaa121("K10204");
/* 150 */         ad11.setAae002(Long.valueOf(String.valueOf(DateUtil.sysDateToNum()).substring(0, 6)));
/* 151 */         ad11.setAaz001(Long.valueOf(0L));
/* 152 */         ad11.setAac001(Long.valueOf(0L));
/* 153 */         ad11.setAae145("11");
/* 154 */         ad11.setEad031(adf7.getMoney());
/* 155 */         ad11.setAae008(adf7.getRecebanknodename());
/* 156 */         ad11.setAae009(adf7.getReceaccname());
/* 157 */         ad11.setAae010(adf7.getRecebankacc());
/* 158 */         ad11.setAae117("0");
/* 159 */         ad11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 160 */         ad11.setAae036(HBUtil.getSysdate());
/* 161 */         sess.save(ad11);
/*     */ 
/*     */         
/* 164 */         String insertsql = "insert into adf8 values ('" + ad11.getEad001().toString() + "','" + adf7.getEzd001().toString() + "','" + ad11.getEad031().toString() + "')";
/* 165 */         HBUtil.executeUpdate(insertsql);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\Adf7InputBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
