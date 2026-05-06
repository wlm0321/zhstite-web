/*     */ package WEB.com.insigma.siis.local.business.jyinterface;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Wstradelog;
/*     */ import com.insigma.siis.local.business.jyinterface.JYDJCDTO;
/*     */ import com.insigma.siis.local.business.jyinterface.JYDJDTO;
/*     */ import com.insigma.siis.local.business.jyinterface.JYJCCDTO;
/*     */ import com.insigma.siis.local.business.jyinterface.JYJCDTO;
/*     */ import com.insigma.siis.local.business.jyinterface.RBDTO;
/*     */ import com.insigma.siis.local.business.jyinterface.SWDJDTO;
/*     */ import com.insigma.siis.local.business.jyinterface.TXDJDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.net.URL;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import javax.sql.rowset.serial.SerialException;
/*     */ import javax.xml.namespace.QName;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.apache.axis.client.Call;
/*     */ import org.apache.axis.client.Service;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JyInterfaceBS
/*     */   extends BSSupport
/*     */ {
/*  36 */   public static String P_BEGIN_JYDJ_CHECK = "p_begin_jydj_check";
/*  37 */   public static String P_BEGIN_JYDJ = "p_begin_jydj";
/*  38 */   public static String P_END_JYDJ_CHECK = "p_end_jydj_check";
/*  39 */   public static String P_END_JYDJ = "p_end_jydj";
/*  40 */   public static String P_TX_JYDJ = "p_tx_jydj";
/*  41 */   public static String P_SW_JYDJ = "p_sw_jydj";
/*  42 */   public static String P_BEGIN_JYDJ_ROLLBACK = "p_begin_jydj_rollback";
/*  43 */   public static String P_END_JYDJ_ROLLBACK = "p_end_jydj_rollback";
/*  44 */   public static String P_TX_JYDJ_ROLLBACK = "p_tx_jydj_rollback";
/*  45 */   public static String P_SW_JYDJ_ROLLBACK = "p_sw_jydj_rollback";
/*     */ 
/*     */   
/*     */   private JYDJCDTO jydjcdto;
/*     */   
/*     */   private JYDJDTO jydjdto;
/*     */   
/*     */   private JYJCCDTO jyjccdto;
/*     */   
/*     */   private JYJCDTO jyjcdto;
/*     */   
/*     */   private TXDJDTO txdjdto;
/*     */   
/*     */   private SWDJDTO swdjdto;
/*     */   
/*     */   private RBDTO rbdto;
/*     */ 
/*     */   
/*     */   public int Jy_main(String jyh, String aab301, String param, String return_msg, String opseno) {
/*  64 */     int return_sign = -1;
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     String sql = "select a.aaa005 from Aa01 a where aaa001='JYJKKG'";
/*  67 */     String qmcbkg = sess.createSQLQuery(sql).uniqueResult().toString();
/*  68 */     if (qmcbkg.equals("0")) {
/*  69 */       return_sign = 1;
/*     */     } else {
/*     */       try {
/*  72 */         CallableStatement proc = sess.connection().prepareCall("{call Sbp_JY_interface.p_main(?,?,?,?,?,?)}");
/*  73 */         proc.setString(1, jyh);
/*  74 */         proc.setString(2, aab301);
/*  75 */         proc.setString(3, param);
/*  76 */         proc.setString(4, opseno);
/*  77 */         proc.registerOutParameter(5, 4);
/*  78 */         proc.registerOutParameter(6, 12);
/*  79 */         proc.execute();
/*  80 */         return_sign = proc.getInt(5);
/*  81 */         return_msg = proc.getString(6);
/*  82 */         proc.close();
/*  83 */       } catch (Exception exception) {}
/*     */     } 
/*     */     
/*  86 */     return return_sign;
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
/*     */   public String Jy_mainService(String param, String jyh) throws AppException, SerialException, SQLException {
/*  99 */     HBSession sess = HBUtil.getHBSession();
/* 100 */     String sql = "select a.aaa005 from Aa01 a where aaa001='JYJKKG'";
/* 101 */     String qmcbkg = sess.createSQLQuery(sql).uniqueResult().toString();
/* 102 */     if ("0".equals(qmcbkg)) {
/* 103 */       return "";
/*     */     }
/*     */ 
/*     */     
/* 107 */     String tradeseq = HBUtil.getSequence("SEQ_TRADESEQ");
/* 108 */     Wstradelog log = new Wstradelog();
/* 109 */     log.setTradeseq(Long.valueOf(tradeseq));
/* 110 */     log.setJyh(jyh);
/* 111 */     log.setAaa027("330499");
/*     */     
/* 113 */     log.setInmsg(param);
/* 114 */     log.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 115 */     log.setAae036(HBUtil.getSysdate());
/* 116 */     log.setFsdate(HBUtil.getSysdate());
/* 117 */     log.setFsbz("1");
/* 118 */     sess.save(log);
/*     */ 
/*     */     
/* 121 */     String result = null;
/*     */     try {
/* 123 */       String targetEendPoint = "http://10.80.77.19:8080/ZJDC/services/webserviceServiceSYBXJ?wsdl";
/* 124 */       String nameSpace = "http://10.80.77.19:8080/ZJDC/services/webserviceServiceSYBXJ";
/*     */       
/* 126 */       Service service = new Service();
/* 127 */       Call call = (Call)service.createCall();
/* 128 */       call.setTargetEndpointAddress(new URL(targetEendPoint));
/*     */       
/* 130 */       call.setOperationName(new QName(nameSpace, jyh));
/* 131 */       result = (String)call.invoke(new Object[] { param });
/* 132 */       System.out.println("WebserviceClient" + result);
/* 133 */     } catch (Exception e) {
/* 134 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 138 */     Wstradelog lognew = new Wstradelog();
/* 139 */     lognew = (Wstradelog)sess.createQuery("from Wstradelog where tradeseq='" + tradeseq + "'").uniqueResult();
/*     */     
/* 141 */     lognew.setOutmsg(result);
/* 142 */     sess.update(lognew);
/*     */     
/* 144 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void main(String[] args) throws AppException, SerialException, SQLException {
/* 150 */     JYDJDTO jydjdto = new JYDJDTO();
/* 151 */     jydjdto.setIN_AAB046("");
/* 152 */     jydjdto.setIN_AAB001("");
/* 153 */     jydjdto.setIN_AAB004("");
/* 154 */     jydjdto.setIN_AAC001("");
/* 155 */     jydjdto.setIN_AAC003("");
/* 156 */     jydjdto.setIN_AAC002("");
/* 157 */     jydjdto.setIN_BCC03Z("");
/* 158 */     jydjdto.setIN_BCC9B2("4");
/* 159 */     jydjdto.setIN_AAE030("");
/* 160 */     jydjdto.setIN_AAE031("209912");
/* 161 */     jydjdto.setIN_AAC013("");
/* 162 */     jydjdto.setIN_ACC03G("008");
/* 163 */     jydjdto.setIN_ACC03F("");
/* 164 */     jydjdto.setIN_TMP001("");
/* 165 */     jydjdto.setIN_AAE011("");
/* 166 */     jydjdto.setIN_ACC7G1("");
/* 167 */     jydjdto.setIN_AAE041("");
/* 168 */     jydjdto.setIN_MODSEQ("");
/* 169 */     jydjdto.setIN_AAB301("330499");
/*     */ 
/*     */     
/* 172 */     com.insigma.siis.local.business.jyinterface.JyInterfaceBS jibs = new com.insigma.siis.local.business.jyinterface.JyInterfaceBS();
/* 173 */     jibs.setJydjdto(jydjdto);
/* 174 */     jibs.Jy_mainService(jibs.getParam("p_begin_jydj"), "p_begin_jydj");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getParam(String jyh) {
/* 184 */     String param = "";
/* 185 */     if (jyh.equals(P_BEGIN_JYDJ_CHECK)) {
/* 186 */       JSONObject json = JSONObject.fromObject(this.jydjcdto);
/* 187 */       param = json.toString();
/* 188 */     } else if (jyh.equals(P_BEGIN_JYDJ)) {
/* 189 */       JSONObject json = JSONObject.fromObject(this.jydjdto);
/* 190 */       param = json.toString();
/* 191 */     } else if (jyh.equals(P_END_JYDJ_CHECK)) {
/* 192 */       JSONObject json = JSONObject.fromObject(this.jyjccdto);
/* 193 */       param = json.toString();
/* 194 */     } else if (jyh.equals(P_END_JYDJ)) {
/* 195 */       JSONObject json = JSONObject.fromObject(this.jyjcdto);
/* 196 */       param = json.toString();
/* 197 */     } else if (jyh.equals(P_TX_JYDJ)) {
/* 198 */       JSONObject json = JSONObject.fromObject(this.txdjdto);
/* 199 */       param = json.toString();
/* 200 */     } else if (jyh.equals(P_SW_JYDJ)) {
/* 201 */       JSONObject json = JSONObject.fromObject(this.swdjdto);
/* 202 */       param = json.toString();
/* 203 */     } else if (jyh.equals(P_BEGIN_JYDJ_ROLLBACK) || 
/* 204 */       jyh.equals(P_END_JYDJ_ROLLBACK) || 
/* 205 */       jyh.equals(P_TX_JYDJ_ROLLBACK) || 
/* 206 */       jyh.equals(P_SW_JYDJ_ROLLBACK)) {
/* 207 */       JSONObject json = JSONObject.fromObject(this.rbdto);
/* 208 */       param = json.toString();
/*     */     } 
/* 210 */     System.out.println(param);
/* 211 */     return param.toString();
/*     */   }
/*     */   
/*     */   public JYDJCDTO getJydjcdto() {
/* 215 */     return this.jydjcdto;
/*     */   }
/*     */   
/*     */   public void setJydjcdto(JYDJCDTO jydjcdto) {
/* 219 */     this.jydjcdto = jydjcdto;
/*     */   }
/*     */   
/*     */   public JYDJDTO getJydjdto() {
/* 223 */     return this.jydjdto;
/*     */   }
/*     */   
/*     */   public void setJydjdto(JYDJDTO jydjdto) {
/* 227 */     this.jydjdto = jydjdto;
/*     */   }
/*     */   
/*     */   public JYJCCDTO getJyjccdto() {
/* 231 */     return this.jyjccdto;
/*     */   }
/*     */   
/*     */   public void setJyjccdto(JYJCCDTO jyjccdto) {
/* 235 */     this.jyjccdto = jyjccdto;
/*     */   }
/*     */   
/*     */   public JYJCDTO getJyjcdto() {
/* 239 */     return this.jyjcdto;
/*     */   }
/*     */   
/*     */   public void setJyjcdto(JYJCDTO jyjcdto) {
/* 243 */     this.jyjcdto = jyjcdto;
/*     */   }
/*     */   
/*     */   public TXDJDTO getTxdjdto() {
/* 247 */     return this.txdjdto;
/*     */   }
/*     */   
/*     */   public void setTxdjdto(TXDJDTO txdjdto) {
/* 251 */     this.txdjdto = txdjdto;
/*     */   }
/*     */   
/*     */   public SWDJDTO getSwdjdto() {
/* 255 */     return this.swdjdto;
/*     */   }
/*     */   
/*     */   public void setSwdjdto(SWDJDTO swdjdto) {
/* 259 */     this.swdjdto = swdjdto;
/*     */   }
/*     */   
/*     */   public RBDTO getRbdto() {
/* 263 */     return this.rbdto;
/*     */   }
/*     */   
/*     */   public void setRbdto(RBDTO rbdto) {
/* 267 */     this.rbdto = rbdto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\jyinterface\JyInterfaceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
