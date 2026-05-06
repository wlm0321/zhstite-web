/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netpaymentwageverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetPaymentWageVerifyBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetPaymentWageVerifyDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgNewBS;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class NetPaymentWageVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getPaymentWageInfo(String aac001, String aab001, String cae005) throws AppException {
/*  35 */     NetPaymentWageVerifyBS bs = new NetPaymentWageVerifyBS();
/*  36 */     return bs.getPaymentWageInfo(aac001, aab001, cae005);
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  40 */     NetPaymentWageVerifyBS bs = new NetPaymentWageVerifyBS();
/*  41 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */   public List getOrganizationInfo2(String aaz001, String cae005, String aab301) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     StringBuffer buff = new StringBuffer(
/*  46 */         "SELECT distinct a.aab001 aaz001,c.aab001,d.aab004,c.eab009,d.aab301 FROM netrep_jxv6.net_ac04@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='46' AND b.cae006='2' and b.cae004='1'  and c.aaz001=a.aab001 and d.aaz001=c.aaz001 and a.aae001>2011");
/*     */ 
/*     */ 
/*     */     
/*  50 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/*  51 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/*  53 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/*  54 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/*  56 */     if (aab301 != null && !"".equalsIgnoreCase(aab301)) {
/*  57 */       buff.append(" and d.aab301='" + aab301 + "'");
/*     */     }
/*  59 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/*  60 */     List list = sQLQuery.list();
/*  61 */     return list;
/*     */   }
/*     */   public void save(NetPaymentWageVerifyDTO dto) throws AppException {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*  65 */     NetPaymentWageVerifyBS netbs = new NetPaymentWageVerifyBS();
/*  66 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  67 */     Long aaz002 = null;
/*     */     try {
/*  69 */       aaz002 = BusinessLogBS.initializeBusLog("A40007", "1");
/*  70 */     } catch (Exception e) {
/*  71 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  73 */     JSONArray ac01List = JSONArray.fromObject(dto.getGrid1Data());
/*  74 */     for (int i = 0; i < ac01List.size(); i++) {
/*  75 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  76 */       boolean checked = jObj.getBoolean("check");
/*  77 */       if (checked) {
/*  78 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/*  79 */         dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/*  80 */         dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  81 */         dto.setEac001(jObj.getString("eac001"));
/*  82 */         dto.setAac003(jObj.getString("aac003"));
/*  83 */         dto.setAac002(jObj.getString("aac002"));
/*     */         
/*  85 */         dto.setCae0005(jObj.getString("cae0005"));
/*     */         
/*  87 */         String aic020_1 = jObj.getString("aac039");
/*  88 */         dto.setAic020(Double.valueOf(aic020_1));
/*  89 */         dto.setAac040(0.0D);
/*  90 */         dto.setAaz002(aaz002);
/*  91 */         netbs.save(dto);
/*     */ 
/*     */         
/*  94 */         YgDTO ydto = new YgDTO();
/*  95 */         ydto.setAaa121("A20046");
/*  96 */         ydto.setAac001(jObj.getString("aac001"));
/*  97 */         ydto.setAaz001(jObj.getString("aaz001"));
/*  98 */         ydto.setFunctionid("502716C424C369538821783CCBADA476");
/*  99 */         ydto.setSyncStatus("I");
/* 100 */         ydto.setSystemid("003");
/* 101 */         ydto.setFromdata("0");
/* 102 */         ydto.setEae024("0");
/* 103 */         ydto.setDataversion("2");
/* 104 */         YgNewBS ygnewbs = new YgNewBS();
/* 105 */         ygnewbs.save(ydto);
/*     */ 
/*     */         
/* 108 */         NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 109 */         net.setCAE006("5");
/* 110 */         net.setCAE009("瀹℃牳閫氳繃锛?);
/* 111 */         sess.update(net);
/* 112 */         sess.flush();
/* 113 */         NETAE11 ae11 = new NETAE11();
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
/* 129 */         ae11.setCae001(cae001);
/*     */ 
/*     */         
/* 132 */         ae11.setCae006("5");
/* 133 */         ae11.setCae007(name);
/* 134 */         ae11.setCae008(HBUtil.getSysdate());
/* 135 */         sess.saveOrUpdate(ae11);
/* 136 */         sess.flush();
/*     */       } 
/*     */     } 
/* 139 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 145 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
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
/*     */   public void saveFail(NetPaymentWageVerifyDTO dto) throws AppException {
/* 170 */     NetPaymentWageVerifyBS bs = new NetPaymentWageVerifyBS();
/* 171 */     bs.saveFail(dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netpaymentwageverify\NetPaymentWageVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
